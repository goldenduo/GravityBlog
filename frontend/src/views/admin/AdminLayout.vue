<template>
  <div class="min-h-screen bg-gray-100 flex flex-col md:flex-row">
    <!-- Sidebar / Topbar Admin Nav -->
    <aside class="w-full md:w-64 bg-slate-800 text-white flex flex-col">
      <div class="px-6 py-4 text-2xl font-bold flex items-center justify-between">
        GravityAdmin
        <button class="md:hidden text-gray-300 hover:text-white" @click="mobileMenuOpen = !mobileMenuOpen">
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16"></path></svg>
        </button>
      </div>
      <nav :class="{'hidden': !mobileMenuOpen, 'block': mobileMenuOpen}" class="md:block flex-1 px-4 py-4 space-y-2">
        <router-link to="/admin" class="block px-4 py-2 rounded transition-colors" :class="route.name === 'Dashboard' ? 'bg-slate-700 shadow-sm font-medium' : 'hover:bg-slate-700'">Dashboard</router-link>
        <router-link to="/admin/edit" class="block px-4 py-2 rounded transition-colors" :class="route.name === 'ArticleEdit' ? 'bg-slate-700 shadow-sm font-medium' : 'hover:bg-slate-700'">Write Article</router-link>
        <a href="/" target="_blank" class="block px-4 py-2 rounded transition-colors hover:bg-slate-700">View Public Site</a>
      </nav>
      <div :class="{'hidden': !mobileMenuOpen, 'block': mobileMenuOpen}" class="md:block p-4 mt-auto border-t border-slate-700">
        <div class="mb-2 text-sm text-slate-400">Logged in as {{ authStore.username }}</div>
        <button @click="logout" class="w-full px-4 py-2 bg-red-600 hover:bg-red-700 text-white rounded transition">Logout</button>
      </div>
    </aside>

    <!-- Main Content Area -->
    <main class="flex-1 p-4 md:p-8 overflow-y-auto">
      <router-view></router-view>
    </main>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { useAuthStore } from '../../store/auth';

const router = useRouter();
const route = useRoute();
const authStore = useAuthStore();
const mobileMenuOpen = ref(false);

const logout = () => {
  authStore.logout();
  router.push('/admin/login');
};
</script>


