import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import {
  GraduationCap,
  Database,
  BrainCircuit,
  Sparkles,
  ShieldCheck,
  CheckCircle2,
  BarChart3,
  Users,
  ArrowRight,
  Award,
  BookOpen,
  ChevronRight
} from 'lucide-react';
import { analyticsApi } from '../api/academicServices';

const vitCampusImages = [
  { url: '/images/vit_chennai_1.jpg', title: 'Main Entrance & Gate' },
  { url: '/images/vit_chennai_2.png', title: 'Academic Complex' },
  { url: '/images/vit_chennai_3.jpg', title: 'Ramanujan Block' },
  { url: '/images/vit_chennai_4.jpg', title: 'Central Library' },
];

const LandingPage = () => {
  const [bgIndex, setBgIndex] = useState(0);
  const [stats, setStats] = useState({
    totalStudents: 25,
    totalTeachers: 6,
    totalSubjects: 8,
    averageGpa: 7.82,
    passPercentage: 91.5,
  });

  // Preload images into browser memory to eliminate loading flicker
  useEffect(() => {
    vitCampusImages.forEach((img) => {
      const image = new Image();
      image.src = img.url;
    });
  }, []);

  // Smooth dynamic background dissolve
  useEffect(() => {
    const timer = setInterval(() => {
      setBgIndex((prev) => (prev + 1) % vitCampusImages.length);
    }, 2500);
    return () => clearInterval(timer);
  }, []);

  useEffect(() => {
    analyticsApi
      .getPublicSummary()
      .then((res) => {
        if (res.data) setStats(res.data);
      })
      .catch(() => {});
  }, []);

  return (
    <div className="relative min-h-screen text-slate-100 overflow-x-hidden selection:bg-indigo-500 selection:text-white bg-slate-950">
      {/* Dynamic Background Image Layers (Ultra-Smooth Cross-Fade Transition) */}
      <div className="fixed inset-0 z-0 overflow-hidden pointer-events-none">
        {vitCampusImages.map((item, idx) => (
          <div
            key={idx}
            className={`absolute inset-0 bg-cover bg-center filter brightness-115 contrast-105 transition-opacity duration-1000 ease-in-out ${
              idx === bgIndex
                ? 'opacity-100 scale-105 z-10 transition-transform duration-[4000ms] ease-out'
                : 'opacity-0 scale-100 z-0 transition-transform duration-1000 ease-in'
            }`}
            style={{
              backgroundImage: `url(${item.url})`,
              willChange: 'opacity, transform',
              backfaceVisibility: 'hidden',
              transform: 'translateZ(0)',
            }}
          />
        ))}

        {/* Luminous VIT Chennai ambient overlay */}
        <div className="absolute inset-0 bg-gradient-to-r from-slate-950/65 via-slate-950/35 to-blue-950/20 z-20" />
        <div className="absolute inset-0 bg-gradient-to-b from-slate-950/40 via-transparent to-slate-950/70 z-20" />
      </div>

      {/* Main Content (Z-Index 10 above dynamic background) */}
      <div className="relative z-10 flex flex-col min-h-screen">
        {/* Top Header / Navigation Bar with Official VIT Logo */}
        <header className="border-b border-white/15 bg-slate-950/70 backdrop-blur-md sticky top-0 z-50">
          <div className="mx-auto max-w-7xl px-4 sm:px-6 py-3.5 flex items-center justify-between">
            <Link to="/" className="flex items-center gap-3 group">
              <img
                src="/images/vit_logo.svg"
                alt="VIT Chennai Logo"
                className="h-10 sm:h-12 w-auto object-contain drop-shadow-md group-hover:scale-105 transition duration-200"
              />
            </Link>

            <div className="flex items-center gap-3">
              <Link
                to="/login"
                className="rounded-xl border border-white/20 bg-slate-900/80 px-4 py-2 text-xs sm:text-sm font-semibold text-white hover:bg-white/10 transition"
              >
                Sign In
              </Link>
              <Link
                to="/register"
                className="flex items-center gap-1.5 rounded-xl bg-gradient-to-r from-blue-600 via-indigo-600 to-purple-600 px-4 sm:px-5 py-2 text-xs sm:text-sm font-bold text-white shadow-lg shadow-blue-600/30 hover:from-blue-500 hover:to-purple-500 transition"
              >
                <span>Register</span>
                <ArrowRight className="h-4 w-4" />
              </Link>
            </div>
          </div>
        </header>

        {/* Clean, Prestigious Hero Section */}
        <main className="flex-1 mx-auto max-w-7xl px-4 sm:px-6 pt-10 sm:pt-16 pb-16 w-full">
          <div className="grid grid-cols-1 lg:grid-cols-12 gap-8 items-center">
            {/* Left Column: Headline & College Branding */}
            <div className="lg:col-span-7 space-y-6 text-left p-6 sm:p-10 rounded-3xl bg-slate-950/50 border border-white/15 backdrop-blur-md shadow-2xl">
              <div className="inline-flex items-center gap-2 rounded-full border border-yellow-400/40 bg-yellow-400/10 px-4 py-1.5 text-xs font-bold uppercase tracking-wider text-yellow-300 backdrop-blur-md">
                <Sparkles className="h-3.5 w-3.5 text-yellow-400" />
                <span>WELCOME TO VIT CHENNAI</span>
              </div>

              <h1 className="text-3xl sm:text-5xl lg:text-6xl font-black tracking-tight text-white leading-tight">
                World-class engineering education with a{' '}
                <span className="bg-gradient-to-r from-yellow-300 via-blue-300 to-indigo-300 bg-clip-text text-transparent">
                  global edge.
                </span>
              </h1>

              <p className="text-sm sm:text-base text-slate-200 leading-relaxed font-normal">
                Vellore Institute of Technology, Chennai is a premier institution offering future-ready engineering programmes.
                This Automated Student Grading System utilizes a 3NF Relational Database engine and Machine Learning intelligence to streamline marks evaluation, calculate semester GPAs, and provide early academic intervention recommendations.
              </p>

              {/* Clean Action Buttons */}
              <div className="flex flex-wrap items-center gap-4 pt-1">
                <Link
                  to="/login"
                  className="flex items-center gap-2 rounded-2xl bg-gradient-to-r from-blue-600 via-indigo-600 to-purple-600 px-6 sm:px-8 py-3.5 text-sm font-bold text-white shadow-xl shadow-blue-600/40 hover:from-blue-500 hover:to-purple-500 hover:scale-[1.01] active:scale-[0.99] transition duration-200"
                >
                  <span>Access Academic Portal</span>
                  <ArrowRight className="h-4 w-4" />
                </Link>
                <Link
                  to="/register"
                  className="flex items-center gap-2 rounded-2xl border border-yellow-400/50 bg-yellow-400/10 px-6 py-3.5 text-sm font-bold text-yellow-300 hover:bg-yellow-400/20 backdrop-blur-md transition"
                >
                  <span>Student & Faculty Sign Up</span>
                </Link>
              </div>

              {/* VIT Chennai Key Milestone Cards */}
              <div className="grid grid-cols-3 gap-3 pt-4 border-t border-white/10">
                <div className="rounded-2xl border border-white/10 bg-slate-900/70 p-4 backdrop-blur-md shadow-lg text-left">
                  <span className="text-2xl sm:text-3xl font-black text-white block">1984</span>
                  <span className="text-xs font-semibold text-blue-300 block mt-1">Legacy of VIT</span>
                </div>
                <div className="rounded-2xl border border-white/10 bg-slate-900/70 p-4 backdrop-blur-md shadow-lg text-left">
                  <span className="text-2xl sm:text-3xl font-black text-yellow-300 block">2010</span>
                  <span className="text-xs font-semibold text-slate-300 block mt-1">Chennai Campus</span>
                </div>
                <div className="rounded-2xl border border-white/10 bg-slate-900/70 p-4 backdrop-blur-md shadow-lg text-left">
                  <span className="text-2xl sm:text-3xl font-black text-emerald-300 block">1000+</span>
                  <span className="text-xs font-semibold text-emerald-200 block mt-1">Placements Yearly</span>
                </div>
              </div>
            </div>

            {/* Right Column: Sleek Institutional Portal Access Card */}
            <div className="lg:col-span-5 space-y-4">
              <div className="rounded-3xl border border-white/20 bg-slate-900/85 p-6 sm:p-8 backdrop-blur-2xl shadow-2xl space-y-6">
                <div className="flex items-center justify-between border-b border-white/10 pb-4">
                  <div className="flex items-center gap-3">
                    <img
                      src="/images/vit_crest.svg"
                      alt="VIT Crest"
                      className="h-10 w-10 object-contain drop-shadow"
                    />
                    <div>
                      <span className="text-[10px] font-bold uppercase tracking-wider text-yellow-400 block">
                        Vellore Institute of Technology
                      </span>
                      <h3 className="text-base font-bold text-white">
                        Academic Grading Gateway
                      </h3>
                    </div>
                  </div>
                  <span className="px-2 py-0.5 rounded text-[10px] font-bold uppercase tracking-wider bg-emerald-500/20 text-emerald-300 border border-emerald-500/30">
                    Live Portal
                  </span>
                </div>

                <p className="text-xs text-slate-300 leading-relaxed font-normal">
                  Integrated academic evaluation matrix computing internal continuous assessments, laboratory practicals, midterms, and final exam marks into official weighted semester GPAs.
                </p>

                {/* Direct Role Portal Links */}
                <div className="space-y-2.5">
                  <span className="text-[11px] font-bold uppercase tracking-wider text-slate-400 block">
                    Institutional Role Portals:
                  </span>

                  <Link
                    to="/login"
                    className="flex items-center justify-between p-3 rounded-2xl bg-slate-950/70 border border-purple-500/30 hover:border-purple-500 transition group"
                  >
                    <div className="flex items-center gap-3">
                      <div className="h-8 w-8 rounded-xl bg-purple-500/20 text-purple-300 flex items-center justify-center font-bold text-xs">
                        <ShieldCheck className="h-4 w-4" />
                      </div>
                      <div className="text-left">
                        <span className="text-xs font-bold text-white group-hover:text-purple-300 transition block">
                          Administrative Portal
                        </span>
                        <span className="text-[10px] text-slate-400 block">
                          Curriculum, Roster & Batch ML Predictions
                        </span>
                      </div>
                    </div>
                    <ChevronRight className="h-4 w-4 text-slate-400 group-hover:text-white transition" />
                  </Link>

                  <Link
                    to="/login"
                    className="flex items-center justify-between p-3 rounded-2xl bg-slate-950/70 border border-blue-500/30 hover:border-blue-500 transition group"
                  >
                    <div className="flex items-center gap-3">
                      <div className="h-8 w-8 rounded-xl bg-blue-500/20 text-blue-300 flex items-center justify-center font-bold text-xs">
                        <BookOpen className="h-4 w-4" />
                      </div>
                      <div className="text-left">
                        <span className="text-xs font-bold text-white group-hover:text-blue-300 transition block">
                          Faculty Gradebook & Attendance
                        </span>
                        <span className="text-[10px] text-slate-400 block">
                          Instant Mark Entry & At-Risk Monitoring
                        </span>
                      </div>
                    </div>
                    <ChevronRight className="h-4 w-4 text-slate-400 group-hover:text-white transition" />
                  </Link>

                  <Link
                    to="/login"
                    className="flex items-center justify-between p-3 rounded-2xl bg-slate-950/70 border border-emerald-500/30 hover:border-emerald-500 transition group"
                  >
                    <div className="flex items-center gap-3">
                      <div className="h-8 w-8 rounded-xl bg-emerald-500/20 text-emerald-300 flex items-center justify-center font-bold text-xs">
                        <GraduationCap className="h-4 w-4" />
                      </div>
                      <div className="text-left">
                        <span className="text-xs font-bold text-white group-hover:text-emerald-300 transition block">
                          Student Marksheet & AI Insights
                        </span>
                        <span className="text-[10px] text-slate-400 block">
                          Grades, GPA, Predictions & Transcripts
                        </span>
                      </div>
                    </div>
                    <ChevronRight className="h-4 w-4 text-slate-400 group-hover:text-white transition" />
                  </Link>
                </div>

                {/* Key Verification Badges */}
                <div className="grid grid-cols-2 gap-2.5 pt-2 text-xs">
                  <div className="flex items-center gap-2 p-2.5 rounded-xl bg-slate-950/60 border border-white/10">
                    <CheckCircle2 className="h-4 w-4 text-emerald-400 shrink-0" />
                    <div>
                      <span className="text-slate-400 block text-[10px]">Database Design</span>
                      <span className="font-bold text-white text-[11px]">3NF Normalized</span>
                    </div>
                  </div>
                  <div className="flex items-center gap-2 p-2.5 rounded-xl bg-slate-950/60 border border-white/10">
                    <BrainCircuit className="h-4 w-4 text-purple-400 shrink-0" />
                    <div>
                      <span className="text-slate-400 block text-[10px]">ML Inference</span>
                      <span className="font-bold text-purple-300 text-[11px]">97.3% Accuracy</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          {/* Clean Core Academic Features Section */}
          <div className="mt-20 space-y-8">
            <div className="text-center space-y-1.5 max-w-xl mx-auto">
              <span className="text-xs font-bold uppercase tracking-widest text-yellow-400">
                Core System Modules
              </span>
              <h2 className="text-2xl sm:text-3xl font-black text-white">
                Engineered for Academic Excellence
              </h2>
            </div>

            <div className="grid md:grid-cols-3 gap-6">
              <div className="rounded-3xl border border-white/15 bg-slate-900/75 p-6 space-y-3.5 backdrop-blur-md hover:border-blue-400/50 transition">
                <div className="h-11 w-11 rounded-2xl bg-blue-500/10 border border-blue-500/30 flex items-center justify-center text-blue-400">
                  <Database className="h-5 w-5" />
                </div>
                <h3 className="text-base font-bold text-white">Relational DBMS (3NF)</h3>
                <p className="text-xs text-slate-300 leading-relaxed font-normal">
                  Eleven normalized relational tables with surrogate primary keys, cascade foreign keys, check constraints, composite B-Tree indexes, and pre-computed SQL analytical views.
                </p>
              </div>

              <div className="rounded-3xl border border-white/15 bg-slate-900/75 p-6 space-y-3.5 backdrop-blur-md hover:border-purple-400/50 transition">
                <div className="h-11 w-11 rounded-2xl bg-purple-500/10 border border-purple-500/30 flex items-center justify-center text-purple-400">
                  <BrainCircuit className="h-5 w-5" />
                </div>
                <h3 className="text-base font-bold text-white">Machine Learning Microservice</h3>
                <p className="text-xs text-slate-300 leading-relaxed font-normal">
                  Dedicated Python FastAPI service running Scikit-Learn Random Forest models. Analyzes continuous assessments and attendance to predict final marks and generate tailored remediation plans.
                </p>
              </div>

              <div className="rounded-3xl border border-white/15 bg-slate-900/75 p-6 space-y-3.5 backdrop-blur-md hover:border-emerald-400/50 transition">
                <div className="h-11 w-11 rounded-2xl bg-emerald-500/10 border border-emerald-500/30 flex items-center justify-center text-emerald-400">
                  <BarChart3 className="h-5 w-5" />
                </div>
                <h3 className="text-base font-bold text-white">Automated Grading & Transcripts</h3>
                <p className="text-xs text-slate-300 leading-relaxed font-normal">
                  Instant formula computation of semester GPA and subject marks breakdowns, complete with printable official institutional transcripts containing authentication seals.
                </p>
              </div>
            </div>
          </div>
        </main>

        {/* Clean Official VIT Chennai Footer */}
        <footer className="border-t border-white/10 bg-slate-950/80 backdrop-blur-md py-6 text-center text-xs text-slate-400 mt-auto">
          <div className="max-w-7xl mx-auto px-4 flex flex-col sm:flex-row items-center justify-between gap-4">
            <div className="flex items-center gap-3">
              <img
                src="/images/vit_crest.svg"
                alt="VIT Crest"
                className="h-8 w-8 object-contain"
              />
              <div className="text-left">
                <p className="font-semibold text-slate-200">
                  Vellore Institute of Technology, Chennai
                </p>
                <p className="text-[11px] text-slate-400">
                  Vandalur-Kelambakkam Road, Chennai, Tamil Nadu 600127 • NAAC Accredited A++
                </p>
              </div>
            </div>
            <p className="text-[11px] text-slate-500">
              Automated Student Grading System | DBMS + Machine Learning
            </p>
          </div>
        </footer>
      </div>
    </div>
  );
};

export default LandingPage;
