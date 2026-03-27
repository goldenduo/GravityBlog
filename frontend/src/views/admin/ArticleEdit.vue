<template>
  <div class="h-[calc(100vh-8rem)] flex flex-col space-y-4">
    <div class="flex flex-col md:flex-row items-center justify-between bg-white p-4 rounded-xl shadow-sm border border-slate-200 gap-4">
      <div class="w-full md:flex-1">
        <input v-model="form.title" type="text" placeholder="Article Title..." class="w-full text-2xl font-bold border-none outline-none bg-transparent placeholder-slate-400" />
      </div>
      <div class="flex items-center space-x-3 w-full md:w-auto">
        <select v-model="form.status" class="px-3 py-2 bg-slate-50 border border-slate-200 rounded-lg text-sm font-medium outline-none">
          <option value="DRAFT">Draft</option>
          <option value="PUBLISHED">Published</option>
        </select>
        <button @click="saveArticle" class="bg-blue-600 hover:bg-blue-700 text-white px-5 py-2 rounded-lg font-medium shadow-sm transition whitespace-nowrap">
          Save Article
        </button>
      </div>
    </div>

    <!-- Metadata Panel -->
    <div class="bg-white p-4 rounded-xl shadow-sm border border-slate-200 flex gap-4 overflow-x-auto">
      <div class="min-w-[150px]">
        <label class="block text-xs font-semibold text-slate-500 uppercase tracking-wider mb-1">Category</label>
        <input v-model="form.category" type="text" placeholder="e.g. Technology" class="w-full px-3 py-2 border border-slate-200 rounded text-sm outline-none focus:border-blue-500" />
      </div>
      <div class="min-w-[200px]">
        <label class="block text-xs font-semibold text-slate-500 uppercase tracking-wider mb-1">Tags (csv)</label>
        <input v-model="form.tags" type="text" placeholder="vue, spring" class="w-full px-3 py-2 border border-slate-200 rounded text-sm outline-none focus:border-blue-500" />
      </div>
      <div class="min-w-[200px] flex-1">
        <label class="block text-xs font-semibold text-slate-500 uppercase tracking-wider mb-1">Summary</label>
        <input v-model="form.summary" type="text" placeholder="A brief summary..." class="w-full px-3 py-2 border border-slate-200 rounded text-sm outline-none focus:border-blue-500" />
      </div>
      <div class="min-w-[150px]">
        <label class="block text-xs font-semibold text-slate-500 uppercase tracking-wider mb-1">Cover URL</label>
        <input v-model="form.coverImage" type="text" placeholder="/uploads/..." class="w-full px-3 py-2 border border-slate-200 rounded text-sm outline-none focus:border-blue-500" />
      </div>
    </div>

    <!-- Editor -->
    <div class="flex-1 bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden relative">
      <MdEditor v-model="form.content" @onUploadImg="onUploadImg" class="!h-full" :showCodeRowNumber="true" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import api from '../../utils/axios';
import { MdEditor } from 'md-editor-v3';

const route = useRoute();
const router = useRouter();

const form = ref({
  title: '',
  content: '',
  summary: '',
  category: '',
  coverImage: '',
  tags: '',
  status: 'DRAFT'
});

const isEdit = ref(false);

onMounted(async () => {
  const id = route.params.id;
  if (id) {
    isEdit.value = true;
    try {
      const { data } = await api.get(`/admin/articles/${id}`);
      form.value = { ...data };
    } catch (error) {
      alert('Failed to load article');
      router.push('/admin');
    }
  }
});

const saveArticle = async () => {
  if (!form.value.title || !form.value.content) {
    alert('Title and content are required');
    return;
  }
  
  try {
    if (isEdit.value) {
      await api.put(`/admin/articles/${route.params.id}`, form.value);
    } else {
      await api.post('/admin/articles', form.value);
    }
    router.push('/admin');
  } catch (error) {
    alert('Failed to save article');
  }
};

const onUploadImg = async (files: File[], callback: (urls: string[]) => void) => {
  try {
      const res = await Promise.all(
        files.map((file) => {
          return new Promise<string>((resolve, reject) => {
            const formData = new FormData();
            formData.append('file', file);
            api.post('/admin/upload', formData, {
              headers: { 'Content-Type': 'multipart/form-data' }
            }).then(({ data }) => resolve(data.url)).catch(reject);
          });
        })
      );
      callback(res);
  } catch (e) {
      console.error(e);
      alert('Upload failed');
  }
};
</script>

<style scoped>
/* Ensure the editor container takes full height */
:deep(.md-editor) {
    height: 100% !important;
}
</style>
