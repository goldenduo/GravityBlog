import { createApp } from 'vue'
import { createPinia } from 'pinia'
import './style.css'
import 'md-editor-v3/lib/style.css' // Import markdown editor styles globally
import App from './App.vue'
import router from './router'

const app = createApp(App)
const pinia = createPinia()

app.use(pinia)
app.use(router)
app.mount('#app')
