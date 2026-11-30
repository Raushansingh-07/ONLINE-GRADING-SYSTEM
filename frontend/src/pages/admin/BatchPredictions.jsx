import React, { useState } from 'react';
import { mlApi } from '../../api/academicServices';
import { RiskBadge, GradeBadge } from '../../components/Badge';
import { BrainCircuit, Play, CheckCircle2, AlertCircle, RefreshCw, ArrowRight } from 'lucide-react';
import { Link } from 'react-router-dom';

const BatchPredictions = () => {
  const [results, setResults] = useState([]);
  const [loading, setLoading] = useState(false);
  const [statusMsg, setStatusMsg] = useState('');

  const handleRunBatch = async () => {
    setLoading(true);
    setStatusMsg('Running Random Forest ML Inference across all enrolled students...');
    try {
      const res = await mlApi.batchPredict();
      setResults(res.data || []);
      setStatusMsg(`Successfully generated predictions & recommendations for ${res.data?.length || 0} students!`);
    } catch (err) {
      setStatusMsg('Error executing ML batch prediction: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Batch Machine Learning Predictions</h1>
          <p className="text-xs text-slate-500">
            Trigger FastAPI Random Forest model inference to forecast semester performance & detect high-risk students.
          </p>
        </div>
        <button
          onClick={handleRunBatch}
          disabled={loading}
          className="flex items-center gap-2 rounded-xl bg-gradient-to-r from-purple-600 to-indigo-600 px-5 py-2.5 text-xs font-bold text-white shadow-lg shadow-purple-600/30 hover:from-purple-500 hover:to-indigo-500 transition disabled:opacity-50"
        >
          {loading ? (
            <RefreshCw className="h-4 w-4 animate-spin" />
          ) : (
            <Play className="h-4 w-4 fill-white" />
          )}
          <span>{loading ? 'Processing ML Pipeline...' : 'Run Global ML Inference'}</span>
        </button>
      </div>

      {statusMsg && (
        <div className="flex items-center gap-2 rounded-xl bg-purple-500/10 border border-purple-500/30 p-3 text-xs text-purple-300">
          <BrainCircuit className="h-4 w-4 shrink-0 text-purple-400" />
          <span>{statusMsg}</span>
        </div>
      )}

      {/* Model Spec Card */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-4">
          <p className="text-[11px] font-bold uppercase text-slate-500">Model Architecture</p>
          <h4 className="text-sm font-black text-slate-900 mt-1">Random Forest Regressor & Classifier</h4>
          <p className="text-xs text-slate-500 mt-1">100 estimators, max_depth=10</p>
        </div>
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-4">
          <p className="text-[11px] font-bold uppercase text-slate-500">Verified Test Metrics</p>
          <h4 className="text-sm font-black text-emerald-400 mt-1">R² 0.978 | Accuracy 97.33%</h4>
          <p className="text-xs text-slate-500 mt-1">Mean Absolute Error (MAE): 2.36 marks</p>
        </div>
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-4">
          <p className="text-[11px] font-bold uppercase text-slate-500">Microservice Endpoint</p>
          <h4 className="text-sm font-black text-indigo-400 mt-1 font-mono">http://127.0.0.1:5001/predict</h4>
          <p className="text-xs text-slate-500 mt-1">FastAPI + Scikit-Learn Pipeline</p>
        </div>
      </div>

      {/* Inference Results Table */}
      {results.length > 0 && (
        <div className="rounded-2xl border border-slate-200 bg-white/60 shadow-sm overflow-hidden">
          <div className="p-4 border-b border-slate-200 flex justify-between items-center">
            <h3 className="text-sm font-bold text-slate-900">Latest ML Inference Output</h3>
            <span className="text-xs font-mono text-slate-500">{results.length} Predictions Logged</span>
          </div>
          <div className="overflow-x-auto">
            <table className="w-full text-left text-xs text-slate-700">
              <thead className="border-b border-slate-200 bg-slate-50/40 text-[11px] uppercase tracking-wider text-slate-500">
                <tr>
                  <th className="p-4 font-semibold">Student</th>
                  <th className="p-4 font-semibold">Roll No</th>
                  <th className="p-4 font-semibold">Predicted Score</th>
                  <th className="p-4 font-semibold">Forecast Grade</th>
                  <th className="p-4 font-semibold">Risk Classification</th>
                  <th className="p-4 font-semibold">Generated Advice</th>
                  <th className="p-4 font-semibold text-right">Action</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-800/60">
                {results.map((res, i) => (
                  <tr key={i} className="hover:bg-slate-100/30 transition">
                    <td className="p-4 font-medium text-slate-900">{res.student_name}</td>
                    <td className="p-4 font-mono text-slate-500">{res.roll_number}</td>
                    <td className="p-4 font-bold text-indigo-400">
                      {res.prediction?.predicted_score ? `${Number(res.prediction.predicted_score).toFixed(1)}%` : 'N/A'}
                    </td>
                    <td className="p-4">
                      <GradeBadge grade={res.prediction?.predicted_grade} />
                    </td>
                    <td className="p-4">
                      <RiskBadge riskLevel={res.prediction?.risk_level} />
                    </td>
                    <td className="p-4 text-slate-700 max-w-xs truncate">
                      {res.recommendations?.[0]?.text || 'Normal progression'}
                    </td>
                    <td className="p-4 text-right">
                      <Link
                        to={`/student/ai-prediction?studentId=${res.student_id}`}
                        className="text-xs font-semibold text-indigo-400 hover:text-indigo-300 flex items-center justify-end gap-1"
                      >
                        <span>View Insights</span>
                        <ArrowRight className="h-3 w-3" />
                      </Link>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}
    </div>
  );
};

export default BatchPredictions;
