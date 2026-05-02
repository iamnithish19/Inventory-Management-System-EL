// =============================================
// api.js - Shared API utility for all pages
// =============================================

const API_BASE = 'http://localhost:8080/api';

function getToken() {
    return localStorage.getItem('token');
}

function getUser() {
    const u = localStorage.getItem('user');
    return u ? JSON.parse(u) : null;
}

function setSession(data) {
    localStorage.setItem('token', data.token);
    localStorage.setItem('user', JSON.stringify({
        username: data.username,
        email:    data.email,
        role:     data.role,
        userId:   data.userId
    }));
}

function clearSession() {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
}

function isLoggedIn() {
    return !!getToken();
}

function requireAuth(allowedRoles = []) {
    if (!isLoggedIn()) {
        // Navigate to index.html regardless of current depth
        const isRoot = !window.location.pathname.includes('/pages/');
        window.location.href = isRoot ? 'index.html' : '../index.html';
        return false;
    }
    if (allowedRoles.length > 0) {
        const user = getUser();
        if (!allowedRoles.includes(user?.role)) {
            const isRoot = !window.location.pathname.includes('/pages/');
            window.location.href = isRoot ? 'pages/dashboard.html' : 'dashboard.html';
            return false;
        }
    }
    return true;
}

async function apiRequest(endpoint, method = 'GET', body = null) {
    const headers = { 'Content-Type': 'application/json' };
    const token = getToken();
    if (token) headers['Authorization'] = `Bearer ${token}`;

    const options = { method, headers };
    if (body) options.body = JSON.stringify(body);

    let response;
    try {
        response = await fetch(`${API_BASE}${endpoint}`, options);
    } catch (networkErr) {
        throw new Error('Cannot reach the server. Please make sure the backend is running on port 8080.');
    }

    // Handle 401 — token expired or invalid
    if (response.status === 401) {
        clearSession();
        const isRoot = !window.location.pathname.includes('/pages/');
        window.location.href = isRoot ? 'index.html' : '../index.html';
        throw new Error('Session expired. Please log in again.');
    }

    let data;
    try {
        data = await response.json();
    } catch {
        throw new Error(`Server returned an unexpected response (HTTP ${response.status})`);
    }

    if (!response.ok) {
        throw new Error(data.error || data.message || `Request failed (${response.status})`);
    }
    return data;
}

function showToast(message, type = 'success') {
    const existing = document.querySelector('.toast');
    if (existing) existing.remove();

    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.innerHTML = `
        <span class="toast-icon">${type === 'success' ? '✓' : type === 'error' ? '✕' : 'ℹ'}</span>
        <span>${message}</span>
    `;
    document.body.appendChild(toast);

    requestAnimationFrame(() => toast.classList.add('show'));
    setTimeout(() => {
        toast.classList.remove('show');
        setTimeout(() => toast.remove(), 300);
    }, 3500);
}

function formatCurrency(amount) {
    return new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR' }).format(amount);
}

function formatDate(dateStr) {
    if (!dateStr) return '—';
    return new Date(dateStr.replace(' ', 'T')).toLocaleString('en-IN');
}

function roleColor(role) {
    const map = { OWNER: '#f59e0b', ADMIN: '#6366f1', SHOPKEEPER: '#10b981', CUSTOMER: '#3b82f6' };
    return map[role] || '#94a3b8';
}
