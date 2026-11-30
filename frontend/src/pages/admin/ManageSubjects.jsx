import React, { useEffect, useState } from 'react';
import { subjectApi, teacherApi } from '../../api/coreServices';
import Modal from '../../components/Modal';
import { BookOpen, Plus, Edit3, Trash2 } from 'lucide-react';

const ManageSubjects = () => {
  const [subjects, setSubjects] = useState([]);
  const [teachers, setTeachers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingSubject, setEditingSubject] = useState(null);

  const [formData, setFormData] = useState({
    subjectCode: '',
    subjectName: '',
    credits: 3,
    semester: 3,
    department: 'Computer Science',
    teacherId: '',
  });

  const loadData = () => {
    setLoading(true);
    Promise.all([subjectApi.getAll(), teacherApi.getAll()])
      .then(([subRes, teachRes]) => {
        setSubjects(subRes.data || []);
        setTeachers(teachRes.data || []);
      })
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    loadData();
  }, []);

  const handleOpenAdd = () => {
    setEditingSubject(null);
    setFormData({
      subjectCode: `CS30${subjects.length + 1}`,
      subjectName: '',
      credits: 3,
      semester: 3,
      department: 'Computer Science',
      teacherId: teachers.length > 0 ? teachers[0].id : '',
    });
    setIsModalOpen(true);
  };

  const handleOpenEdit = (s) => {
    setEditingSubject(s);
    setFormData({
      subjectCode: s.subjectCode,
      subjectName: s.subjectName,
      credits: s.credits,
      semester: s.semester,
      department: s.department,
      teacherId: s.teacherId || '',
    });
    setIsModalOpen(true);
  };

  const handleSave = async (e) => {
    e.preventDefault();
    try {
      if (editingSubject) {
        await subjectApi.update(editingSubject.id, formData);
      } else {
        await subjectApi.create(formData);
      }
      setIsModalOpen(false);
      loadData();
    } catch (err) {
      alert(err.message || 'Error saving subject');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to remove this subject?')) {
      try {
        await subjectApi.delete(id);
        loadData();
      } catch (err) {
        alert(err.message || 'Error deleting subject');
      }
    }
  };

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Course Catalog & Curriculum</h1>
          <p className="text-xs text-slate-500">
            Configure academic subjects, assigned course credits, and faculty instructors.
          </p>
        </div>
        <button
          onClick={handleOpenAdd}
          className="flex items-center gap-2 rounded-xl bg-blue-600 px-4 py-2.5 text-xs font-bold text-white shadow-lg shadow-blue-600/30 hover:bg-blue-500 transition"
        >
          <Plus className="h-4 w-4" />
          <span>Add Course / Subject</span>
        </button>
      </div>

      <div className="rounded-2xl border border-slate-200 bg-white/60 shadow-sm overflow-hidden">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-700">
            <thead className="border-b border-slate-200 bg-slate-50/40 text-[11px] uppercase tracking-wider text-slate-500">
              <tr>
                <th className="p-4 font-semibold">Subject Code</th>
                <th className="p-4 font-semibold">Course Title</th>
                <th className="p-4 font-semibold">Credits</th>
                <th className="p-4 font-semibold">Semester / Dept</th>
                <th className="p-4 font-semibold">Assigned Faculty</th>
                <th className="p-4 font-semibold">Max Breakdown</th>
                <th className="p-4 font-semibold text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60">
              {loading ? (
                <tr>
                  <td colSpan="7" className="p-8 text-center text-slate-500">
                    <div className="inline-block h-6 w-6 animate-spin rounded-full border-2 border-indigo-500 border-t-transparent" />
                  </td>
                </tr>
              ) : (
                subjects.map((sub) => (
                  <tr key={sub.id} className="hover:bg-slate-100/30 transition">
                    <td className="p-4 font-mono font-bold text-blue-400">{sub.subjectCode}</td>
                    <td className="p-4 font-medium text-slate-900">{sub.subjectName}</td>
                    <td className="p-4 font-bold text-indigo-300">{sub.credits} Credits</td>
                    <td className="p-4 text-slate-500">
                      Sem {sub.semester} ({sub.department})
                    </td>
                    <td className="p-4 text-slate-800">{sub.teacherName || 'Unassigned'}</td>
                    <td className="p-4 font-mono text-[11px] text-slate-500">
                      20 Int + 10 Asgn + 20 Prac + 20 Mid + 30 Final = 100
                    </td>
                    <td className="p-4 text-right">
                      <div className="flex items-center justify-end gap-2">
                        <button
                          onClick={() => handleOpenEdit(sub)}
                          className="rounded-lg p-1.5 text-slate-500 hover:bg-slate-100 hover:text-white transition"
                        >
                          <Edit3 className="h-4 w-4" />
                        </button>
                        <button
                          onClick={() => handleDelete(sub.id)}
                          className="rounded-lg p-1.5 text-slate-500 hover:bg-red-500/20 hover:text-red-400 transition"
                        >
                          <Trash2 className="h-4 w-4" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
      </div>

      {/* Add / Edit Subject Modal */}
      <Modal
        isOpen={isModalOpen}
        onClose={() => setIsModalOpen(false)}
        title={editingSubject ? 'Edit Course Details' : 'Add New Course / Subject'}
      >
        <form onSubmit={handleSave} className="space-y-4">
          <div className="grid grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Subject Code</label>
              <input
                type="text"
                required
                disabled={!!editingSubject}
                value={formData.subjectCode}
                onChange={(e) => setFormData({ ...formData, subjectCode: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Course Title</label>
              <input
                type="text"
                required
                value={formData.subjectName}
                onChange={(e) => setFormData({ ...formData, subjectName: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
          </div>

          <div className="grid grid-cols-3 gap-3">
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Credits</label>
              <input
                type="number"
                min="1"
                max="6"
                value={formData.credits}
                onChange={(e) => setFormData({ ...formData, credits: parseInt(e.target.value) || 3 })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Semester</label>
              <input
                type="number"
                min="1"
                max="8"
                value={formData.semester}
                onChange={(e) => setFormData({ ...formData, semester: parseInt(e.target.value) || 3 })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Instructor</label>
              <select
                value={formData.teacherId}
                onChange={(e) => setFormData({ ...formData, teacherId: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              >
                <option value="">Unassigned</option>
                {teachers.map((t) => (
                  <option key={t.id} value={t.id}>
                    {t.name}
                  </option>
                ))}
              </select>
            </div>
          </div>

          <div className="flex justify-end gap-3 pt-4 border-t border-slate-200">
            <button
              type="button"
              onClick={() => setIsModalOpen(false)}
              className="rounded-xl border border-slate-300 px-4 py-2 text-xs font-semibold text-slate-700 hover:bg-slate-100 transition"
            >
              Cancel
            </button>
            <button
              type="submit"
              className="rounded-xl bg-blue-600 px-5 py-2 text-xs font-bold text-white hover:bg-blue-500 transition"
            >
              Save Course
            </button>
          </div>
        </form>
      </Modal>
    </div>
  );
};

export default ManageSubjects;
