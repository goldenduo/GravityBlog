<template>
  <div class="space-y-12">
    <!-- Hero Section -->
    <div class="text-center py-16 md:py-24 border-b border-gray-100">
      <h1 class="text-5xl md:text-6xl font-black text-gray-900 tracking-tight mb-6">
        Thoughts & Musings
      </h1>
      <p class="text-lg md:text-xl text-gray-500 max-w-2xl mx-auto leading-relaxed">
        A personal tech blog documenting my journey, experiments and open source explorations.
      </p>
    </div>

    <!-- Article List -->
    <div class="space-y-10">
      <div v-if="loading" class="flex justify-center py-20">
        <div class="w-8 h-8 rounded-full border-4 border-slate-200 border-t-indigo-600 animate-spin"></div>
      </div>
      <div v-else-if="articles.length === 0" class="text-center py-20 text-slate-500 text-lg">
        No articles published yet. Check back soon!
      </div>
      
      <!-- Article Card -->
      <article v-for="article in articles" :key="article.id" class="group relative rounded-2xl bg-white p-6 shadow-sm border border-slate-100 hover:shadow-md transition-all duration-300">
        <div class="flex flex-col md:flex-row gap-6 md:gap-8">
          <!-- Optional Cover Image Thumbnail -->
          <div v-if="article.coverImage" class="md:w-1/3 aspect-video md:aspect-auto rounded-xl overflow-hidden bg-slate-100 flex-shrink-0">
            <img :src="article.coverImage" :alt="article.title" class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500" />
          </div>
          
          <div class="flex-1 flex flex-col justify-center">
            <div class="flex items-center gap-3 text-sm text-slate-500 mb-3">
              <span class="text-indigo-600 font-semibold">{{ article.category || 'Uncategorized' }}</span>
              <span class="w-1 h-1 rounded-full bg-slate-300"></span>
              <time>{{ new Date(article.createdAt).toLocaleDateString('en-US', { month: 'long', day: 'numeric', year: 'numeric' }) }}</time>
            </div>
            
            <h2 class="text-2xl font-bold text-gray-900 mb-3 group-hover:text-indigo-600 transition-colors">
              <router-link :to="'/article/' + article.id" class="focus:outline-none">
                <span class="absolute inset-0" aria-hidden="true"></span>
                {{ article.title }}
              </router-link>
            </h2>
            
            <p class="text-gray-600 leading-relaxed max-w-2xl mb-4 line-clamp-3">
              {{ article.summary || article.content.substring(0, 150) + '...' }}
            </p>
            
            <div class="flex items-center gap-2 mt-auto" v-if="article.tags">
              <span v-for="tag in article.tags.split(',').map((t: string) => t.trim()).filter(Boolean)" :key="tag" 
                    class="px-2.5 py-1 rounded-md bg-indigo-50 text-indigo-600 text-xs font-medium">
                {{ tag }}
              </span>
            </div>
          </div>
        </div>
      </article>

      <!-- Pagination Support (MVP approach) -->
      <div v-if="totalPages > 1" class="flex justify-center space-x-2 pt-8">
        <button @click="fetchArticles(page - 1)" :disabled="page === 0" class="px-4 py-2 bg-white border border-slate-200 rounded-lg shadow-sm hover:bg-slate-50 disabled:opacity-50 transition">Prev</button>
        <button @click="fetchArticles(page + 1)" :disabled="page >= totalPages - 1" class="px-4 py-2 bg-white border border-slate-200 rounded-lg shadow-sm hover:bg-slate-50 disabled:opacity-50 transition">Next</button>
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
    const { data } = await api.get(`/public/articles?page=${targetPage}&size=10`);
    articles.value = data.content;
    page.value = data.number;
    totalPages.value = data.totalPages;
  } catch (error) {
    console.error('Failed to load articles', error);
  } finally {
    loading.value = false;
  }
};

onMounted(() => {
  fetchArticles();
});
</script>
