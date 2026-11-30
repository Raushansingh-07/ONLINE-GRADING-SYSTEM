import React, { useEffect, useState } from 'react';
import { analyticsApi } from '../../api/academicServices';
import StatCard from '../../components/StatCard';
import GradeDistributionBar from '../../components/charts/GradeDistributionBar';
import PassFailDonut from '../../components/charts/PassFailDonut';
import { GradeBadge, RiskBadge } from '../../components/Badge';
import { Users, GraduationCap, BookOpen, BrainCircuit, AlertTriangle, Trophy, Sparkles } from 'lucide-react';
import { Link } from 'react-router-dom';

const AdminDashboard = () => {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    analyticsApi.getSummary()
      .then((res) => {
        setData(res.data);
      })
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  }, []);

  if (loading) {
    return (
      <div className="flex h-96 items-center justify-center">
        <div className="h-8 w-8 animate-spin rounded-full border-4 border-indigo-500 border-t-transparent" />
      </div>
    );
  }

  return (
    <div className="space-y-8 animate-in fade-in duration-300">
      {/* Page Header */}
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Institutional Analytics Dashboard</h1>
          <p className="text-xs text-slate-500">
            Real-time aggregate performance, grading distribution & AI predictive risk monitoring.
          </p>
        </div>
        <div className="flex items-center gap-3">
          <Link
            to="/admin/predictions"
            className="flex items-center gap-2 rounded-xl bg-purple-600 px-4 py-2 text-xs font-bold text-white shadow-lg shadow-purple-600/30 hover:bg-purple-500 transition"
          >
            <BrainCircuit className="h-4 w-4" />
            <span>Run Batch AI Inference</span>
          </Link>
        </div>
      </div>

      {/* KPI Stats Grid */}
      <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
        <StatCard
          title="Total Students"
          value={data?.totalStudents || 0}
          subtitle="Enrolled active cohorts"
          icon={Users}
          color="indigo"
        />
        <StatCard
          title="Average GPA"
          value={data?.averageGpa ? Number(data.averageGpa).toFixed(2) : '0.00'}
          subtitle="Across all semesters"
          icon={Trophy}
          color="emerald"
        />
        <StatCard
          title="Faculty Instructors"
          value={data?.totalTeachers || 0}
          subtitle="Assigned across courses"
          icon={GraduationCap}
          color="purple"
        />
        <StatCard
          title="At-Risk Alerts"
          value={data?.highRiskCount || 0}
          subtitle="High academic risk predicted"
          icon={AlertTriangle}
          color="rose"
        />
      </div>

      {/* Charts Grid */}
      <div className="grid grid-cols-1 gap-6 lg:grid-cols-3">
        <div className="lg:col-span-2 rounded-2xl border border-slate-200 bg-white/60 p-6 shadow-sm">
          <div className="flex items-center justify-between border-b border-slate-200 pb-4 mb-4">
            <div>
              <h3 className="text-sm font-bold text-slate-900 uppercase tracking-wider">Automated Grade Distribution</h3>
              <p className="text-xs text-slate-500">Total marks across standard grading bands (A+ to F)</p>
            </div>
            <span className="text-xs font-mono px-2.5 py-1 rounded-md bg-indigo-500/10 text-indigo-400 border border-indigo-500/20">
              DBMS View: v_grade_distribution
            </span>
          </div>
          <GradeDistributionBar distribution={data?.gradeDistribution} />
        </div>

        <div className="rounded-2xl border border-slate-200 bg-white/60 p-6 shadow-sm">
          <div className="flex items-center justify-between border-b border-slate-200 pb-4 mb-4">
            <div>
              <h3 className="text-sm font-bold text-slate-900 uppercase tracking-wider">Pass vs Backlog Ratio</h3>
              <p className="text-xs text-slate-500">Minimum passing standard (40%)</p>
            </div>
          </div>
          <PassFailDonut
            passPercentage={data?.passPercentage || 88}
            failPercentage={data?.failPercentage || 12}
          />
        </div>
      </div>

      {/* Tables: Top Performers & High-Risk Students */}
      <div className="grid grid-cols-1 gap-6 lg:grid-cols-2">
        {/* Top Performers */}
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-6 shadow-sm">
          <div className="flex items-center justify-between border-b border-slate-200 pb-4 mb-4">
            <div className="flex items-center gap-2">
              <Trophy className="h-5 w-5 text-amber-400" />
              <h3 className="text-sm font-bold text-slate-900">Top Academic Performers</h3>
            </div>
            <span className="text-xs font-bold text-slate-500">Ranked by GPA</span>
          </div>
          <div className="overflow-x-auto">
            <table className="w-full text-left text-xs text-slate-700">
              <thead className="border-b border-slate-200 text-[11px] uppercase tracking-wider text-slate-500">
                <tr>
                  <th className="pb-3 font-semibold">Student</th>
                  <th className="pb-3 font-semibold">Roll No</th>
                  <th className="pb-3 font-semibold">GPA</th>
                  <th className="pb-3 font-semibold">Percentage</th>
                  <th className="pb-3 font-semibold">Risk Status</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-800/60">
                {data?.topPerformingStudents?.map((s, idx) => (
                  <tr key={s.id} className="hover:bg-slate-100/30 transition">
                    <td className="py-3 font-medium text-slate-900 flex items-center gap-2">
                      <span className="h-5 w-5 rounded-full bg-slate-100 text-[10px] flex items-center justify-center font-bold text-amber-400">
                        {idx + 1}
                      </span>
                      <span>{s.name}</span>
                    </td>
                    <td className="py-3 font-mono text-slate-500">{s.rollNumber}</td>
                    <td className="py-3 font-bold text-indigo-400">{Number(s.currentGpa).toFixed(2)}</td>
                    <td className="py-3">{Number(s.overallPercentage).toFixed(1)}%</td>
                    <td className="py-3">
                      <RiskBadge riskLevel={s.riskLevel} />
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>

        {/* High Risk Early Warning */}
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-6 shadow-sm">
          <div className="flex items-center justify-between border-b border-slate-200 pb-4 mb-4">
            <div className="flex items-center gap-2">
              <AlertTriangle className="h-5 w-5 text-rose-400" />
              <h3 className="text-sm font-bold text-slate-900">AI Early Warning: At-Risk Students</h3>
            </div>
            <span className="text-xs font-bold text-rose-400">Requires Intervention</span>
          </div>
          <div className="overflow-x-auto">
            <table className="w-full text-left text-xs text-slate-700">
              <thead className="border-b border-slate-200 text-[11px] uppercase tracking-wider text-slate-500">
                <tr>
                  <th className="pb-3 font-semibold">Student</th>
                  <th className="pb-3 font-semibold">Roll No</th>
                  <th className="pb-3 font-semibold">Attendance</th>
                  <th className="pb-3 font-semibold">GPA</th>
                  <th className="pb-3 font-semibold">Predicted Score</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-800/60">
                {data?.highRiskStudents?.length > 0 ? (
                  data.highRiskStudents.map((s) => (
                    <tr key={s.id} className="hover:bg-slate-100/30 transition">
                      <td className="py-3 font-medium text-slate-900">{s.name}</td>
                      <td className="py-3 font-mono text-slate-500">{s.rollNumber}</td>
                      <td className="py-3 text-rose-400 font-semibold">{s.attendancePercentage}%</td>
                      <td className="py-3 font-bold text-slate-700">{Number(s.currentGpa).toFixed(2)}</td>
                      <td className="py-3">
                        <span className="font-bold text-rose-400">{s.predictedScore ? `${s.predictedScore}%` : 'Low (<50%)'}</span>
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan="5" className="py-6 text-center text-slate-500">
                      No high-risk students currently flagged.
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  );
};

export default AdminDashboard;
