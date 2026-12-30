import axios from 'axios';
import { recuperarToken } from './token';

const URL_API = 'http://localhost:8080/api/v1';

const api = axios.create({
    baseURL: URL_API,
    headers: {
        'Content-Type': 'application/json',
    },
});

// Interceptor de peticiones
api.interceptors.request.use(
    (config) => {
        const token = recuperarToken();

        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }

        return config;
    },
    (error) => Promise.reject(error)
);

export default api;
