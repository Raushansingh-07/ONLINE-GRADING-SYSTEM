import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import { useAuth } from './context/AuthContext';

// Components
import Navbar from './components/Navbar';
import Sidebar from './components/Sidebar';

// Pages
import LandingPage from './pages/LandingPage';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';

// Admin Pages
import AdminDashboard from './pages/admin/AdminDashboard';
import ManageStudents from './pages/admin/ManageStudents';
import ManageTeachers from './pages/admin/ManageTeachers';
import ManageSubjects from './pages/admin/ManageSubjects';
import BatchPredictions from './pages/admin/BatchPredictions';

// Teacher Pages
import TeacherDashboard from './pages/teacher/TeacherDashboard';
import MarksGradebook from './pages/teacher/MarksGradebook';
import AttendanceRegister from './pages/teacher/AttendanceRegister';
import WeakStudentMonitor from './pages/teacher/WeakStudentMonitor';

// Student Pages
import StudentDashboard from './pages/student/StudentDashboard';
import StudentMarksheet from './pages/student/StudentMarksheet';
import StudentAttendance from './pages/student/StudentAttendance';
import AIPredictionView from './pages/student/AIPredictionView';
import AcademicTranscript from './pages/student/AcademicTranscript';

// Protected Route Wrapper
const ProtectedRoute = ({ children, allowedRoles }) => {
  const { user, isAuthenticated } = useAuth();

  if (!isAuthenticated) {
    return <Navigate to="/login" replace />;
  }

  if (allowedRoles && !allowedRoles.includes(user?.role)) {
    if (user?.role === 'ADMIN') return <Navigate to="/admin/dashboard" replace />;
    if (user?.role === 'TEACHER') return <Navigate to="/teacher/dashboard" replace />;
    if (user?.role === 'STUDENT') return <Navigate to="/student/dashboard" replace />;
    return <Navigate to="/login" replace />;
  }

  return children;
};

// Layout Wrapper for App Dashboard Pages
const DashboardLayout = ({ children }) => {
  return (
    <div className="min-h-screen bg-slate-50 text-slate-900 flex flex-col selection:bg-indigo-500 selection:text-slate-900">
      <Navbar />
      <div className="flex flex-1">
        <Sidebar />
        <main className="flex-1 p-6 sm:p-8 max-w-7xl mx-auto w-full overflow-y-auto">
          {children}
        </main>
      </div>
    </div>
  );
};

function App() {
  return (
    <Routes>
      {/* Public Pages */}
      <Route path="/" element={<LandingPage />} />
      <Route path="/login" element={<LoginPage />} />
      <Route path="/register" element={<RegisterPage />} />

      {/* Admin Protected Routes */}
      <Route
        path="/admin/dashboard"
        element={
          <ProtectedRoute allowedRoles={['ADMIN']}>
            <DashboardLayout>
              <AdminDashboard />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/admin/students"
        element={
          <ProtectedRoute allowedRoles={['ADMIN']}>
            <DashboardLayout>
              <ManageStudents />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/admin/teachers"
        element={
          <ProtectedRoute allowedRoles={['ADMIN']}>
            <DashboardLayout>
              <ManageTeachers />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/admin/subjects"
        element={
          <ProtectedRoute allowedRoles={['ADMIN']}>
            <DashboardLayout>
              <ManageSubjects />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/admin/predictions"
        element={
          <ProtectedRoute allowedRoles={['ADMIN']}>
            <DashboardLayout>
              <BatchPredictions />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />

      {/* Teacher Protected Routes */}
      <Route
        path="/teacher/dashboard"
        element={
          <ProtectedRoute allowedRoles={['TEACHER']}>
            <DashboardLayout>
              <TeacherDashboard />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/teacher/marks"
        element={
          <ProtectedRoute allowedRoles={['TEACHER', 'ADMIN']}>
            <DashboardLayout>
              <MarksGradebook />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/teacher/attendance"
        element={
          <ProtectedRoute allowedRoles={['TEACHER', 'ADMIN']}>
            <DashboardLayout>
              <AttendanceRegister />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/teacher/weak-students"
        element={
          <ProtectedRoute allowedRoles={['TEACHER', 'ADMIN']}>
            <DashboardLayout>
              <WeakStudentMonitor />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />

      {/* Student Protected Routes */}
      <Route
        path="/student/dashboard"
        element={
          <ProtectedRoute allowedRoles={['STUDENT']}>
            <DashboardLayout>
              <StudentDashboard />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/student/marks"
        element={
          <ProtectedRoute allowedRoles={['STUDENT']}>
            <DashboardLayout>
              <StudentMarksheet />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/student/attendance"
        element={
          <ProtectedRoute allowedRoles={['STUDENT']}>
            <DashboardLayout>
              <StudentAttendance />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/student/ai-prediction"
        element={
          <ProtectedRoute allowedRoles={['STUDENT', 'ADMIN', 'TEACHER']}>
            <DashboardLayout>
              <AIPredictionView />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/student/transcript"
        element={
          <ProtectedRoute allowedRoles={['STUDENT', 'ADMIN', 'TEACHER']}>
            <DashboardLayout>
              <AcademicTranscript />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />

      {/* Catch-all redirect */}
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}

export default App;
