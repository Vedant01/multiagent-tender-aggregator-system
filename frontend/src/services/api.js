import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Tender API
export const tenderAPI = {
  getAll: () => api.get('/tenders'),
  getById: (id) => api.get(`/tenders/${id}`),
  getByCategory: (category) => api.get(`/tenders/category/${category}`),
  create: (tender) => api.post('/tenders', tender),
  update: (id, tender) => api.put(`/tenders/${id}`, tender),
  delete: (id) => api.delete(`/tenders/${id}`),
};

// Company API
export const companyAPI = {
  getAll: () => api.get('/companies'),
  getById: (id) => api.get(`/companies/${id}`),
  getByCategory: (category) => api.get(`/companies/category/${category}`),
  create: (company) => api.post('/companies', company),
  delete: (id) => api.delete(`/companies/${id}`),
};

// Matching API
export const matchingAPI = {
  getMatchingCompaniesForTender: (tenderId) => api.get(`/matching/tender/${tenderId}`),
  getMatchingTendersForCompany: (companyId) => api.get(`/matching/company/${companyId}`),
};

export default api;
