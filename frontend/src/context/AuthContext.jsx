import React, { createContext, useContext, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import axiosClient from '../api/axiosClient';

const AuthContext = createContext(null);

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(() => {
    const saved = localStorage.getItem('user_profile');
    return saved ? JSON.parse(saved) : null;
  });
  const [token, setToken] = useState(() => localStorage.getItem('jwt_token') || null);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const login = async (username, password) => {
    setLoading(true);
    try {
      const res = await axiosClient.post('/auth/login', { username, password });
      const authData = res.data;
      
      localStorage.setItem('jwt_token', authData.token);
      localStorage.setItem('user_profile', JSON.stringify(authData));
      
      setToken(authData.token);
      setUser(authData);

      // Route by role
      if (authData.role === 'ADMIN') {
        navigate('/admin/dashboard');
      } else if (authData.role === 'TEACHER') {
        navigate('/teacher/dashboard');
      } else if (authData.role === 'STUDENT') {
        navigate('/student/dashboard');
      }
      return { success: true };
    } catch (err) {
      return { success: false, error: err.message || 'Login failed' };
    } finally {
      setLoading(false);
    }
  };

  const register = async (registerData) => {
    setLoading(true);
    try {
      const res = await axiosClient.post('/auth/register', registerData);
      const authData = res.data;
      
      localStorage.setItem('jwt_token', authData.token);
      localStorage.setItem('user_profile', JSON.stringify(authData));
      
      setToken(authData.token);
      setUser(authData);

      // Route by role
      if (authData.role === 'ADMIN') {
        navigate('/admin/dashboard');
      } else if (authData.role === 'TEACHER') {
        navigate('/teacher/dashboard');
      } else if (authData.role === 'STUDENT') {
        navigate('/student/dashboard');
      }
      return { success: true };
    } catch (err) {
      return { success: false, error: err.message || 'Registration failed' };
    } finally {
      setLoading(false);
    }
  };

  const logout = () => {
    localStorage.removeItem('jwt_token');
    localStorage.removeItem('user_profile');
    setUser(null);
    setToken(null);
    navigate('/login');
  };

  const value = {
    user,
    token,
    loading,
    login,
    register,
    logout,
    isAuthenticated: !!token && !!user,
    isAdmin: user?.role === 'ADMIN',
    isTeacher: user?.role === 'TEACHER',
    isStudent: user?.role === 'STUDENT',
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

export const useAuth = () => useContext(AuthContext);
