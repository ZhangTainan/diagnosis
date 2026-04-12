import { createApp } from "vue";
import ElementPlus from "element-plus";
import "element-plus/dist/index.css";
import zhCn from 'element-plus/dist/locale/zh-cn.mjs' // 中文语言包
import "normalize.css";
import App from "./App.vue";
import router from "./router";
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'
const pinia = createPinia()
pinia.use(piniaPluginPersistedstate) // 使用持久化插件
const app = createApp(App);
app.use(pinia)
app.use(ElementPlus, {
    locale: zhCn, // 设置中文语言包
});
app.use(router);
app.mount("#app");
