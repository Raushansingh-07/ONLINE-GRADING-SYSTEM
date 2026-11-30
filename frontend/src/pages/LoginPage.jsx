import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import {
  GraduationCap,
  Lock,
  Mail,
  UserCheck,
  AlertCircle,
  ArrowRight,
  ShieldCheck,
  Sparkles,
  Users,
  CheckCircle2,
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

const LoginPage = () => {
  const [username, setUsername] = useState('admin@example.com');
  const [password, setPassword] = useState('admin123');
  const [activeRoleTab, setActiveRoleTab] = useState('ADMIN');
  const [error, setError] = useState('');
  const [showPassword, setShowPassword] = useState(false);
  const [bgIndex, setBgIndex] = useState(0);
  const { login, loading } = useAuth();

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

  const handleRoleSelect = (role) => {
    setActiveRoleTab(role);
    if (role === 'ADMIN') {
      setUsername('admin@example.com');
      setPassword('admin123');
    } else if (role === 'TEACHER') {
      setUsername('teacher@example.com');
      setPassword('teacher123');
    } else if (role === 'STUDENT') {
      setUsername('student@example.com');
      setPassword('student123');
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    const res = await login(username, password);
    if (!res.success) {
      setError(res.error || 'Invalid username or password');
    }
  };

  return (
    <div className="relative min-h-screen bg-slate-950 flex flex-col justify-center py-10 sm:px-6 lg:px-8 overflow-hidden selection:bg-indigo-500 selection:text-white">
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
      <div className="sm:mx-auto sm:w-full sm:max-w-md text-center z-10 px-4">
        <Link to="/" className="inline-flex items-center gap-3 group mb-2">
          <img
            src="/images/vit_crest.svg"
            alt="VIT Crest"
            className="h-12 w-12 object-contain drop-shadow-xl group-hover:scale-105 transition duration-300"
          />
          <div className="text-left">
            <div className="flex items-center gap-2">
              <span className="text-lg font-black tracking-tight text-white uppercase">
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

      {/* Main Attractive Login Box Container */}
      <div className="mt-4 sm:mx-auto sm:w-full sm:max-w-lg z-10 px-4">
        <div className="relative group">
          {/* Radiant Multi-Color Ambient Glow Effect */}
          <div className="absolute -inset-1 bg-gradient-to-r from-blue-600 via-indigo-500 to-purple-600 rounded-3xl blur-xl opacity-50 group-hover:opacity-75 transition duration-500" />

          {/* Ultra-Modern Glassmorphic Box */}
          <div className="relative bg-slate-900/85 border border-white/20 py-8 px-6 sm:px-10 shadow-2xl rounded-3xl backdrop-blur-2xl ring-1 ring-white/10 space-y-6">
            <div className="text-center space-y-1">
              <span className="inline-flex items-center gap-1.5 px-3 py-1 rounded-full bg-blue-500/15 border border-blue-400/30 text-xs font-bold uppercase tracking-wider text-blue-300">
                <Sparkles className="h-3.5 w-3.5 text-yellow-400" />
                <span>Academic Portal Authentication</span>
              </span>
              <h2 className="text-2xl sm:text-3xl font-black tracking-tight text-white pt-1">
                Sign In to AutoGrade
              </h2>
              <p className="text-xs text-slate-300 font-normal">
                Select your institutional role to pre-fill demo credentials
              </p>
            </div>

            {/* Attractive 1-Click Role Switcher */}
            <div className="space-y-2">
              <div className="grid grid-cols-3 gap-2 bg-slate-950/70 p-1.5 rounded-2xl border border-white/15 shadow-inner backdrop-blur-md">
                <button
                  type="button"
                  onClick={() => handleRoleSelect('ADMIN')}
                  className={`flex flex-col items-center py-2.5 px-2 rounded-xl text-xs font-bold transition-all duration-200 ${
                    activeRoleTab === 'ADMIN'
                      ? 'bg-gradient-to-r from-purple-600 to-indigo-600 text-white shadow-lg shadow-purple-600/40 border border-purple-400/30 scale-[1.02]'
                      : 'text-slate-400 hover:text-slate-200 hover:bg-white/5'
                  }`}
                >
                  <ShieldCheck className="h-4 w-4 mb-0.5" />
                  <span>Admin</span>
                </button>

                <button
                  type="button"
                  onClick={() => handleRoleSelect('TEACHER')}
                  className={`flex flex-col items-center py-2.5 px-2 rounded-xl text-xs font-bold transition-all duration-200 ${
                    activeRoleTab === 'TEACHER'
                      ? 'bg-gradient-to-r from-blue-600 to-indigo-600 text-white shadow-lg shadow-blue-600/40 border border-blue-400/30 scale-[1.02]'
                      : 'text-slate-400 hover:text-slate-200 hover:bg-white/5'
                  }`}
                >
                  <UserCheck className="h-4 w-4 mb-0.5" />
                  <span>Faculty</span>
                </button>

                <button
                  type="button"
                  onClick={() => handleRoleSelect('STUDENT')}
                  className={`flex flex-col items-center py-2.5 px-2 rounded-xl text-xs font-bold transition-all duration-200 ${
                    activeRoleTab === 'STUDENT'
                      ? 'bg-gradient-to-r from-emerald-600 to-teal-600 text-white shadow-lg shadow-emerald-600/40 border border-emerald-400/30 scale-[1.02]'
                      : 'text-slate-400 hover:text-slate-200 hover:bg-white/5'
                  }`}
                >
                  <GraduationCap className="h-4 w-4 mb-0.5" />
                  <span>Student</span>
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
              <div>
                <label className="block text-xs font-bold uppercase tracking-wider text-slate-300 mb-1.5">
                  Institutional Email or Username
                </label>
                <div className="relative rounded-2xl shadow-inner">
                  <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-400">
                    <Mail className="h-4 w-4" />
                  </div>
                  <input
                    type="text"
                    required
                    value={username}
                    onChange={(e) => setUsername(e.target.value)}
                    className="block w-full pl-11 pr-4 py-3 bg-slate-950/70 border border-white/15 rounded-2xl text-sm text-white placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-blue-500/60 focus:border-blue-400 transition-all shadow-inner backdrop-blur-md"
                    placeholder="e.g. admin@example.com"
                  />
                </div>
              </div>

              <div>
                <label className="block text-xs font-bold uppercase tracking-wider text-slate-300 mb-1.5">
                  Password
                </label>
                <div className="relative rounded-2xl shadow-inner">
                  <div className="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-slate-400">
                    <Lock className="h-4 w-4" />
                  </div>
                  <input
                    type={showPassword ? 'text' : 'password'}
                    required
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    className="block w-full pl-11 pr-11 py-3 bg-slate-950/70 border border-white/15 rounded-2xl text-sm text-white placeholder-slate-500 focus:outline-none focus:ring-2 focus:ring-blue-500/60 focus:border-blue-400 transition-all shadow-inner backdrop-blur-md"
                    placeholder="Enter your account password"
                  />
                  <button
                    type="button"
                    onClick={() => setShowPassword(!showPassword)}
                    className="absolute inset-y-0 right-0 pr-3.5 flex items-center text-slate-400 hover:text-slate-200"
                  >
                    {showPassword ? <EyeOff className="h-4 w-4" /> : <Eye className="h-4 w-4" />}
                  </button>
                </div>
              </div>

              {/* Glowing High-Impact Sign In Button */}
              <button
                type="submit"
                disabled={loading}
                className="w-full mt-2 flex items-center justify-center gap-2 rounded-2xl bg-gradient-to-r from-blue-600 via-indigo-600 to-purple-600 py-3.5 text-sm font-bold text-white shadow-xl shadow-blue-600/40 hover:from-blue-500 hover:to-purple-500 hover:scale-[1.01] active:scale-[0.99] transition-all duration-200 disabled:opacity-50"
              >
                {loading ? (
                  <span className="inline-block h-5 w-5 border-2 border-white border-t-transparent rounded-full animate-spin" />
                ) : (
                  <>
                    <span>Sign In to Dashboard</span>
                    <ArrowRight className="h-4 w-4" />
                  </>
                )}
              </button>
            </form>

            {/* Attractive Registration CTA Box */}
            <div className="pt-2 border-t border-white/10 space-y-3 text-center">
              <div className="flex items-center justify-between text-xs text-slate-300 bg-slate-950/60 p-3.5 rounded-2xl border border-white/15 backdrop-blur-md">
                <span>New to VIT Chennai AutoGrade?</span>
                <Link
                  to="/register"
                  className="font-bold text-yellow-300 hover:text-yellow-200 transition flex items-center gap-1.5 hover:underline underline-offset-4"
                >
                  <span>Register Now</span>
                  <ArrowRight className="h-3.5 w-3.5" />
                </Link>
              </div>

              <div>
                <Link
                  to="/"
                  className="text-xs text-slate-400 hover:text-white transition inline-flex items-center gap-1 font-medium"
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

export default LoginPage;
