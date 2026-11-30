import React from 'react';
import { useAuth } from '../context/AuthContext';
import { GraduationCap, LogOut, User, Sparkles, Bell } from 'lucide-react';
import { Link } from 'react-router-dom';

const Navbar = () => {
  const { user, logout, isAdmin, isTeacher, isStudent } = useAuth();

  return (
    <header className="sticky top-0 z-30 flex h-16 w-full items-center justify-between border-b border-slate-200 bg-white/80 px-6 backdrop-blur-md">
      <div className="flex items-center gap-3">
        <Link to="/" className="flex items-center gap-3 group">
          <img
            src="/images/vit_crest.svg"
            alt="VIT Crest"
            className="h-10 w-10 object-contain drop-shadow-md group-hover:scale-105 transition"
          />
          <div>
            <div className="flex items-center gap-2">
              <span className="text-base font-black tracking-tight text-slate-900 uppercase leading-none">
                VIT Chennai
              </span>
              <span className="hidden md:inline-block px-1.5 py-0.5 rounded text-[9px] font-bold uppercase tracking-wider bg-yellow-500/20 text-yellow-300 border border-yellow-500/30">
                A++
              </span>
            </div>
            <span className="text-[10px] text-slate-500 font-medium block">
              Vellore Institute of Technology, Chennai
            </span>
          </div>
        </Link>
      </div>

      <div className="flex items-center gap-4">
        {user ? (
          <div className="flex items-center gap-3">
            <div className="flex items-center gap-2 px-3 py-1.5 rounded-xl bg-slate-100/80 border border-slate-300/60">
              <div className="h-7 w-7 rounded-full bg-indigo-600 flex items-center justify-center font-bold text-xs text-white">
                {user.fullName ? user.fullName.charAt(0) : 'U'}
              </div>
              <div className="text-left hidden md:block">
                <p className="text-xs font-semibold text-slate-800 leading-tight">{user.fullName || user.username}</p>
                <div className="flex items-center gap-1">
                  <span className={`inline-block h-1.5 w-1.5 rounded-full ${
                    isAdmin ? 'bg-purple-400' : isTeacher ? 'bg-blue-400' : 'bg-emerald-400'
                  }`} />
                  <span className="text-[10px] uppercase font-bold tracking-wider text-slate-500">
                    {user.role}
                  </span>
                </div>
              </div>
            </div>

            <button
              onClick={logout}
              className="flex items-center gap-1.5 rounded-lg border border-red-500/20 bg-red-500/10 px-3 py-1.5 text-xs font-medium text-red-400 hover:bg-red-500/20 hover:text-red-300 transition"
              title="Logout"
            >
              <LogOut className="h-4 w-4" />
              <span className="hidden sm:inline">Logout</span>
            </button>
          </div>
        ) : (
          <div className="flex items-center gap-2">
            <Link
              to="/login"
              className="rounded-lg border border-slate-300 bg-slate-100/80 px-3.5 py-1.5 text-xs font-semibold text-slate-800 hover:bg-slate-200 transition"
            >
              Sign In
            </Link>
            <Link
              to="/register"
              className="rounded-lg bg-indigo-600 px-3.5 py-1.5 text-xs font-semibold text-white shadow-md hover:bg-indigo-500 transition"
            >
              Register
            </Link>
          </div>
        )}
      </div>
    </header>
  );
};

export default Navbar;
