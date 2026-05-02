// sidebar.js — builds and injects the sidebar based on user role
function buildSidebar(activePage) {
    const user = getUser();
    if (!user) return;

    const role = user.role;

    // Detect if we are at root level (index.html) or inside pages/
    const isRoot = !window.location.pathname.includes('/pages/');
    const prefix = isRoot ? 'pages/' : '';
    const rootPrefix = isRoot ? '' : '../';

    const allLinks = [
        { page: 'dashboard',        icon: '⊞', label: 'Dashboard',     href: prefix + 'dashboard.html',        roles: ['OWNER','ADMIN','SHOPKEEPER','CUSTOMER'] },
        { page: 'products',         icon: '📦', label: 'Products',      href: prefix + 'products.html',         roles: ['OWNER','ADMIN','SHOPKEEPER','CUSTOMER'] },
        { page: 'add-product',      icon: '＋', label: 'Add Product',   href: prefix + 'add-product.html',      roles: ['OWNER','ADMIN'] },
        { page: 'update-stock',     icon: '↕',  label: 'Update Stock',  href: prefix + 'update-stock.html',     roles: ['OWNER','ADMIN','SHOPKEEPER'] },
        { page: 'purchase',         icon: '🛒', label: 'Buy Product',   href: prefix + 'purchase.html',         roles: ['CUSTOMER'] },
        { page: 'purchase-history', icon: '📋', label: 'My Purchases',  href: prefix + 'purchase-history.html', roles: ['CUSTOMER'] },
        { page: 'all-purchases',    icon: '📊', label: 'All Purchases', href: prefix + 'all-purchases.html',    roles: ['OWNER','ADMIN'] },
    ];

    const visibleLinks = allLinks.filter(l => l.roles.includes(role));

    const avatarColor = { OWNER: '#f59e0b', ADMIN: '#818cf8', SHOPKEEPER: '#10b981', CUSTOMER: '#60a5fa' }[role] || '#94a3b8';
    const initial = user.username[0].toUpperCase();

    const sidebar = document.createElement('aside');
    sidebar.className = 'sidebar';
    sidebar.id = 'sidebar';
    sidebar.innerHTML = `
        <a href="${prefix}dashboard.html" class="sidebar-logo">
            <div class="sidebar-logo-icon">S</div>
            <div>
                <div class="sidebar-logo-text">StockWise IMS</div>
                <div class="sidebar-logo-sub">Inventory System</div>
            </div>
        </a>
        <nav class="sidebar-nav">
            <div class="nav-section-label">Navigation</div>
            ${visibleLinks.map(l => `
                <a href="${l.href}" class="nav-item ${activePage === l.page ? 'active' : ''}">
                    <span class="icon">${l.icon}</span>
                    ${l.label}
                </a>
            `).join('')}
        </nav>
        <div class="sidebar-footer">
            <div class="user-info">
                <div class="avatar" style="background:${avatarColor}">${initial}</div>
                <div>
                    <div class="user-name">${user.username}</div>
                    <div class="user-role">${role}</div>
                </div>
            </div>
            <button class="btn btn-secondary btn-full btn-sm" onclick="logout()">Sign Out</button>
        </div>
    `;

    document.body.insertBefore(sidebar, document.body.firstChild);

    // mobile toggle
    const toggle = document.getElementById('menuToggle');
    if (toggle) {
        toggle.addEventListener('click', () => sidebar.classList.toggle('open'));
    }
}

function logout() {
    clearSession();
    // Navigate to index.html at root, regardless of current depth
    const isRoot = !window.location.pathname.includes('/pages/');
    window.location.href = isRoot ? 'index.html' : '../index.html';
}
