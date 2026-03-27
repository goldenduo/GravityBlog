import { createRouter, createWebHistory } from 'vue-router';
import { useAuthStore } from '../store/auth';

const routes = [
  // Public Routes
  {
    path: '/',
    component: () => import('../views/public/PublicLayout.vue'),
    children: [
      { path: '', name: 'Home', component: () => import('../views/public/Home.vue') },
      { path: 'article/:id', name: 'ArticleDetail', component: () => import('../views/public/ArticleDetail.vue') }
    ]
  },
  // Admin Routes
  {
    path: '/admin/login',
    name: 'Login',
    component: () => import('../views/admin/Login.vue')
  },
  {
    path: '/admin',
    component: () => import('../views/admin/AdminLayout.vue'),
    meta: { requiresAuth: true },
    children: [
      { path: '', name: 'Dashboard', component: () => import('../views/admin/Dashboard.vue') },
      { path: 'edit/:id?', name: 'ArticleEdit', component: () => import('../views/admin/ArticleEdit.vue') }
    ]
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

router.beforeEach((to, _from, next) => {
  const authStore = useAuthStore();
  if (to.meta.requiresAuth && !authStore.isLoggedIn()) {
    next({ name: 'Login' });
  } else if (to.name === 'Login' && authStore.isLoggedIn()) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
