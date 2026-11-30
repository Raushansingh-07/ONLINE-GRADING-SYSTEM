import React, { useEffect, useState } from 'react';
import { studentApi } from '../../api/coreServices';
import { markApi, performanceApi } from '../../api/academicServices';
import { GradeBadge } from '../../components/Badge';
import { Award, Calculator, Download, CheckCircle2 } from 'lucide-react';
import { Link } from 'react-router-dom';

const StudentMarksheet = () => {
  const [student, setStudent] = useState(null);
  const [marks, setMarks] = useState([]);
  const [performance, setPerformance] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    studentApi.getMyProfile()
      .then((res) => {
        const s = res.data;
        setStudent(s);
        return Promise.all([
          markApi.getByStudent(s.id),
          performanceApi.getByStudent(s.id, s.semester),
        ]);
      })
      .then(([markRes, perfRes]) => {
        setMarks(markRes.data || []);
        setPerformance(perfRes.data);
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
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Semester Marksheet & Grade Breakdown</h1>
          <p className="text-xs text-slate-500">
            Comprehensive evaluation matrix calculated automatically from internal, assignment, practical, and exam assessments.
          </p>
        </div>
        <Link
          to="/student/transcript"
          className="flex items-center gap-2 rounded-xl bg-indigo-600 px-4 py-2.5 text-xs font-bold text-white shadow-lg shadow-indigo-600/30 hover:bg-indigo-500 transition"
        >
          <Download className="h-4 w-4" />
          <span>Print Official Grade Card</span>
        </Link>
      </div>

      {/* Summary Banner */}
      <div className="grid grid-cols-2 sm:grid-cols-4 gap-4">
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-4 text-center">
          <span className="text-[10px] uppercase font-bold text-slate-500 block">Semester GPA</span>
          <span className="text-2xl font-black text-indigo-400 mt-1 block">
            {performance?.gpa ? Number(performance.gpa).toFixed(2) : '0.00'}
          </span>
        </div>
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-4 text-center">
          <span className="text-[10px] uppercase font-bold text-slate-500 block">Aggregate Percentage</span>
          <span className="text-2xl font-black text-emerald-400 mt-1 block">
            {performance?.percentage ? `${Number(performance.percentage).toFixed(1)}%` : '0.0%'}
          </span>
        </div>
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-4 text-center">
          <span className="text-[10px] uppercase font-bold text-slate-500 block">Total Marks</span>
          <span className="text-2xl font-black text-slate-900 mt-1 block font-mono">
            {performance?.totalMarks} / {performance?.maxMarks}
          </span>
        </div>
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-4 text-center">
          <span className="text-[10px] uppercase font-bold text-slate-500 block">Academic Standing</span>
          <span className="text-sm font-bold text-purple-400 mt-2 block uppercase">
            {performance?.performanceStatus?.replace('_', ' ') || 'GOOD'}
          </span>
        </div>
      </div>

      {/* Detailed Marks Table */}
      <div className="rounded-2xl border border-slate-200 bg-white/60 shadow-sm overflow-hidden">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-700 font-mono">
            <thead className="border-b border-slate-200 bg-slate-50/50 text-[11px] uppercase tracking-wider text-slate-500 font-sans">
              <tr>
                <th className="p-4 font-semibold">Course Code</th>
                <th className="p-4 font-semibold">Course Title</th>
                <th className="p-4 font-semibold text-center">Credits</th>
                <th className="p-4 font-semibold text-center">Internal (20)</th>
                <th className="p-4 font-semibold text-center">Asgn (10)</th>
                <th className="p-4 font-semibold text-center">Prac (20)</th>
                <th className="p-4 font-semibold text-center">Mid (20)</th>
                <th className="p-4 font-semibold text-center">Final (30)</th>
                <th className="p-4 font-semibold text-center">Total (100)</th>
                <th className="p-4 font-semibold text-center">Grade</th>
                <th className="p-4 font-semibold text-center">GP</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60">
              {marks.map((m) => (
                <tr key={m.id} className="hover:bg-slate-100/30 transition">
                  <td className="p-4 font-bold text-indigo-400">{m.subjectCode}</td>
                  <td className="p-4 font-sans font-medium text-slate-900">{m.subjectName}</td>
                  <td className="p-4 text-center">{m.credits}</td>
                  <td className="p-4 text-center">{m.internalMarks}</td>
                  <td className="p-4 text-center">{m.assignmentMarks}</td>
                  <td className="p-4 text-center">{m.practicalMarks}</td>
                  <td className="p-4 text-center">{m.midtermMarks}</td>
                  <td className="p-4 text-center">{m.finalExamMarks}</td>
                  <td className="p-4 text-center font-bold text-slate-900">{m.totalMarks}</td>
                  <td className="p-4 text-center font-sans">
                    <GradeBadge grade={m.grade} />
                  </td>
                  <td className="p-4 text-center font-bold text-emerald-400">{m.gradePoint}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};

export default StudentMarksheet;
