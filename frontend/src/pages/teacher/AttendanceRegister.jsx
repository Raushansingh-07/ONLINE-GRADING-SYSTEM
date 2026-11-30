import React, { useEffect, useState } from 'react';
import { useSearchParams } from 'react-router-dom';
import { subjectApi, studentApi } from '../../api/coreServices';
import { attendanceApi } from '../../api/academicServices';
import { CalendarCheck, Save, CheckCircle2, AlertTriangle, RefreshCw } from 'lucide-react';

const AttendanceRegister = () => {
  const [searchParams] = useSearchParams();
  const [subjects, setSubjects] = useState([]);
  const [selectedSubjectId, setSelectedSubjectId] = useState(searchParams.get('subjectId') || '');
  const [students, setStudents] = useState([]);
  const [attendanceData, setAttendanceData] = useState({});
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);
  const [notification, setNotification] = useState('');

  useEffect(() => {
    subjectApi.getAll()
      .then((res) => {
        const subs = res.data || [];
        setSubjects(subs);
        if (!selectedSubjectId && subs.length > 0) {
          setSelectedSubjectId(String(subs[0].id));
        }
      })
      .catch((err) => console.error(err));
  }, []);

  const loadAttendance = () => {
    if (!selectedSubjectId) return;
    setLoading(true);
    Promise.all([studentApi.getAll(), attendanceApi.getBySubject(selectedSubjectId)])
      .then(([stuRes, attRes]) => {
        const stuList = stuRes.data || [];
        setStudents(stuList);

        const existingAtt = attRes.data || [];
        const initialMap = {};

        stuList.forEach((stu) => {
          const match = existingAtt.find((a) => a.studentId === stu.id);
          if (match) {
            initialMap[stu.id] = {
              totalClasses: match.totalClasses || 45,
              attendedClasses: match.attendedClasses || 38,
              percentage: match.attendancePercentage || 84.4,
            };
          } else {
            initialMap[stu.id] = {
              totalClasses: 45,
              attendedClasses: 38,
              percentage: 84.4,
            };
          }
        });

        setAttendanceData(initialMap);
      })
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    loadAttendance();
  }, [selectedSubjectId]);

  const handleAttendedChange = (studentId, attendedVal) => {
    const attended = Math.max(0, parseInt(attendedVal) || 0);
    setAttendanceData((prev) => {
      const current = prev[studentId] || { totalClasses: 45, attendedClasses: 0 };
      const total = current.totalClasses || 45;
      const validAttended = Math.min(attended, total);
      const pct = total > 0 ? (validAttended / total) * 100 : 0;
      return {
        ...prev,
        [studentId]: {
          totalClasses: total,
          attendedClasses: validAttended,
          percentage: pct.toFixed(1),
        },
      };
    });
  };

  const handleTotalChange = (studentId, totalVal) => {
    const total = Math.max(1, parseInt(totalVal) || 1);
    setAttendanceData((prev) => {
      const current = prev[studentId] || { attendedClasses: 0 };
      const attended = Math.min(current.attendedClasses || 0, total);
      const pct = total > 0 ? (attended / total) * 100 : 0;
      return {
        ...prev,
        [studentId]: {
          totalClasses: total,
          attendedClasses: attended,
          percentage: pct.toFixed(1),
        },
      };
    });
  };

  const handleSaveAll = async () => {
    setSaving(true);
    setNotification('');
    try {
      for (const studentId of Object.keys(attendanceData)) {
        await attendanceApi.record({
          studentId: parseInt(studentId),
          subjectId: parseInt(selectedSubjectId),
          totalClasses: attendanceData[studentId].totalClasses,
          attendedClasses: attendanceData[studentId].attendedClasses,
        });
      }
      setNotification('✅ Attendance register saved & AI risk factors updated!');
      loadAttendance();
    } catch (err) {
      setNotification('❌ Error updating attendance: ' + err.message);
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Attendance Register</h1>
          <p className="text-xs text-slate-500">
            Record class sessions, compute real-time attendance percentages, and flag low-attendance students.
          </p>
        </div>
        <div className="flex items-center gap-3">
          <select
            value={selectedSubjectId}
            onChange={(e) => setSelectedSubjectId(e.target.value)}
            className="rounded-xl bg-white border border-slate-300 px-4 py-2 text-xs font-semibold text-slate-900 focus:outline-none focus:ring-2 focus:ring-blue-500"
          >
            {subjects.map((s) => (
              <option key={s.id} value={s.id}>
                {s.subjectCode} - {s.subjectName}
              </option>
            ))}
          </select>
          <button
            onClick={handleSaveAll}
            disabled={saving}
            className="flex items-center gap-2 rounded-xl bg-blue-600 px-5 py-2.5 text-xs font-bold text-white shadow-lg shadow-blue-600/30 hover:bg-blue-500 transition disabled:opacity-50"
          >
            {saving ? <RefreshCw className="h-4 w-4 animate-spin" /> : <Save className="h-4 w-4" />}
            <span>{saving ? 'Recording...' : 'Save Attendance'}</span>
          </button>
        </div>
      </div>

      {notification && (
        <div className="rounded-xl bg-blue-500/10 border border-blue-500/30 p-3 text-xs text-blue-300">
          {notification}
        </div>
      )}

      {/* Attendance Table */}
      <div className="rounded-2xl border border-slate-200 bg-white/60 shadow-sm overflow-hidden">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-700">
            <thead className="border-b border-slate-200 bg-slate-50/50 text-[11px] uppercase tracking-wider text-slate-500">
              <tr>
                <th className="p-4 font-semibold">Student</th>
                <th className="p-4 font-semibold">Roll Number</th>
                <th className="p-4 font-semibold text-center">Total Held</th>
                <th className="p-4 font-semibold text-center">Classes Attended</th>
                <th className="p-4 font-semibold text-center">Percentage</th>
                <th className="p-4 font-semibold text-center">Eligibility (75%)</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60 font-mono">
              {loading ? (
                <tr>
                  <td colSpan="6" className="p-8 text-center text-slate-500 font-sans">
                    <div className="inline-block h-6 w-6 animate-spin rounded-full border-2 border-blue-500 border-t-transparent" />
                  </td>
                </tr>
              ) : (
                students.map((stu) => {
                  const att = attendanceData[stu.id] || { totalClasses: 45, attendedClasses: 38, percentage: 84.4 };
                  const isEligible = parseFloat(att.percentage) >= 75.0;
                  return (
                    <tr key={stu.id} className="hover:bg-slate-100/30 transition font-sans">
                      <td className="p-4 font-medium text-slate-900">{stu.name}</td>
                      <td className="p-4 font-mono text-slate-500 text-xs">{stu.rollNumber}</td>

                      <td className="p-2 text-center font-mono">
                        <input
                          type="number"
                          min="1"
                          max="100"
                          value={att.totalClasses}
                          onChange={(e) => handleTotalChange(stu.id, e.target.value)}
                          className="w-16 rounded-lg bg-slate-50 border border-slate-300 px-2 py-1 text-center font-mono text-xs text-slate-900"
                        />
                      </td>

                      <td className="p-2 text-center font-mono">
                        <input
                          type="number"
                          min="0"
                          max={att.totalClasses}
                          value={att.attendedClasses}
                          onChange={(e) => handleAttendedChange(stu.id, e.target.value)}
                          className="w-16 rounded-lg bg-slate-50 border border-slate-300 px-2 py-1 text-center font-mono text-xs text-slate-900"
                        />
                      </td>

                      <td className="p-4 text-center font-mono font-bold">
                        <span className={isEligible ? 'text-emerald-400' : 'text-rose-400'}>
                          {att.percentage}%
                        </span>
                      </td>

                      <td className="p-4 text-center">
                        {isEligible ? (
                          <span className="inline-flex items-center gap-1 text-[11px] font-bold text-emerald-400">
                            <CheckCircle2 className="h-3.5 w-3.5" />
                            Eligible
                          </span>
                        ) : (
                          <span className="inline-flex items-center gap-1 text-[11px] font-bold text-rose-400">
                            <AlertTriangle className="h-3.5 w-3.5" />
                            Shortage Flagged
                          </span>
                        )}
                      </td>
                    </tr>
                  );
                })
              )}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};

export default AttendanceRegister;
