import React, { useEffect, useState } from 'react';
import { studentApi } from '../../api/coreServices';
import { RiskBadge } from '../../components/Badge';
import { AlertTriangle, BrainCircuit, Sparkles, ArrowRight, UserCheck } from 'lucide-react';
import { Link } from 'react-router-dom';

const WeakStudentMonitor = () => {
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    studentApi.getAll()
      .then((res) => {
        const list = res.data || [];
        // Filter weak / at-risk students
        const weak = list.filter(
          (s) => s.riskLevel === 'HIGH_RISK' || s.riskLevel === 'MEDIUM_RISK' || (s.currentGpa && Number(s.currentGpa) < 6.0)
        );
        setStudents(weak);
      })
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  }, []);

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">At-Risk & Weak Student Monitor</h1>
          <p className="text-xs text-slate-500">
            Proactive academic intervention system driven by DBMS triggers and Machine Learning risk scoring.
          </p>
        </div>
      </div>

      <div className="rounded-2xl border border-amber-500/20 bg-amber-500/5 p-4 flex items-center gap-3">
        <AlertTriangle className="h-5 w-5 text-amber-400 shrink-0" />
        <p className="text-xs text-amber-300">
          Showing <strong>{students.length} students</strong> flagged by the AI prediction engine requiring remedial mentoring, attendance recovery, or mock test coaching.
        </p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-5">
        {students.map((s) => (
          <div key={s.id} className="rounded-2xl border border-slate-200 bg-white/60 p-5 space-y-4 shadow-sm hover:border-slate-300 transition">
            <div className="flex items-start justify-between">
              <div>
                <h3 className="text-sm font-bold text-slate-900">{s.name}</h3>
                <p className="text-xs font-mono text-slate-500">{s.rollNumber} • {s.department}</p>
              </div>
              <RiskBadge riskLevel={s.riskLevel} />
            </div>

            <div className="grid grid-cols-3 gap-2 bg-slate-50/60 p-3 rounded-xl border border-slate-200 text-center">
              <div>
                <span className="text-[10px] uppercase font-bold text-slate-500 block">Current GPA</span>
                <span className="text-sm font-bold text-slate-800">{Number(s.currentGpa).toFixed(2)}</span>
              </div>
              <div>
                <span className="text-[10px] uppercase font-bold text-slate-500 block">Attendance</span>
                <span className={`text-sm font-bold ${parseFloat(s.attendancePercentage) < 75 ? 'text-rose-400' : 'text-slate-800'}`}>
                  {s.attendancePercentage}%
                </span>
              </div>
              <div>
                <span className="text-[10px] uppercase font-bold text-slate-500 block">Predicted Score</span>
                <span className="text-sm font-bold text-purple-400">{s.predictedScore ? `${s.predictedScore}%` : 'N/A'}</span>
              </div>
            </div>

            <div className="flex items-center justify-between pt-2 border-t border-slate-200">
              <span className="text-xs text-slate-500">Forecast Grade: <strong className="text-slate-900">{s.predictedGrade || 'F'}</strong></span>
              <Link
                to={`/student/ai-prediction?studentId=${s.id}`}
                className="flex items-center gap-1.5 text-xs font-bold text-indigo-400 hover:text-indigo-300"
              >
                <span>View AI Recommendations</span>
                <ArrowRight className="h-3.5 w-3.5" />
              </Link>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};

export default WeakStudentMonitor;
