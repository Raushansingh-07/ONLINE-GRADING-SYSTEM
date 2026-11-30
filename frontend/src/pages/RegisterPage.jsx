import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import {
  GraduationCap,
  Lock,
  Mail,
  User,
  Phone,
  BookOpen,
  AlertCircle,
  ArrowRight,
  CheckCircle2,
  UserPlus,
  Award,
  Sparkles,
  Calendar,
  Briefcase,
  Building2,
  Eye,
  EyeOff
} from 'lucide-react';
import { Link } from 'react-router-dom';

const vitCampusImages = [
  { url: '/images/vit_chennai_1.jpg', title: 'Main Entrance & Gate' },
  { url: '/images/vit_chennai_2.png', title: 'Academic Complex' },
  { url: '/images/vit_chennai_3.jpg', title: 'Ramanujan Block' },
  { url: '/images/vit_chennai_4.jpg', title: 'Central Library' },
];

const RegisterPage = () => {
  const [role, setRole] = useState('STUDENT');
  const [formData, setFormData] = useState({
    fullName: '',
    username: '',
    email: '',
    password: '',
    confirmPassword: '',
    phone: '',
    department: 'Computer Science',
    // Student specific
    rollNumber: '',
    semester: 1,
    section: 'A',
    dateOfBirth: '',
    // Teacher specific
    employeeCode: '',
    designation: 'Assistant Professor',
  });

  const [error, setError] = useState('');
  const [showPassword, setShowPassword] = useState(false);
  const [bgIndex, setBgIndex] = useState(0);
  const { register, loading } = useAuth();

  // Smooth background cycling every 2 seconds with cached images
  useEffect(() => {
    vitCampusImages.forEach((img) => {
      const i = new Image();
      i.src = img.url;
    });

    const timer = setInterval(() => {
      setBgIndex((prev) => (prev + 1) % vitCampusImages.length);
    }, 2000);
    return () => clearInterval(timer);
  }, []);

  const handleChange = (field, value) => {
    setFormData((prev) => ({ ...prev, [field]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    if (formData.password !== formData.confirmPassword) {
      setError('Passwords do not match');
      return;
    }

    if (formData.password.length < 6) {
      setError('Password must be at least 6 characters');
      return;
    }

    const payload = {
      fullName: formData.fullName,
      username: formData.username,
      email: formData.email,
      password: formData.password,
      role: role,
      phone: formData.phone,
      department: formData.department,
      ...(role === 'STUDENT'
        ? {
            rollNumber: formData.rollNumber || `CS2024-${Math.floor(100 + Math.random() * 900)}`,
            semester: parseInt(formData.semester) || 1,
            section: formData.section || 'A',
            dateOfBirth: formData.dateOfBirth || null,
          }
        : {
            employeeCode: formData.employeeCode || `EMP-CS-${Math.floor(100 + Math.random() * 900)}`,
            designation: formData.designation || 'Assistant Professor',
          }),
    };

    const res = await register(payload);
    if (!res.success) {
      setError(res.error || 'Registration failed');
    }
  };

  return (
    <div className="relative min-h-screen bg-slate-50 flex flex-col justify-center py-10 sm:px-6 lg:px-8 overflow-hidden selection:bg-indigo-500 selection:text-slate-900">
      {/* Dynamic Smooth Background Slideshow */}
      <div className="fixed inset-0 z-0 overflow-hidden pointer-events-none">
        {vitCampusImages.map((item, idx) => (
          <div
            key={idx}
            className={`absolute inset-0 bg-cover bg-center transition-opacity duration-1000 ease-in-out filter brightness-110 contrast-105 ${
              idx === bgIndex ? 'opacity-100 scale-105' : 'opacity-0 scale-100'
            }`}
            style={{ backgroundImage: `url(${item.url})` }}
          />
        ))}

        {/* Ambient luminous gradient overlay */}
        <div className="absolute inset-0 bg-gradient-to-r from-slate-950/75 via-slate-950/45 to-blue-950/30" />
        <div className="absolute inset-0 bg-gradient-to-b from-slate-950/50 via-transparent to-slate-950/80" />
      </div>

      {/* College Top Brand Header */}
      <div className="sm:mx-auto sm:w-full sm:max-w-xl text-center z-10 px-4">
        <Link to="/" className="inline-flex items-center gap-3 group mb-2">
          <img
            src="/images/vit_crest.svg"
            alt="VIT Crest"
            className="h-12 w-12 object-contain drop-shadow-xl group-hover:scale-105 transition duration-300"
          />
          <div className="text-left">
            <div className="flex items-center gap-2">
              <span className="text-lg font-black tracking-tight text-slate-900 uppercase">
                VIT Chennai
              </span>
              <span className="px-1.5 py-0.2 rounded text-[9px] font-bold uppercase tracking-wider bg-yellow-500/20 text-yellow-300 border border-yellow-500/40">
                NAAC A++
              </span>
            </div>
            <span className="text-[11px] text-blue-200 font-medium block">
              Vellore Institute of Technology, Chennai
            </span>
          </div>
        </Link>
      </div>

      {/* Main Attractive Registration Box */}
      <div className="mt-4 sm:mx-auto sm:w-full sm:max-w-2xl z-10 px-4">
        <div className="relative group">
          {/* Radiant Multi-Color Ambient Glow Effect */}
          <div className="absolute -inset-1 bg-gradient-to-r from-emerald-600 via-blue-600 to-purple-600 rounded-3xl blur-xl opacity-50 group-hover:opacity-75 transition duration-500" />

          {/* Ultra-Modern Glassmorphic Card */}
          <div className="relative bg-white/85 border border-white/20 py-8 px-6 sm:px-10 shadow-2xl rounded-3xl backdrop-blur-2xl ring-1 ring-white/10 space-y-6">
            <div className="text-center space-y-1">
              <span className="inline-flex items-center gap-1.5 px-3 py-1 rounded-full bg-emerald-500/15 border border-emerald-400/30 text-xs font-bold uppercase tracking-wider text-emerald-300">
                <Sparkles className="h-3.5 w-3.5 text-yellow-400" />
                <span>New Institutional Profile Registration</span>
              </span>
              <h2 className="text-2xl sm:text-3xl font-black tracking-tight text-white pt-1">
                Join VIT Chennai AutoGrade
              </h2>
              <p className="text-xs text-slate-700 font-normal">
                Select your academic status and configure your student or faculty profile
              </p>
            </div>

            {/* Interactive Role Selection Tabs */}
            <div className="space-y-2">
              <div className="grid grid-cols-2 gap-3 bg-slate-50/70 p-1.5 rounded-2xl border border-white/15 shadow-inner backdrop-blur-md">
                <button
                  type="button"
                  onClick={() => setRole('STUDENT')}
                  className={`flex items-center justify-center gap-2.5 py-3 px-4 rounded-xl text-xs font-bold transition-all duration-200 ${
                    role === 'STUDENT'
                      ? 'bg-gradient-to-r from-emerald-600 to-teal-600 text-white shadow-lg shadow-emerald-600/40 border border-emerald-400/30 scale-[1.01]'
                      : 'text-slate-500 hover:text-slate-800 hover:bg-white/5'
                  }`}
                >
                  <GraduationCap className="h-4 w-4" />
                  <span>Student Registration</span>
                </button>
                <button
                  type="button"
                  onClick={() => setRole('TEACHER')}
                  className={`flex items-center justify-center gap-2.5 py-3 px-4 rounded-xl text-xs font-bold transition-all duration-200 ${
                    role === 'TEACHER'
                      ? 'bg-gradient-to-r from-blue-600 to-indigo-600 text-white shadow-lg shadow-blue-600/40 border border-blue-400/30 scale-[1.01]'
                      : 'text-slate-500 hover:text-slate-800 hover:bg-white/5'
                  }`}
                >
                  <User className="h-4 w-4" />
                  <span>Faculty / Teacher</span>
                </button>
              </div>
            </div>

            {error && (
              <div className="flex items-center gap-2.5 rounded-2xl bg-red-500/15 border border-red-500/30 p-3.5 text-xs text-red-300 animate-in fade-in">
                <AlertCircle className="h-4 w-4 shrink-0 text-red-400" />
                <span className="font-medium">{error}</span>
              </div>
            )}

            <form className="space-y-4" onSubmit={handleSubmit}>
              {/* Name & Username */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1.5">
                    Full Name *
                  </label>
                  <div className="relative rounded-2xl shadow-inner">
                    <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-500">
                      <User className="h-4 w-4" />
                    </div>
                    <input
                      type="text"
                      required
                      value={formData.fullName}
                      onChange={(e) => handleChange('fullName', e.target.value)}
                      className="block w-full pl-11 pr-4 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 transition-all shadow-inner backdrop-blur-md"
                      placeholder="e.g. Vikramaditya Roy"
                    />
                  </div>
                </div>

                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1.5">
                    Username *
                  </label>
                  <input
                    type="text"
                    required
                    value={formData.username}
                    onChange={(e) => handleChange('username', e.target.value)}
                    className="block w-full px-4 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 transition-all shadow-inner backdrop-blur-md"
                    placeholder="e.g. vikram_roy"
                  />
                </div>
              </div>

              {/* Email & Phone */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1.5">
                    Email Address *
                  </label>
                  <div className="relative rounded-2xl shadow-inner">
                    <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-500">
                      <Mail className="h-4 w-4" />
                    </div>
                    <input
                      type="email"
                      required
                      value={formData.email}
                      onChange={(e) => handleChange('email', e.target.value)}
                      className="block w-full pl-11 pr-4 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 transition-all shadow-inner backdrop-blur-md"
                      placeholder="you@example.com"
                    />
                  </div>
                </div>

                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1.5">
                    Phone Number
                  </label>
                  <div className="relative rounded-2xl shadow-inner">
                    <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-500">
                      <Phone className="h-4 w-4" />
                    </div>
                    <input
                      type="tel"
                      value={formData.phone}
                      onChange={(e) => handleChange('phone', e.target.value)}
                      className="block w-full pl-11 pr-4 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 transition-all shadow-inner backdrop-blur-md"
                      placeholder="+91 98765 43210"
                    />
                  </div>
                </div>
              </div>

              {/* Password & Confirm Password */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1.5">
                    Password *
                  </label>
                  <div className="relative rounded-2xl shadow-inner">
                    <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-500">
                      <Lock className="h-4 w-4" />
                    </div>
                    <input
                      type={showPassword ? 'text' : 'password'}
                      required
                      value={formData.password}
                      onChange={(e) => handleChange('password', e.target.value)}
                      className="block w-full pl-11 pr-11 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 transition-all shadow-inner backdrop-blur-md"
                      placeholder="Min 6 characters"
                    />
                    <button
                      type="button"
                      onClick={() => setShowPassword(!showPassword)}
                      className="absolute inset-y-0 right-0 pr-3.5 flex items-center text-slate-500 hover:text-slate-800"
                    >
                      {showPassword ? <EyeOff className="h-4 w-4" /> : <Eye className="h-4 w-4" />}
                    </button>
                  </div>
                </div>

                <div>
                  <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1.5">
                    Confirm Password *
                  </label>
                  <div className="relative rounded-2xl shadow-inner">
                    <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-500">
                      <Lock className="h-4 w-4" />
                    </div>
                    <input
                      type="password"
                      required
                      value={formData.confirmPassword}
                      onChange={(e) => handleChange('confirmPassword', e.target.value)}
                      className="block w-full pl-11 pr-4 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 transition-all shadow-inner backdrop-blur-md"
                      placeholder="Repeat password"
                    />
                  </div>
                </div>
              </div>

              {/* Department */}
              <div>
                <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1.5">
                  Academic School / Department
                </label>
                <div className="relative rounded-2xl shadow-inner">
                  <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-500">
                    <Building2 className="h-4 w-4" />
                  </div>
                  <select
                    value={formData.department}
                    onChange={(e) => handleChange('department', e.target.value)}
                    className="block w-full pl-11 pr-4 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 transition-all shadow-inner backdrop-blur-md"
                  >
                    <option value="Computer Science">School of Computer Science & Engineering (SCOPE)</option>
                    <option value="Information Technology">School of Information Technology</option>
                    <option value="Electronics & Communication">School of Electronics Engineering (SENSE)</option>
                    <option value="Mechanical Engineering">School of Mechanical Engineering (SMEC)</option>
                  </select>
                </div>
              </div>

              {/* Student Specific Fields */}
              {role === 'STUDENT' && (
                <div className="pt-3 border-t border-white/10 space-y-3">
                  <div className="flex items-center gap-1.5 text-[11px] font-bold uppercase tracking-wider text-emerald-300">
                    <GraduationCap className="h-3.5 w-3.5" />
                    <span>Student Academic Cohort & Details</span>
                  </div>
                  <div className="grid grid-cols-3 gap-3">
                    <div>
                      <label className="block text-[11px] font-bold uppercase tracking-wider text-slate-500 mb-1">
                        Roll Number
                      </label>
                      <input
                        type="text"
                        value={formData.rollNumber}
                        onChange={(e) => handleChange('rollNumber', e.target.value)}
                        placeholder="e.g. 24BCE1024"
                        className="block w-full px-3 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 font-mono placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 shadow-inner"
                      />
                    </div>

                    <div>
                      <label className="block text-[11px] font-bold uppercase tracking-wider text-slate-500 mb-1">
                        Semester
                      </label>
                      <select
                        value={formData.semester}
                        onChange={(e) => handleChange('semester', e.target.value)}
                        className="block w-full px-3 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 shadow-inner"
                      >
                        {[1, 2, 3, 4, 5, 6, 7, 8].map((sem) => (
                          <option key={sem} value={sem}>
                            Semester {sem}
                          </option>
                        ))}
                      </select>
                    </div>

                    <div>
                      <label className="block text-[11px] font-bold uppercase tracking-wider text-slate-500 mb-1">
                        Section
                      </label>
                      <select
                        value={formData.section}
                        onChange={(e) => handleChange('section', e.target.value)}
                        className="block w-full px-3 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 shadow-inner"
                      >
                        <option value="A">Section A</option>
                        <option value="B">Section B</option>
                        <option value="C">Section C</option>
                      </select>
                    </div>
                  </div>

                  <div>
                    <label className="block text-[11px] font-bold uppercase tracking-wider text-slate-500 mb-1">
                      Date of Birth
                    </label>
                    <input
                      type="date"
                      value={formData.dateOfBirth}
                      onChange={(e) => handleChange('dateOfBirth', e.target.value)}
                      className="block w-full px-3 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 focus:outline-none focus:ring-2 focus:ring-emerald-500/60 focus:border-emerald-400 shadow-inner"
                    />
                  </div>
                </div>
              )}

              {/* Teacher Specific Fields */}
              {role === 'TEACHER' && (
                <div className="pt-3 border-t border-white/10 space-y-3">
                  <div className="flex items-center gap-1.5 text-[11px] font-bold uppercase tracking-wider text-blue-300">
                    <Briefcase className="h-3.5 w-3.5" />
                    <span>Faculty Credentials & Designation</span>
                  </div>
                  <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                    <div>
                      <label className="block text-[11px] font-bold uppercase tracking-wider text-slate-500 mb-1">
                        Employee Code
                      </label>
                      <input
                        type="text"
                        value={formData.employeeCode}
                        onChange={(e) => handleChange('employeeCode', e.target.value)}
                        placeholder="e.g. EMP-VIT-108"
                        className="block w-full px-3 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 font-mono placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-blue-500/60 focus:border-blue-400 shadow-inner"
                      />
                    </div>

                    <div>
                      <label className="block text-[11px] font-bold uppercase tracking-wider text-slate-500 mb-1">
                        Designation
                      </label>
                      <select
                        value={formData.designation}
                        onChange={(e) => handleChange('designation', e.target.value)}
                        className="block w-full px-3 py-2.5 bg-slate-50/70 border border-white/15 rounded-2xl text-xs text-slate-900 focus:outline-none focus:ring-2 focus:ring-blue-500/60 focus:border-blue-400 shadow-inner"
                      >
                        <option value="Assistant Professor">Assistant Professor</option>
                        <option value="Associate Professor">Associate Professor</option>
                        <option value="Professor">Professor</option>
                        <option value="Senior Professor">Senior Professor</option>
                      </select>
                    </div>
                  </div>
                </div>
              )}

              {/* High-Impact Glowing Register Button */}
              <button
                type="submit"
                disabled={loading}
                className="w-full mt-3 flex items-center justify-center gap-2 rounded-2xl bg-gradient-to-r from-emerald-600 via-teal-600 to-blue-600 py-3.5 text-sm font-bold text-white shadow-xl shadow-emerald-600/40 hover:from-emerald-500 hover:to-blue-500 hover:scale-[1.01] active:scale-[0.99] transition-all duration-200 disabled:opacity-50"
              >
                {loading ? (
                  <span className="inline-block h-5 w-5 border-2 border-white border-t-transparent rounded-full animate-spin" />
                ) : (
                  <>
                    <UserPlus className="h-4 w-4" />
                    <span>Complete Registration</span>
                  </>
                )}
              </button>
            </form>

            {/* Switch to Login */}
            <div className="pt-2 border-t border-white/10 space-y-3 text-center">
              <div className="flex items-center justify-between text-xs text-slate-700 bg-slate-50/60 p-3.5 rounded-2xl border border-white/15 backdrop-blur-md">
                <span>Already registered with VIT Chennai?</span>
                <Link
                  to="/login"
                  className="font-bold text-yellow-300 hover:text-yellow-200 transition flex items-center gap-1.5 hover:underline underline-offset-4"
                >
                  <span>Sign In here</span>
                  <ArrowRight className="h-3.5 w-3.5" />
                </Link>
              </div>

              <div>
                <Link
                  to="/"
                  className="text-xs text-slate-500 hover:text-white transition inline-flex items-center gap-1 font-medium"
                >
                  ← Return to VIT Chennai Home Overview
                </Link>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default RegisterPage;
