import React, { useEffect, useState } from 'react';
import { useSearchParams } from 'react-router-dom';
import { subjectApi, studentApi } from '../../api/coreServices';
import { markApi } from '../../api/academicServices';
import { GradeBadge } from '../../components/Badge';
import { ClipboardList, Save, CheckCircle2, AlertCircle, RefreshCw, Calculator } from 'lucide-react';

const MarksGradebook = () => {
  const [searchParams] = useSearchParams();
  const [subjects, setSubjects] = useState([]);
  const [selectedSubjectId, setSelectedSubjectId] = useState(searchParams.get('subjectId') || '');
  const [students, setStudents] = useState([]);
  const [marksData, setMarksData] = useState({});
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);
  const [notification, setNotification] = useState('');

  // Formula-based client calculation for instant preview
  const computeClientGrade = (intVal = 0, asgnVal = 0, pracVal = 0, midVal = 0, finalVal = 0) => {
    const total = Number(intVal || 0) + Number(asgnVal || 0) + Number(pracVal || 0) + Number(midVal || 0) + Number(finalVal || 0);
    const pct = total;
    let grade = 'F';
    let gp = 0.0;
    if (pct >= 90) { grade = 'A+'; gp = 10.0; }
    else if (pct >= 80) { grade = 'A'; gp = 9.0; }
    else if (pct >= 70) { grade = 'B+'; gp = 8.0; }
    else if (pct >= 60) { grade = 'B'; gp = 7.0; }
    else if (pct >= 50) { grade = 'C'; gp = 6.0; }
    else if (pct >= 40) { grade = 'D'; gp = 5.0; }
    return { total: total.toFixed(1), percentage: pct.toFixed(1), grade, gradePoint: gp.toFixed(1), isPassed: pct >= 40 };
  };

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

  const loadGradebook = () => {
    if (!selectedSubjectId) return;
    setLoading(true);
    Promise.all([studentApi.getAll(), markApi.getBySubject(selectedSubjectId)])
      .then(([stuRes, markRes]) => {
        const stuList = stuRes.data || [];
        setStudents(stuList);

        const existingMarks = markRes.data || [];
        const initialMap = {};

        stuList.forEach((stu) => {
          const match = existingMarks.find((m) => m.studentId === stu.id);
          if (match) {
            initialMap[stu.id] = {
              internalMarks: match.internalMarks,
              assignmentMarks: match.assignmentMarks,
              practicalMarks: match.practicalMarks,
              midtermMarks: match.midtermMarks,
              finalExamMarks: match.finalExamMarks,
              totalMarks: match.totalMarks,
              grade: match.grade,
              gradePoint: match.gradePoint,
              isPassed: match.isPassed,
            };
          } else {
            initialMap[stu.id] = {
              internalMarks: 15.0,
              assignmentMarks: 8.0,
              practicalMarks: 15.0,
              midtermMarks: 15.0,
              finalExamMarks: 22.0,
              ...computeClientGrade(15, 8, 15, 15, 22),
            };
          }
        });

        setMarksData(initialMap);
      })
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    loadGradebook();
  }, [selectedSubjectId]);

  const handleInputChange = (studentId, field, value) => {
    const numVal = parseFloat(value) || 0;
    setMarksData((prev) => {
      const current = { ...prev[studentId], [field]: numVal };
      const computed = computeClientGrade(
        current.internalMarks,
        current.assignmentMarks,
        current.practicalMarks,
        current.midtermMarks,
        current.finalExamMarks
      );
      return {
        ...prev,
        [studentId]: {
          ...current,
          ...computed,
        },
      };
    });
  };

  const handleSaveAll = async () => {
    setSaving(true);
    setNotification('');
    try {
      const payloadList = Object.keys(marksData).map((studentId) => ({
        studentId: parseInt(studentId),
        subjectId: parseInt(selectedSubjectId),
        internalMarks: marksData[studentId].internalMarks,
        assignmentMarks: marksData[studentId].assignmentMarks,
        practicalMarks: marksData[studentId].practicalMarks,
        midtermMarks: marksData[studentId].midtermMarks,
        finalExamMarks: marksData[studentId].finalExamMarks,
      }));

      await markApi.saveBatch(payloadList);
      setNotification('✅ All marks saved! DBMS updated & ML performance predictions recalibrated.');
      loadGradebook();
    } catch (err) {
      setNotification('❌ Error saving marks: ' + err.message);
    } finally {
      setSaving(false);
    }
  };

  const selectedSubject = subjects.find((s) => String(s.id) === String(selectedSubjectId));

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Interactive Faculty Gradebook</h1>
          <p className="text-xs text-slate-500">
            Real-time automated grade calculations, totals, percentages, and database synchronization.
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
            className="flex items-center gap-2 rounded-xl bg-gradient-to-r from-blue-600 to-indigo-600 px-5 py-2.5 text-xs font-bold text-white shadow-lg shadow-blue-600/30 hover:from-blue-500 hover:to-indigo-500 transition disabled:opacity-50"
          >
            {saving ? <RefreshCw className="h-4 w-4 animate-spin" /> : <Save className="h-4 w-4" />}
            <span>{saving ? 'Computing & Storing...' : 'Save All Marks'}</span>
          </button>
        </div>
      </div>

      {notification && (
        <div className="rounded-xl bg-blue-500/10 border border-blue-500/30 p-3 text-xs text-blue-300">
          {notification}
        </div>
      )}

      {/* Grade Schema Alert */}
      <div className="rounded-2xl border border-slate-200 bg-white/60 p-4 flex items-center justify-between">
        <div className="flex items-center gap-2 text-xs text-slate-700">
          <Calculator className="h-4 w-4 text-blue-400" />
          <span>
            Active Course: <strong className="text-white">{selectedSubject?.subjectName || 'Course'}</strong> ({selectedSubject?.subjectCode}) • Max: Internal (20) + Assignment (10) + Practical (20) + Midterm (20) + Final Exam (30) = 100 Marks
          </span>
        </div>
        <span className="text-[11px] font-bold px-2 py-0.5 rounded bg-emerald-500/10 text-emerald-400 border border-emerald-500/20">
          Pass Threshold: 40%
        </span>
      </div>

      {/* Interactive Gradebook Table */}
      <div className="rounded-2xl border border-slate-200 bg-white/60 shadow-sm overflow-hidden">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-700">
            <thead className="border-b border-slate-200 bg-slate-50/50 text-[11px] uppercase tracking-wider text-slate-500">
              <tr>
                <th className="p-4 font-semibold">Student Name</th>
                <th className="p-4 font-semibold">Roll No</th>
                <th className="p-4 font-semibold text-center">Internal (20)</th>
                <th className="p-4 font-semibold text-center">Asgn (10)</th>
                <th className="p-4 font-semibold text-center">Prac (20)</th>
                <th className="p-4 font-semibold text-center">Midterm (20)</th>
                <th className="p-4 font-semibold text-center">Final (30)</th>
                <th className="p-4 font-semibold text-center">Total (100)</th>
                <th className="p-4 font-semibold text-center">Grade</th>
                <th className="p-4 font-semibold text-center">Status</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60 font-mono">
              {loading ? (
                <tr>
                  <td colSpan="10" className="p-8 text-center text-slate-500 font-sans">
                    <div className="inline-block h-6 w-6 animate-spin rounded-full border-2 border-blue-500 border-t-transparent" />
                  </td>
                </tr>
              ) : (
                students.map((stu) => {
                  const m = marksData[stu.id] || {};
                  return (
                    <tr key={stu.id} className="hover:bg-slate-100/30 transition font-sans">
                      <td className="p-4 font-medium text-slate-900">{stu.name}</td>
                      <td className="p-4 font-mono text-slate-500 text-xs">{stu.rollNumber}</td>
                      
                      {/* Internal */}
                      <td className="p-2 text-center">
                        <input
                          type="number"
                          min="0"
                          max="20"
                          step="0.5"
                          value={m.internalMarks !== undefined ? m.internalMarks : ''}
                          onChange={(e) => handleInputChange(stu.id, 'internalMarks', e.target.value)}
                          className="w-16 rounded-lg bg-slate-50 border border-slate-300 px-2 py-1 text-center font-mono text-xs text-slate-900 focus:ring-1 focus:ring-blue-500"
                        />
                      </td>

                      {/* Assignment */}
                      <td className="p-2 text-center">
                        <input
                          type="number"
                          min="0"
                          max="10"
                          step="0.5"
                          value={m.assignmentMarks !== undefined ? m.assignmentMarks : ''}
                          onChange={(e) => handleInputChange(stu.id, 'assignmentMarks', e.target.value)}
                          className="w-16 rounded-lg bg-slate-50 border border-slate-300 px-2 py-1 text-center font-mono text-xs text-slate-900 focus:ring-1 focus:ring-blue-500"
                        />
                      </td>

                      {/* Practical */}
                      <td className="p-2 text-center">
                        <input
                          type="number"
                          min="0"
                          max="20"
                          step="0.5"
                          value={m.practicalMarks !== undefined ? m.practicalMarks : ''}
                          onChange={(e) => handleInputChange(stu.id, 'practicalMarks', e.target.value)}
                          className="w-16 rounded-lg bg-slate-50 border border-slate-300 px-2 py-1 text-center font-mono text-xs text-slate-900 focus:ring-1 focus:ring-blue-500"
                        />
                      </td>

                      {/* Midterm */}
                      <td className="p-2 text-center">
                        <input
                          type="number"
                          min="0"
                          max="20"
                          step="0.5"
                          value={m.midtermMarks !== undefined ? m.midtermMarks : ''}
                          onChange={(e) => handleInputChange(stu.id, 'midtermMarks', e.target.value)}
                          className="w-16 rounded-lg bg-slate-50 border border-slate-300 px-2 py-1 text-center font-mono text-xs text-slate-900 focus:ring-1 focus:ring-blue-500"
                        />
                      </td>

                      {/* Final Exam */}
                      <td className="p-2 text-center">
                        <input
                          type="number"
                          min="0"
                          max="30"
                          step="0.5"
                          value={m.finalExamMarks !== undefined ? m.finalExamMarks : ''}
                          onChange={(e) => handleInputChange(stu.id, 'finalExamMarks', e.target.value)}
                          className="w-16 rounded-lg bg-slate-50 border border-slate-300 px-2 py-1 text-center font-mono text-xs text-slate-900 focus:ring-1 focus:ring-blue-500"
                        />
                      </td>

                      {/* Live Total */}
                      <td className="p-4 text-center font-mono font-bold text-slate-900">
                        {m.totalMarks || '0.0'}
                      </td>

                      {/* Live Grade Preview */}
                      <td className="p-4 text-center">
                        <GradeBadge grade={m.grade} />
                      </td>

                      {/* Status */}
                      <td className="p-4 text-center">
                        {m.isPassed ? (
                          <span className="text-[11px] font-bold text-emerald-400">PASSED</span>
                        ) : (
                          <span className="text-[11px] font-bold text-rose-400">BACKLOG</span>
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

export default MarksGradebook;
