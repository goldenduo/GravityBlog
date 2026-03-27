<template>
  <div class="space-y-6">
    <div class="flex items-center justify-between">
      <h1 class="text-3xl font-bold text-slate-800">Articles Dashboard</h1>
      <router-link to="/admin/edit" class="bg-blue-600 hover:bg-blue-700 text-white px-5 py-2.5 rounded-lg shadow font-medium transition-colors">
        + New Article
      </router-link>
    </div>

    <div class="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
      <table class="w-full text-left border-collapse">
        <thead>
          <tr class="bg-slate-50 border-b border-slate-200 text-slate-600 text-sm uppercase tracking-wider">
            <th class="p-4 font-semibold">Title</th>
            <th class="p-4 font-semibold">Status</th>
            <th class="p-4 font-semibold">Category</th>
            <th class="p-4 font-semibold">Date</th>
            <th class="p-4 font-semibold text-right">Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading"><td colspan="5" class="p-8 text-center text-slate-500">Loading articles...</td></tr>
          <tr v-else-if="articles.length === 0"><td colspan="5" class="p-8 text-center text-slate-500">No articles found. Create one!</td></tr>
          <tr v-for="article in articles" :key="article.id" class="border-b border-slate-100 hover:bg-slate-50 transition-colors">
            <td class="p-4">
              <div class="font-medium text-slate-800">{{ article.title }}</div>
              <div class="text-sm text-slate-500 truncate max-w-xs">{{ article.summary || 'No summary' }}</div>
            </td>
            <td class="p-4">
              <span class="px-2.5 py-1 text-xs rounded-full font-medium"
                    :class="article.status === 'PUBLISHED' ? 'bg-green-100 text-green-700' : 'bg-yellow-100 text-yellow-700'">
                {{ article.status }}
              </span>
            </td>
            <td class="p-4 text-slate-600">{{ article.category || '-' }}</td>
            <td class="p-4 text-slate-600 text-sm">{{ new Date(article.createdAt).toLocaleDateString() }}</td>
            <td class="p-4 text-right space-x-3">
              <router-link :to="'/admin/edit/' + article.id" class="text-blue-600 hover:text-blue-800 font-medium text-sm">Edit</router-link>
              <button @click="deleteArticle(article.id)" class="text-red-600 hover:text-red-800 font-medium text-sm">Delete</button>
            </td>
          </tr>
        </tbody>
      </table>
      
      <!-- Pagination Controls (MVP) -->
      <div v-if="totalPages > 1" class="p-4 border-t border-slate-200 flex justify-between items-center text-sm text-slate-600">
        <button @click="fetchArticles(page - 1)" :disabled="page === 0" class="px-3 py-1 bg-slate-100 rounded hover:bg-slate-200 disabled:opacity-50">Previous</button>
        <span>Page {{ page + 1 }} of {{ totalPages }}</span>
        <button @click="fetchArticles(page + 1)" :disabled="page >= totalPages - 1" class="px-3 py-1 bg-slate-100 rounded hover:bg-slate-200 disabled:opacity-50">Next</button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import api from '../../utils/axios';

const articles = ref<any[]>([]);
const loading = ref(true);
const page = ref(0);
const totalPages = ref(1);

const fetchArticles = async (targetPage: number = 0) => {
  loading.value = true;
  try {
    const { data } = await api.get(`/admin/articles?page=${targetPage}&size=10`);
    articles.value = data.content;
    page.value = data.number;
    totalPages.value = data.totalPages;
  } catch (error) {
    console.error('Failed to fetch articles', error);
  } finally {
    loading.value = false;
  }
};

const deleteArticle = async (id: number) => {
  if (confirm('Are you sure you want to delete this article?')) {
    try {
      await api.delete(`/admin/articles/${id}`);
      fetchArticles(page.value);
    } catch (error) {
      alert('Delete failed');
    }
  }
};

onMounted(() => {
  fetchArticles();
});
</script>
