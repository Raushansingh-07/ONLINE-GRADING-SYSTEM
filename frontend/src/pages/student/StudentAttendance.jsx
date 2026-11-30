import React, { useEffect, useState } from 'react';
import { studentApi } from '../../api/coreServices';
import { attendanceApi } from '../../api/academicServices';
import { CalendarCheck, AlertTriangle, CheckCircle2 } from 'lucide-react';

const StudentAttendance = () => {
  const [attendanceList, setAttendanceList] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    studentApi.getMyProfile()
      .then((res) => attendanceApi.getByStudent(res.data.id))
      .then((res) => setAttendanceList(res.data || []))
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

  const avgAttendance = attendanceList.length > 0
    ? (attendanceList.reduce((acc, curr) => acc + parseFloat(curr.attendancePercentage || 0), 0) / attendanceList.length).toFixed(1)
    : '0.0';

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div>
        <h1 className="text-2xl font-black tracking-tight text-slate-900">Course Attendance Summary</h1>
        <p className="text-xs text-slate-500">
          Track subject attendance registers, minimum university thresholds (75%), and eligibility status.
        </p>
      </div>

      {/* Aggregate Ring / Banner */}
      <div className="rounded-2xl border border-slate-200 bg-white/60 p-6 flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <span className="text-[11px] font-bold uppercase tracking-wider text-slate-500">Semester Average Attendance</span>
          <h2 className="text-4xl font-black text-slate-900 mt-1">{avgAttendance}%</h2>
          <p className="text-xs text-slate-500 mt-1">University mandatory requirement: 75.0%</p>
        </div>
        <div>
          {parseFloat(avgAttendance) >= 75.0 ? (
            <div className="flex items-center gap-2 rounded-xl bg-emerald-500/10 border border-emerald-500/30 px-4 py-2 text-xs font-bold text-emerald-400">
              <CheckCircle2 className="h-4 w-4" />
              <span>Examination Hall Ticket Eligible</span>
            </div>
          ) : (
            <div className="flex items-center gap-2 rounded-xl bg-rose-500/10 border border-rose-500/30 px-4 py-2 text-xs font-bold text-rose-400">
              <AlertTriangle className="h-4 w-4" />
              <span>Attendance Shortage Warning</span>
            </div>
          )}
        </div>
      </div>

      {/* Subject-Wise Bars */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-5">
        {attendanceList.map((a) => {
          const pct = parseFloat(a.attendancePercentage || 0);
          const isEligible = pct >= 75.0;

          return (
            <div key={a.id} className="rounded-2xl border border-slate-200 bg-white/60 p-5 space-y-4 shadow-sm">
              <div className="flex items-start justify-between">
                <div>
                  <span className="font-mono text-xs font-bold text-indigo-400">{a.subjectCode}</span>
                  <h4 className="text-sm font-bold text-slate-900 mt-1">{a.subjectName}</h4>
                </div>
                <span className={`text-lg font-black font-mono ${isEligible ? 'text-emerald-400' : 'text-rose-400'}`}>
                  {pct}%
                </span>
              </div>

              {/* Progress Bar */}
              <div className="space-y-1.5">
                <div className="h-2.5 w-full bg-slate-50 rounded-full overflow-hidden border border-slate-200">
                  <div
                    className={`h-full rounded-full transition-all duration-500 ${
                      isEligible ? 'bg-gradient-to-r from-emerald-500 to-teal-400' : 'bg-gradient-to-r from-rose-500 to-amber-500'
                    }`}
                    style={{ width: `${Math.min(100, pct)}%` }}
                  />
                </div>
                <div className="flex justify-between text-[11px] font-mono text-slate-500">
                  <span>Attended: {a.attendedClasses} / {a.totalClasses} classes</span>
                  <span>Threshold: 75%</span>
                </div>
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
};

export default StudentAttendance;
