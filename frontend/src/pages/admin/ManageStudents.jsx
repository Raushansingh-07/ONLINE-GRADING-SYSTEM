import React, { useEffect, useState } from 'react';
import { studentApi } from '../../api/coreServices';
import { RiskBadge } from '../../components/Badge';
import Modal from '../../components/Modal';
import { Users, Search, Plus, Trash2, Edit3, Award, Sparkles } from 'lucide-react';
import { Link } from 'react-router-dom';

const ManageStudents = () => {
  const [students, setStudents] = useState([]);
  const [search, setSearch] = useState('');
  const [loading, setLoading] = useState(true);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingStudent, setEditingStudent] = useState(null);

  const [formData, setFormData] = useState({
    rollNumber: '',
    name: '',
    email: '',
    phone: '',
    department: 'Computer Science',
    semester: 3,
    section: 'A',
  });

  const loadStudents = (query = '') => {
    setLoading(true);
    studentApi.getAll({ search: query })
      .then((res) => setStudents(res.data || []))
      .catch((err) => console.error(err))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    loadStudents();
  }, []);

  const handleSearch = (e) => {
    e.preventDefault();
    loadStudents(search);
  };

  const handleOpenAdd = () => {
    setEditingStudent(null);
    setFormData({
      rollNumber: `CS2024-${String(students.length + 1).padStart(3, '0')}`,
      name: '',
      email: '',
      phone: '',
      department: 'Computer Science',
      semester: 3,
      section: 'A',
    });
    setIsModalOpen(true);
  };

  const handleOpenEdit = (s) => {
    setEditingStudent(s);
    setFormData({
      rollNumber: s.rollNumber,
      name: s.name,
      email: s.email,
      phone: s.phone || '',
      department: s.department,
      semester: s.semester,
      section: s.section,
    });
    setIsModalOpen(true);
  };

  const handleSave = async (e) => {
    e.preventDefault();
    try {
      if (editingStudent) {
        await studentApi.update(editingStudent.id, formData);
      } else {
        await studentApi.create(formData);
      }
      setIsModalOpen(false);
      loadStudents();
    } catch (err) {
      alert(err.message || 'Error saving student');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to remove this student?')) {
      try {
        await studentApi.delete(id);
        loadStudents();
      } catch (err) {
        alert(err.message || 'Error deleting student');
      }
    }
  };

  return (
    <div className="space-y-6 animate-in fade-in duration-300">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-black tracking-tight text-slate-900">Student Directory Management</h1>
          <p className="text-xs text-slate-500">
            View, search, create, and maintain active student academic profiles.
          </p>
        </div>
        <button
          onClick={handleOpenAdd}
          className="flex items-center gap-2 rounded-xl bg-indigo-600 px-4 py-2.5 text-xs font-bold text-white shadow-lg shadow-indigo-600/30 hover:bg-indigo-500 transition"
        >
          <Plus className="h-4 w-4" />
          <span>Add New Student</span>
        </button>
      </div>

      {/* Search Bar */}
      <form onSubmit={handleSearch} className="flex gap-3">
        <div className="relative flex-1">
          <Search className="absolute left-3.5 top-1/2 -translate-y-1/2 h-4 w-4 text-slate-500" />
          <input
            type="text"
            placeholder="Search by student name, roll number, or email..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            className="w-full pl-10 pr-4 py-2.5 bg-white/80 border border-slate-200 rounded-xl text-xs text-slate-900 placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-indigo-500"
          />
        </div>
        <button
          type="submit"
          className="rounded-xl bg-slate-100 px-5 py-2.5 text-xs font-semibold text-slate-800 hover:bg-slate-200 transition"
        >
          Search
        </button>
      </form>

      {/* Students Table */}
      <div className="rounded-2xl border border-slate-200 bg-white/60 shadow-sm overflow-hidden">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-700">
            <thead className="border-b border-slate-200 bg-slate-50/40 text-[11px] uppercase tracking-wider text-slate-500">
              <tr>
                <th className="p-4 font-semibold">Roll Number</th>
                <th className="p-4 font-semibold">Student Name</th>
                <th className="p-4 font-semibold">Dept / Sem</th>
                <th className="p-4 font-semibold">Current GPA</th>
                <th className="p-4 font-semibold">Attendance</th>
                <th className="p-4 font-semibold">AI Risk Level</th>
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
              ) : students.length > 0 ? (
                students.map((s) => (
                  <tr key={s.id} className="hover:bg-slate-100/30 transition">
                    <td className="p-4 font-mono font-bold text-indigo-400">{s.rollNumber}</td>
                    <td className="p-4 font-medium text-slate-900">
                      <div>
                        <span>{s.name}</span>
                        <span className="block text-[11px] text-slate-500">{s.email}</span>
                      </div>
                    </td>
                    <td className="p-4 text-slate-500">
                      {s.department} (Sem {s.semester}-{s.section})
                    </td>
                    <td className="p-4 font-bold text-emerald-400">
                      {s.currentGpa ? Number(s.currentGpa).toFixed(2) : 'N/A'}
                    </td>
                    <td className="p-4 font-semibold text-slate-700">
                      {s.attendancePercentage ? `${s.attendancePercentage}%` : '80.0%'}
                    </td>
                    <td className="p-4">
                      <RiskBadge riskLevel={s.riskLevel} />
                    </td>
                    <td className="p-4 text-right">
                      <div className="flex items-center justify-end gap-2">
                        <Link
                          to={`/student/transcript?studentId=${s.id}`}
                          className="rounded-lg p-1.5 text-slate-500 hover:bg-slate-100 hover:text-indigo-400 transition"
                          title="View Grade Transcript"
                        >
                          <Award className="h-4 w-4" />
                        </Link>
                        <button
                          onClick={() => handleOpenEdit(s)}
                          className="rounded-lg p-1.5 text-slate-500 hover:bg-slate-100 hover:text-white transition"
                          title="Edit Student"
                        >
                          <Edit3 className="h-4 w-4" />
                        </button>
                        <button
                          onClick={() => handleDelete(s.id)}
                          className="rounded-lg p-1.5 text-slate-500 hover:bg-red-500/20 hover:text-red-400 transition"
                          title="Delete Student"
                        >
                          <Trash2 className="h-4 w-4" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="7" className="p-8 text-center text-slate-500">
                    No student records found.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>

      {/* Add / Edit Student Modal */}
      <Modal
        isOpen={isModalOpen}
        onClose={() => setIsModalOpen(false)}
        title={editingStudent ? 'Edit Student Details' : 'Add New Student Profile'}
      >
        <form onSubmit={handleSave} className="space-y-4">
          <div className="grid grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Roll Number</label>
              <input
                type="text"
                required
                disabled={!!editingStudent}
                value={formData.rollNumber}
                onChange={(e) => setFormData({ ...formData, rollNumber: e.target.value })}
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
                disabled={!!editingStudent}
                value={formData.email}
                onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Phone Number</label>
              <input
                type="text"
                value={formData.phone}
                onChange={(e) => setFormData({ ...formData, phone: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
          </div>

          <div className="grid grid-cols-3 gap-3">
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Department</label>
              <select
                value={formData.department}
                onChange={(e) => setFormData({ ...formData, department: e.target.value })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              >
                <option value="Computer Science">Computer Science</option>
                <option value="Information Technology">Information Technology</option>
              </select>
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Semester</label>
              <input
                type="number"
                min="1"
                max="8"
                value={formData.semester}
                onChange={(e) => setFormData({ ...formData, semester: parseInt(e.target.value) || 1 })}
                className="w-full rounded-xl bg-slate-50 border border-slate-200 px-3 py-2 text-xs text-slate-900"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Section</label>
              <input
                type="text"
                value={formData.section}
                onChange={(e) => setFormData({ ...formData, section: e.target.value })}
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
              className="rounded-xl bg-indigo-600 px-5 py-2 text-xs font-bold text-white hover:bg-indigo-500 transition"
            >
              Save Student
            </button>
          </div>
        </form>
      </Modal>
    </div>
  );
};

export default ManageStudents;
