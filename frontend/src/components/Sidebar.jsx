import React from 'react';
import { NavLink } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import {
  LayoutDashboard,
  Users,
  GraduationCap,
  BookOpen,
  ClipboardList,
  CalendarCheck,
  BrainCircuit,
  FileSpreadsheet,
  AlertTriangle,
  Award,
  Settings,
  Activity
} from 'lucide-react';

const Sidebar = () => {
  const { user, isAdmin, isTeacher, isStudent } = useAuth();

  const getLinks = () => {
    if (isAdmin) {
      return [
        { name: 'Analytics Dashboard', path: '/admin/dashboard', icon: LayoutDashboard },
        { name: 'Manage Students', path: '/admin/students', icon: Users },
        { name: 'Faculty Management', path: '/admin/teachers', icon: GraduationCap },
        { name: 'Courses & Curriculum', path: '/admin/subjects', icon: BookOpen },
        { name: 'Batch AI Prediction', path: '/admin/predictions', icon: BrainCircuit },
      ];
    }
    if (isTeacher) {
      return [
        { name: 'Instructor Dashboard', path: '/teacher/dashboard', icon: LayoutDashboard },
        { name: 'Gradebook & Marks Entry', path: '/teacher/marks', icon: ClipboardList },
        { name: 'Attendance Register', path: '/teacher/attendance', icon: CalendarCheck },
        { name: 'At-Risk Early Warning', path: '/teacher/weak-students', icon: AlertTriangle },
      ];
    }
    if (isStudent) {
      return [
        { name: 'My Academic Dashboard', path: '/student/dashboard', icon: LayoutDashboard },
        { name: 'My Marksheet & GPA', path: '/student/marks', icon: Award },
        { name: 'Attendance Status', path: '/student/attendance', icon: CalendarCheck },
        { name: 'AI Prediction & Advice', path: '/student/ai-prediction', icon: BrainCircuit },
        { name: 'Official Transcript', path: '/student/transcript', icon: FileSpreadsheet },
      ];
    }
    return [];
  };

  const links = getLinks();

  return (
    <aside className="w-64 min-h-[calc(100vh-4rem)] border-r border-slate-200 bg-white/40 p-4 flex flex-col justify-between hidden md:flex">
      <div className="space-y-6">
        <div className="px-3">
          <p className="text-[11px] font-bold uppercase tracking-wider text-slate-500">
            {user?.role} PORTAL
          </p>
        </div>
        <nav className="space-y-1">
          {links.map((link) => {
            const Icon = link.icon;
            return (
              <NavLink
                key={link.path}
                to={link.path}
                className={({ isActive }) =>
                  `flex items-center gap-3 px-3 py-2.5 rounded-xl text-sm font-medium transition-all ${
                    isActive
                      ? 'bg-indigo-600/15 text-indigo-400 border border-indigo-500/30 shadow-sm'
                      : 'text-slate-500 hover:bg-slate-100/60 hover:text-slate-800'
                  }`
                }
              >
                <Icon className="h-4 w-4 shrink-0" />
                <span>{link.name}</span>
              </NavLink>
            );
          })}
        </nav>
      </div>

      <div className="p-3 rounded-xl bg-white border border-slate-200">
        <div className="flex items-center gap-2 text-xs text-slate-500">
          <Activity className="h-4 w-4 text-emerald-400 animate-pulse" />
          <span>System Status: <strong className="text-emerald-400">DBMS + ML Active</strong></span>
        </div>
      </div>
    </aside>
  );
};

export default Sidebar;
