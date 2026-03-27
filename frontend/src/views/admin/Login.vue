<template>
  <div class="min-h-screen bg-slate-50 flex items-center justify-center p-4">
    <div class="max-w-md w-full bg-white rounded-xl shadow-lg p-8">
      <div class="text-center mb-10">
        <h1 class="text-3xl font-bold text-slate-800">GravityAdmin</h1>
        <p class="text-slate-500 mt-2">Sign in to manage your blog</p>
      </div>

      <form @submit.prevent="handleLogin" class="space-y-6">
        <div>
          <label class="block text-sm font-medium text-slate-700 mb-2">Username</label>
          <input v-model="form.username" type="text" required
                 class="w-full px-4 py-3 rounded-lg border border-slate-200 focus:ring-2 focus:ring-blue-500 focus:border-transparent transition-all outline-none"
                 placeholder="admin" />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-slate-700 mb-2">Password</label>
          <input v-model="form.password" type="password" required
                 class="w-full px-4 py-3 rounded-lg border border-slate-200 focus:ring-2 focus:ring-blue-500 focus:border-transparent transition-all outline-none"
                 placeholder="••••••••" />
        </div>

        <div v-if="errorMsg" class="text-red-500 text-sm py-2 px-3 bg-red-50 rounded">
          {{ errorMsg }}
        </div>

        <button type="submit" :disabled="loading"
                class="w-full bg-blue-600 hover:bg-blue-700 text-white font-medium py-3 rounded-lg shadow-sm transition-colors flex justify-center items-center">
          <span v-if="!loading">Sign In</span>
          <svg v-else class="animate-spin h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
            <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
            <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
          </svg>
        </button>
      </form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import api from '../../utils/axios';
import { useAuthStore } from '../../store/auth';

const form = ref({ username: '', password: '' });
const loading = ref(false);
const errorMsg = ref('');
const router = useRouter();
const authStore = useAuthStore();

const handleLogin = async () => {
    loading.value = true;
    errorMsg.value = '';
    try {
        const { data } = await api.post('/auth/login', form.value);
        authStore.setAuth(data.token, data.username);
        router.push('/admin');
    } catch (error: any) {
        errorMsg.value = error.response?.data?.error || 'Login failed';
    } finally {
        loading.value = false;
    }
};
</script>
