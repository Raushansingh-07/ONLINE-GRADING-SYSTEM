import React, { useEffect, useState } from 'react';
import { teacherApi } from '../../api/coreServices';
import Modal from '../../components/Modal';
import { GraduationCap, Plus, Edit3, Trash2, BookOpen } from 'lucide-react';

const ManageTeachers = () => {
  const [teachers, setTeachers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingTeacher, setEditingTeacher] = useState(null);

  const [formData, setFormData] = useState({
    employeeCode: '',
    name: '',
    email: '',
    phone: '',
    department: 'Computer Science',
    designation: 'Assistant Professor',
  });

  const loadTeachers = () => {
    setLoading(true);
    teacherApi.getAll()
      .then((res) => setTeachers(res.data || []))
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    loadTeachers();
  }, []);

  const handleOpenAdd = () => {
    setEditingTeacher(null);
    setFormData({
      employeeCode: `EMP-CS-${String(teachers.length + 101)}`,
      name: '',
      email: '',
      phone: '',
      department: 'Computer Science',
      designation: 'Assistant Professor',
    });
    setIsModalOpen(true);
  };

  const handleOpenEdit = (t) => {
    setEditingTeacher(t);
    setFormData({
      employeeCode: t.employeeCode,
      name: t.name,
      email: t.email,
      phone: t.phone || '',
      department: t.department,
      designation: t.designation,
    });
    setIsModalOpen(true);
  };

  const handleSave = async (e) => {
    e.preventDefault();
    try {
      if (editingTeacher) {
        await teacherApi.update(editingTeacher.id, formData);
      } else {
        await teacherApi.create(formData);
      }
      setIsModalOpen(false);
      loadTeachers();
    } catch (err) {
      alert(err.message || 'Error saving teacher');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to remove this faculty record?')) {
      try {
        await teacherApi.delete(id);
        loadTeachers();
      } catch (err) {
        alert(err.message || 'Error deleting faculty');
      }
    }
  };

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Faculty & Instructor Directory</h1>
          <p className="text-xs text-slate-500">
            Manage professors, lecturers, designations, and course assignments.
          </p>
        </div>
        <button
          onClick={handleOpenAdd}
          className="flex items-center gap-2 rounded-xl bg-purple-600 px-4 py-2.5 text-xs font-bold text-white shadow-lg shadow-purple-600/30 hover:bg-purple-500 transition"
        >
          <Plus className="h-4 w-4" />
          <span>Add Faculty Member</span>
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
        {teachers.map((t) => (
          <div key={t.id} className="rounded-2xl border border-slate-200 bg-white/60 p-5 space-y-4 hover:border-slate-300 transition">
            <div className="flex items-start justify-between">
              <div className="flex items-center gap-3">
                <div className="h-10 w-10 rounded-xl bg-purple-500/10 border border-purple-500/20 flex items-center justify-center font-bold text-purple-400">
                  {t.name.charAt(0)}
                </div>
                <div>
                  <h3 className="text-sm font-bold text-slate-900">{t.name}</h3>
                  <p className="text-[11px] text-purple-400 font-semibold">{t.designation}</p>
                </div>
              </div>
              <div className="flex items-center gap-1">
                <button
                  onClick={() => handleOpenEdit(t)}
                  className="p-1.5 text-slate-500 hover:text-white rounded-lg hover:bg-slate-100"
                >
                  <Edit3 className="h-3.5 w-3.5" />
                </button>
                <button
                  onClick={() => handleDelete(t.id)}
                  className="p-1.5 text-slate-500 hover:text-red-400 rounded-lg hover:bg-red-500/10"
                >
                  <Trash2 className="h-3.5 w-3.5" />
                </button>
              </div>
            </div>

            <div className="space-y-1.5 text-xs text-slate-500 border-t border-slate-200/80 pt-3">
              <div className="flex justify-between">
                <span>Employee Code:</span>
                <span className="font-mono text-slate-800">{t.employeeCode}</span>
              </div>
              <div className="flex justify-between">
                <span>Email:</span>
                <span className="text-slate-800">{t.email}</span>
              </div>
              <div className="flex justify-between">
                <span>Department:</span>
                <span className="text-slate-800">{t.department}</span>
              </div>
            </div>

            <div className="pt-2">
              <span className="text-[10px] uppercase font-bold text-slate-500 block mb-1.5">
                Assigned Subjects ({t.assignedSubjects?.length || 0})
              </span>
              <div className="flex flex-wrap gap-1.5">
                {t.assignedSubjects?.length > 0 ? (
                  t.assignedSubjects.map((sub) => (
                    <span
                      key={sub.id}
                      className="px-2 py-0.5 rounded-md bg-slate-100 text-[11px] font-mono text-slate-700 border border-slate-300/60"
                    >
                      {sub.subjectCode}
                    </span>
                  ))
                ) : (
                  <span className="text-[11px] text-slate-500 italic">No assigned subjects</span>
                )}
              </div>
            </div>
          </div>
        ))}
      </div>

      {/* Add / Edit Faculty Modal */}
      <Modal
        isOpen={isModalOpen}
        onClose={() => setIsModalOpen(false)}
        title={editingTeacher ? 'Edit Faculty Details' : 'Add New Faculty Member'}
      >
        <form onSubmit={handleSave} className="space-y-4">
          <div className="grid grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Employee Code</label>
              <input
                type="text"
                required
                disabled={!!editingTeacher}
                value={formData.employeeCode}
                onChange={(e) => setFormData({ ...formData, employeeCode: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Full Name</label>
              <input
                type="text"
                required
                value={formData.name}
                onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
          </div>

          <div className="grid grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Email Address</label>
              <input
                type="email"
                required
                disabled={!!editingTeacher}
                value={formData.email}
                onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Designation</label>
              <input
                type="text"
                required
                value={formData.designation}
                onChange={(e) => setFormData({ ...formData, designation: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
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
              className="rounded-xl bg-purple-600 px-5 py-2 text-xs font-bold text-white hover:bg-purple-500 transition"
            >
              Save Faculty
            </button>
          </div>
        </form>
      </Modal>
    </div>
  );
};

export default ManageTeachers;
