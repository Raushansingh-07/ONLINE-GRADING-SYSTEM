import React, { useEffect, useState } from 'react';
import { useSearchParams } from 'react-router-dom';
import { reportApi } from '../../api/academicServices';
import { studentApi } from '../../api/coreServices';
import { Printer, Download, GraduationCap, CheckCircle2, ShieldCheck } from 'lucide-react';

const AcademicTranscript = () => {
  const [searchParams] = useSearchParams();
  const studentIdParam = searchParams.get('studentId');
  const [report, setReport] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchTranscript = async () => {
      setLoading(true);
      try {
        let studentId = studentIdParam;
        if (!studentId) {
          const profileRes = await studentApi.getMyProfile();
          studentId = profileRes.data.id;
        }
        const res = await reportApi.getTranscript(studentId);
        setReport(res.data);
      } catch (err) {
        console.error(err);
      } finally {
        setLoading(false);
      }
    };

    fetchTranscript();
  }, [studentIdParam]);

  const handlePrint = () => {
    window.print();
  };

  if (loading) {
    return (
      <div className="flex h-96 items-center justify-center">
        <div className="h-8 w-8 animate-spin rounded-full border-4 border-indigo-500 border-t-transparent" />
      </div>
    );
  }

  const s = report?.student || {};
  const perf = report?.performance || {};
  const marks = report?.marks || [];

  return (
    <div className="space-y-6">
      {/* Top action bar (hidden on print) */}
      <div className="flex items-center justify-between no-print">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Official Grade Report & Transcript</h1>
          <p className="text-xs text-slate-500">Institutional grade card with security verification hash.</p>
        </div>
        <button
          onClick={handlePrint}
          className="flex items-center gap-2 rounded-xl bg-indigo-600 px-5 py-2.5 text-xs font-bold text-white shadow-lg shadow-indigo-600/30 hover:bg-indigo-500 transition"
        >
          <Printer className="h-4 w-4" />
          <span>Print / Save PDF</span>
        </button>
      </div>

      {/* Printable Letterhead Transcript Card */}
      <div className="printable-card rounded-2xl border border-slate-200 bg-white text-slate-900 p-8 sm:p-12 shadow-2xl space-y-8 font-sans max-w-4xl mx-auto">
        {/* Header Letterhead */}
        <div className="border-b-2 border-slate-900 pb-6 text-center space-y-2">
          <div className="flex justify-center mb-2">
            <div className="h-12 w-12 rounded-xl bg-white flex items-center justify-center text-slate-900">
              <GraduationCap className="h-7 w-7" />
            </div>
          </div>
          <h2 className="text-2xl font-black tracking-wider uppercase text-slate-900">
            Vellore Institute of Technology, Chennai
          </h2>
          <p className="text-xs font-semibold text-slate-600 uppercase tracking-widest">
            Deemed to be University under section 3 of UGC Act, 1956 • Vandalur-Kelambakkam Road, Chennai - 600127
          </p>
          <div className="inline-block px-4 py-1 bg-slate-100 rounded-full border border-slate-300 text-xs font-bold uppercase text-slate-800 tracking-wider">
            Official Semester Grade Sheet • Academic Year 2026-2027
          </div>
        </div>

        {/* Student Metadata Box */}
        <div className="grid grid-cols-2 sm:grid-cols-4 gap-4 p-4 rounded-xl bg-slate-50 border border-slate-200 text-xs">
          <div>
            <span className="text-slate-500 block uppercase font-bold text-[10px]">Student Name</span>
            <span className="font-bold text-slate-900 text-sm">{s.name}</span>
          </div>
          <div>
            <span className="text-slate-500 block uppercase font-bold text-[10px]">Roll Number</span>
            <span className="font-mono font-bold text-slate-900 text-sm">{s.rollNumber}</span>
          </div>
          <div>
            <span className="text-slate-500 block uppercase font-bold text-[10px]">Department</span>
            <span className="font-bold text-slate-900">{s.department}</span>
          </div>
          <div>
            <span className="text-slate-500 block uppercase font-bold text-[10px]">Semester / Sec</span>
            <span className="font-bold text-slate-900">Semester {s.semester} - Section {s.section}</span>
          </div>
        </div>

        {/* Official Marks Matrix */}
        <div className="border border-slate-200 rounded-xl overflow-hidden">
          <table className="w-full text-left text-xs">
            <thead className="bg-slate-100 border-b border-slate-200 text-[11px] uppercase font-bold text-slate-700">
              <tr>
                <th className="p-3">Course Code</th>
                <th className="p-3">Course Title</th>
                <th className="p-3 text-center">Credits</th>
                <th className="p-3 text-center">Internal (20)</th>
                <th className="p-3 text-center">Assign (10)</th>
                <th className="p-3 text-center">Prac (20)</th>
                <th className="p-3 text-center">Mid (20)</th>
                <th className="p-3 text-center">Final (30)</th>
                <th className="p-3 text-center">Total (100)</th>
                <th className="p-3 text-center">Grade</th>
                <th className="p-3 text-center">GP</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 font-mono text-slate-800">
              {marks.map((m) => (
                <tr key={m.id}>
                  <td className="p-3 font-bold text-slate-900">{m.subjectCode}</td>
                  <td className="p-3 font-sans font-medium">{m.subjectName}</td>
                  <td className="p-3 text-center">{m.credits}</td>
                  <td className="p-3 text-center">{m.internalMarks}</td>
                  <td className="p-3 text-center">{m.assignmentMarks}</td>
                  <td className="p-3 text-center">{m.practicalMarks}</td>
                  <td className="p-3 text-center">{m.midtermMarks}</td>
                  <td className="p-3 text-center">{m.finalExamMarks}</td>
                  <td className="p-3 text-center font-bold text-slate-900">{m.totalMarks}</td>
                  <td className="p-3 text-center font-sans font-bold">{m.grade}</td>
                  <td className="p-3 text-center font-bold">{m.gradePoint}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>

        {/* Grade Summary Box */}
        <div className="grid grid-cols-2 sm:grid-cols-4 gap-4 p-5 rounded-xl bg-white text-slate-900 text-center">
          <div>
            <span className="text-[10px] uppercase tracking-wider text-slate-500 block font-bold">Total Scored</span>
            <span className="text-xl font-black font-mono mt-1 block">{perf.totalMarks} / {perf.maxMarks}</span>
          </div>
          <div>
            <span className="text-[10px] uppercase tracking-wider text-slate-500 block font-bold">Percentage</span>
            <span className="text-xl font-black font-mono mt-1 block">{Number(perf.percentage).toFixed(1)}%</span>
          </div>
          <div>
            <span className="text-[10px] uppercase tracking-wider text-indigo-400 block font-bold">Semester GPA</span>
            <span className="text-2xl font-black font-mono text-indigo-300 mt-1 block">{Number(perf.gpa).toFixed(2)}</span>
          </div>
          <div>
            <span className="text-[10px] uppercase tracking-wider text-emerald-400 block font-bold">Final Verdict</span>
            <span className="text-xs font-bold text-emerald-300 mt-2 block">{report?.finalVerdict}</span>
          </div>
        </div>

        {/* Signature & Authentication Stamp Area */}
        <div className="pt-12 grid grid-cols-3 gap-8 text-center text-xs text-slate-600 border-t border-slate-200">
          <div className="space-y-2">
            <div className="h-10" />
            <div className="border-t border-slate-400 pt-1 font-semibold text-slate-800">
              Evaluated by Faculty
            </div>
          </div>
          <div className="space-y-2">
            <div className="h-10 flex items-center justify-center text-slate-500">
              <ShieldCheck className="h-7 w-7 text-indigo-600" />
            </div>
            <div className="border-t border-slate-400 pt-1 font-semibold text-slate-800">
              Controller of Examinations
            </div>
          </div>
          <div className="space-y-2">
            <div className="h-10" />
            <div className="border-t border-slate-400 pt-1 font-semibold text-slate-800">
              Dean of Academic Affairs
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default AcademicTranscript;
