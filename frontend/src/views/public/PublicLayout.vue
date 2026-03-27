<template>
  <div class="min-h-screen flex flex-col bg-white">
    <!-- Readonly Public Navbar -->
    <header class="bg-white/80 backdrop-blur-md sticky top-0 z-50 border-b border-gray-100 shadow-sm">
      <div class="max-w-5xl mx-auto px-4 sm:px-6 lg:px-8 h-16 flex items-center justify-between">
        <router-link to="/" class="text-2xl font-black tracking-tight text-gray-900 drop-shadow-sm flex items-center gap-2">
            <span class="bg-clip-text text-transparent bg-gradient-to-r from-blue-600 to-indigo-600">GravityBlog</span>
        </router-link>

        <nav class="hidden md:flex space-x-8">
          <router-link to="/" class="text-sm font-medium text-gray-700 hover:text-indigo-600 transition-colors">Home</router-link>
          <a href="#" class="text-sm font-medium text-gray-700 hover:text-indigo-600 transition-colors">About</a>
        </nav>
      </div>
    </header>

    <!-- Main Content -->
    <main class="flex-grow flex-1 px-4 sm:px-6 mt-10 mb-20">
      <div class="max-w-3xl mx-auto w-full">
        <router-view></router-view>
      </div>
    </main>

    <footer class="bg-slate-50 border-t border-slate-100 py-8 text-center text-slate-500 text-sm">
        &copy; {{ new Date().getFullYear() }} GravityBlog. Powered by Antigravity.
    </footer>
  </div>
</template>

<script setup lang="ts">
// Public Layout
</script>
