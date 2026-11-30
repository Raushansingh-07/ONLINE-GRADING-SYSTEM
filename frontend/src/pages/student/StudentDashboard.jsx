import React, { useEffect, useState } from 'react';
import { studentApi } from '../../api/coreServices';
import { performanceApi, markApi, attendanceApi } from '../../api/academicServices';
import StatCard from '../../components/StatCard';
import { GradeBadge, RiskBadge } from '../../components/Badge';
import SubjectPerformanceChart from '../../components/charts/SubjectPerformanceChart';
import { Trophy, CalendarCheck, Award, BrainCircuit, ArrowRight, BookOpen, Download } from 'lucide-react';
import { Link } from 'react-router-dom';

const StudentDashboard = () => {
  const [student, setStudent] = useState(null);
  const [performance, setPerformance] = useState(null);
  const [marks, setMarks] = useState([]);
  const [attendance, setAttendance] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    studentApi.getMyProfile()
      .then((res) => {
        const s = res.data;
        setStudent(s);
        return Promise.all([
          performanceApi.getByStudent(s.id, s.semester),
          markApi.getByStudent(s.id),
          attendanceApi.getByStudent(s.id),
        ]);
      })
      .then(([perfRes, markRes, attRes]) => {
        setPerformance(perfRes.data);
        setMarks(markRes.data || []);
        setAttendance(attRes.data || []);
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
      {/* Student Welcome Header */}
      <div className="rounded-2xl border border-slate-200 bg-gradient-to-r from-indigo-900/40 via-purple-900/20 to-slate-900 p-6 flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <span className="text-[11px] font-bold uppercase tracking-wider text-indigo-400">Student Academic Portal</span>
          <h1 className="text-2xl font-black text-slate-900 mt-1">Hello, {student?.name || 'Student'}</h1>
          <p className="text-xs text-slate-700 mt-1">
            Roll No: <span className="font-mono text-indigo-300">{student?.rollNumber}</span> • {student?.department} • Semester {student?.semester} (Sec {student?.section})
          </p>
        </div>
        <div className="flex items-center gap-3">
          <Link
            to="/student/ai-prediction"
            className="flex items-center gap-2 rounded-xl bg-purple-600 px-4 py-2 text-xs font-bold text-white shadow-lg shadow-purple-600/30 hover:bg-purple-500 transition"
          >
            <BrainCircuit className="h-4 w-4" />
            <span>AI Score Forecast</span>
          </Link>
          <Link
            to="/student/transcript"
            className="flex items-center gap-2 rounded-xl border border-slate-300 bg-slate-100 px-4 py-2 text-xs font-bold text-slate-800 hover:bg-slate-200 transition"
          >
            <Download className="h-4 w-4" />
            <span>Official Transcript</span>
          </Link>
        </div>
      </div>

      {/* KPI Stats Grid */}
      <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
        <StatCard
          title="Current GPA"
          value={performance?.gpa ? Number(performance.gpa).toFixed(2) : '0.00'}
          subtitle="Out of 10.0 scale"
          icon={Trophy}
          color="indigo"
        />
        <StatCard
          title="Overall Marks %"
          value={performance?.percentage ? `${Number(performance.percentage).toFixed(1)}%` : '0.0%'}
          subtitle={`${performance?.passedSubjects || 0} passed / ${performance?.failedSubjects || 0} backlogs`}
          icon={Award}
          color="emerald"
        />
        <StatCard
          title="Attendance Record"
          value={student?.attendancePercentage ? `${student.attendancePercentage}%` : '85.0%'}
          subtitle="Requirement: 75% minimum"
          icon={CalendarCheck}
          color="cyan"
        />
        <StatCard
          title="Predicted Risk Level"
          value={student?.riskLevel === 'HIGH_RISK' ? 'High Risk' : student?.riskLevel === 'MEDIUM_RISK' ? 'Moderate' : 'Low Risk'}
          subtitle={student?.predictedGrade ? `Forecast Grade: ${student.predictedGrade}` : 'Optimal progression'}
          icon={BrainCircuit}
          color={student?.riskLevel === 'HIGH_RISK' ? 'rose' : student?.riskLevel === 'MEDIUM_RISK' ? 'amber' : 'emerald'}
        />
      </div>

      {/* Chart & Subject Breakdown */}
      <div className="grid grid-cols-1 gap-6 lg:grid-cols-3">
        <div className="lg:col-span-2 rounded-2xl border border-slate-200 bg-white/60 p-6 shadow-sm">
          <div className="flex items-center justify-between border-b border-slate-200 pb-4 mb-4">
            <div>
              <h3 className="text-sm font-bold text-slate-900 uppercase tracking-wider">Subject Performance Overview</h3>
              <p className="text-xs text-slate-500">Total marks obtained per subject out of 100</p>
            </div>
            <Link to="/student/marks" className="text-xs font-bold text-indigo-400 hover:text-indigo-300">
              Detailed Marksheet →
            </Link>
          </div>
          <SubjectPerformanceChart marks={marks} />
        </div>

        {/* Quick Subject Summary Cards */}
        <div className="rounded-2xl border border-slate-200 bg-white/60 p-6 shadow-sm space-y-4">
          <h3 className="text-sm font-bold text-slate-900 uppercase tracking-wider">Current Courses</h3>
          <div className="space-y-3">
            {marks.map((m) => (
              <div key={m.id} className="flex items-center justify-between p-3 rounded-xl bg-slate-50/60 border border-slate-200/80">
                <div>
                  <span className="font-mono text-xs font-bold text-indigo-400">{m.subjectCode}</span>
                  <p className="text-xs font-medium text-slate-800 leading-tight">{m.subjectName}</p>
                </div>
                <div className="text-right">
                  <span className="text-sm font-mono font-bold text-slate-900 block">{m.totalMarks}</span>
                  <GradeBadge grade={m.grade} />
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default StudentDashboard;
