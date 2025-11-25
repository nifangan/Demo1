import axios from "axios";
import router from "@/router";

const instance = axios.create({
    baseURL: 'http://localhost:9090/',
    timeout: 5000
});

// 请求拦截器：添加token
instance.interceptors.request.use(config => {
    const token = localStorage.getItem('token');
    if (token) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
});

// 响应拦截器：处理错误
instance.interceptors.response.use(
    response => response,
    error => {
        if (error.response?.status === 401) {
            // 未授权，跳转登录页
            localStorage.removeItem('token');
            router.push('/login');
            error.message = '登录状态已过期，请重新登录';
        }
        return Promise.reject(error);
    }
);

export default instance