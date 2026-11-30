import React, { useEffect, useState } from 'react';
import { teacherApi, subjectApi, studentApi } from '../../api/coreServices';
import { markApi } from '../../api/academicServices';
import StatCard from '../../components/StatCard';
import { BookOpen, Users, ClipboardList, AlertTriangle, ArrowRight, CheckCircle2 } from 'lucide-react';
import { Link } from 'react-router-dom';

const TeacherDashboard = () => {
  const [profile, setProfile] = useState(null);
  const [subjects, setSubjects] = useState([]);
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    Promise.all([teacherApi.getMyProfile(), subjectApi.getAll(), studentApi.getAll()])
      .then(([tRes, sRes, stuRes]) => {
        setProfile(tRes.data);
        setSubjects(sRes.data || []);
        setStudents(stuRes.data || []);
      })
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  }, []);

  const atRiskCount = students.filter((s) => s.riskLevel === 'HIGH_RISK').length;

  return (
    <div className="space-y-8 animate-in fade-in duration-300">
      {/* Teacher Welcome Header */}
      <div className="rounded-2xl border border-slate-200 bg-gradient-to-r from-blue-900/40 via-indigo-900/20 to-slate-900 p-6 flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <span className="text-[11px] font-bold uppercase tracking-wider text-blue-400">Faculty Academic Portal</span>
          <h1 className="text-2xl font-black text-slate-900 mt-1">Welcome, {profile?.name || 'Faculty Member'}</h1>
          <p className="text-xs text-slate-700 mt-1">
            {profile?.designation} • {profile?.department} • Employee Code: <span className="font-mono text-indigo-300">{profile?.employeeCode}</span>
          </p>
        </div>
        <div className="flex gap-2">
          <Link
            to="/teacher/marks"
            className="flex items-center gap-2 rounded-xl bg-blue-600 px-4 py-2 text-xs font-bold text-white shadow-md hover:bg-blue-500 transition"
          >
            <ClipboardList className="h-4 w-4" />
            <span>Open Gradebook</span>
          </Link>
        </div>
      </div>

      {/* KPI Cards */}
      <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
        <StatCard
          title="Assigned Courses"
          value={subjects.length || 0}
          subtitle="Active curriculum subjects"
          icon={BookOpen}
          color="indigo"
        />
        <StatCard
          title="Total Students"
          value={students.length || 0}
          subtitle="Enrolled in class cohorts"
          icon={Users}
          color="cyan"
        />
        <StatCard
          title="At-Risk Alerts"
          value={atRiskCount}
          subtitle="Failing or <75% attendance"
          icon={AlertTriangle}
          color="rose"
        />
        <StatCard
          title="Evaluation Status"
          value="100%"
          subtitle="Automated grade computation"
          icon={CheckCircle2}
          color="emerald"
        />
      </div>

      {/* Quick Action Courses List */}
      <div className="space-y-4">
        <div className="flex items-center justify-between">
          <h3 className="text-sm font-bold uppercase tracking-wider text-slate-500">Courses Under Evaluation</h3>
          <span className="text-xs text-slate-500">Semester 3 • Academic Year 2026-2027</span>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
          {subjects.map((sub) => (
            <div key={sub.id} className="rounded-2xl border border-slate-200 bg-white/60 p-5 space-y-4 hover:border-blue-500/40 transition">
              <div className="flex items-start justify-between">
                <div>
                  <span className="px-2 py-0.5 rounded-md bg-blue-500/10 text-blue-400 font-mono text-xs font-bold border border-blue-500/20">
                    {sub.subjectCode}
                  </span>
                  <h4 className="text-sm font-bold text-slate-900 mt-2">{sub.subjectName}</h4>
                </div>
                <span className="text-xs font-bold text-indigo-400">{sub.credits} Credits</span>
              </div>

              <div className="text-xs text-slate-500 border-t border-slate-200/80 pt-3 space-y-1">
                <div className="flex justify-between">
                  <span>Department:</span>
                  <span className="text-slate-800">{sub.department}</span>
                </div>
                <div className="flex justify-between">
                  <span>Semester:</span>
                  <span className="text-slate-800">Semester {sub.semester}</span>
                </div>
                <div className="flex justify-between">
                  <span>Evaluation Schema:</span>
                  <span className="text-slate-800 font-mono">100 Marks Auto</span>
                </div>
              </div>

              <div className="pt-2 flex gap-2">
                <Link
                  to={`/teacher/marks?subjectId=${sub.id}`}
                  className="flex-1 text-center rounded-xl bg-slate-100 py-2 text-xs font-semibold text-slate-800 hover:bg-slate-200 transition"
                >
                  Enter Marks
                </Link>
                <Link
                  to={`/teacher/attendance?subjectId=${sub.id}`}
                  className="flex-1 text-center rounded-xl border border-slate-300 py-2 text-xs font-semibold text-slate-700 hover:bg-slate-100 transition"
                >
                  Attendance
                </Link>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};

export default TeacherDashboard;
