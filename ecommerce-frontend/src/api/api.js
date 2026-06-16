import axios from "axios";

const backendBaseUrl = (import.meta.env.VITE_BACK_END_URL || "http://localhost:8080").replace(/\/$/, "");

const api = axios.create({
    baseURL: `${backendBaseUrl}/api`,
    withCredentials: true,
});

export default api;