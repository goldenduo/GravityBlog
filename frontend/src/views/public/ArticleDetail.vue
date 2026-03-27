<template>
  <div class="py-12">
    <div v-if="loading" class="flex justify-center py-20">
      <div class="w-8 h-8 rounded-full border-4 border-slate-200 border-t-indigo-600 animate-spin"></div>
    </div>
    <div v-else-if="!article" class="text-center py-20">
      <h2 class="text-2xl font-bold text-slate-800">Article Not Found</h2>
      <p class="text-slate-500 mt-2">The article you are looking for does not exist or has been removed.</p>
      <router-link to="/" class="mt-6 inline-block text-indigo-600 hover:underline">← Back to Home</router-link>
    </div>
    <article v-else class="max-w-prose mx-auto">
      <!-- Article Header -->
      <header class="mb-10 text-center">
        <div class="text-indigo-600 font-semibold mb-3 tracking-wide uppercase text-sm">
          {{ article.category || 'Uncategorized' }}
        </div>
        <h1 class="text-4xl md:text-5xl font-black text-gray-900 leading-tight mb-6">
          {{ article.title }}
        </h1>
        <div class="text-slate-500 flex items-center justify-center gap-2">
            <time>{{ new Date(article.createdAt).toLocaleDateString('en-US', { month: 'long', day: 'numeric', year: 'numeric' }) }}</time>
        </div>
        
        <div v-if="article.coverImage" class="mt-10 rounded-2xl overflow-hidden shadow-lg aspect-video">
          <img :src="article.coverImage" :alt="article.title" class="w-full h-full object-cover" />
        </div>
      </header>

      <!-- Markdown Body using MdPreview -->
      <div class="bg-white rounded-xl shadow-sm border border-slate-100 p-6 md:p-10">
        <MdPreview :modelValue="article.content" editorId="preview-only" />
      </div>

      <!-- Footer Tags -->
      <div class="mt-10 pt-6 border-t border-slate-100 flex items-center gap-3" v-if="article.tags">
        <span class="text-sm text-slate-500">Tags:</span>
        <span v-for="tag in article.tags.split(',').map((t: string) => t.trim()).filter(Boolean)" :key="tag" 
              class="px-2.5 py-1 rounded-md bg-slate-100 text-slate-600 text-sm">
          {{ tag }}
        </span>
      </div>
    </article>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import api from '../../utils/axios';
import { MdPreview } from 'md-editor-v3';
import 'md-editor-v3/lib/preview.css';

const route = useRoute();
const article = ref<any>(null);
const loading = ref(true);

onMounted(async () => {
  const id = route.params.id;
  try {
    const { data } = await api.get(`/public/articles/${id}`);
    article.value = data;
    document.title = `${data.title} - GravityBlog`;
  } catch (error) {
    console.error('Failed to load article', error);
  } finally {
    loading.value = false;
  }
});
</script>
