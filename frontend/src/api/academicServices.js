import axiosClient from './axiosClient';

export const markApi = {
  save: (data) => axiosClient.post('/marks', data),
  saveBatch: (data) => axiosClient.post('/marks/batch', data),
  getByStudent: (studentId) => axiosClient.get(`/marks/student/${studentId}`),
  getBySubject: (subjectId) => axiosClient.get(`/marks/subject/${subjectId}`),
  delete: (id) => axiosClient.delete(`/marks/${id}`),
};

export const attendanceApi = {
  record: (data) => axiosClient.post('/attendance', data),
  getByStudent: (studentId) => axiosClient.get(`/attendance/student/${studentId}`),
  getBySubject: (subjectId) => axiosClient.get(`/attendance/subject/${subjectId}`),
};

export const gradeApi = {
  getScale: () => axiosClient.get('/grades/scale'),
  calculatePreview: (params) => axiosClient.get('/grades/calculate-preview', { params }),
};

export const performanceApi = {
  getByStudent: (studentId, semester) => axiosClient.get(`/performance/student/${studentId}`, { params: { semester } }),
  getHistory: (studentId) => axiosClient.get(`/performance/student/${studentId}/history`),
  getLeaderboard: (semester) => axiosClient.get('/performance/leaderboard', { params: { semester } }),
};

export const mlApi = {
  predictStudent: (studentId) => axiosClient.post(`/ml/predict/student/${studentId}`),
  batchPredict: () => axiosClient.post('/ml/predict/batch'),
  getLatestPrediction: (studentId) => axiosClient.get(`/ml/prediction/student/${studentId}`),
};

export const recommendationApi = {
  getByStudent: (studentId) => axiosClient.get(`/recommendations/student/${studentId}`),
  markAsRead: (id) => axiosClient.patch(`/recommendations/${id}/read`),
};

export const reportApi = {
  getTranscript: (studentId, semester) => axiosClient.get(`/reports/transcript/student/${studentId}`, { params: { semester } }),
};

export const analyticsApi = {
  getSummary: () => axiosClient.get('/analytics/summary'),
  getPublicSummary: () => axiosClient.get('/analytics/public-summary'),
};
