import axiosClient from './axiosClient';

export const studentApi = {
  getAll: (params) => axiosClient.get('/students', { params }),
  getById: (id) => axiosClient.get(`/students/${id}`),
  getMyProfile: () => axiosClient.get('/students/me'),
  create: (data) => axiosClient.post('/students', data),
  update: (id, data) => axiosClient.put(`/students/${id}`, data),
  delete: (id) => axiosClient.delete(`/students/${id}`),
};

export const teacherApi = {
  getAll: () => axiosClient.get('/teachers'),
  getById: (id) => axiosClient.get(`/teachers/${id}`),
  getMyProfile: () => axiosClient.get('/teachers/me'),
  create: (data) => axiosClient.post('/teachers', data),
  update: (id, data) => axiosClient.put(`/teachers/${id}`, data),
  delete: (id) => axiosClient.delete(`/teachers/${id}`),
};

export const subjectApi = {
  getAll: (params) => axiosClient.get('/subjects', { params }),
  getById: (id) => axiosClient.get(`/subjects/${id}`),
  create: (data) => axiosClient.post('/subjects', data),
  update: (id, data) => axiosClient.put(`/subjects/${id}`, data),
  delete: (id) => axiosClient.delete(`/subjects/${id}`),
};
