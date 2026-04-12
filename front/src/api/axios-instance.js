import axios from "axios";
import { ElMessage } from "element-plus";
const instance = axios.create({
  baseURL: import.meta.env.VITE_API_BASE,
  timeout: 3000,
});

instance.interceptors.response.use(
  (response) => {
    if (response.data.code === 500) {
      ElMessage({
        message: response.data.message,
        type: "error",
      });
    }
    return response;
  },
  (error) => {
    // 如果返回的响应数据中包含 code 为 401，表示登录信息已过期
    if (error.response.status === 401) {
      ElMessage({
        message: "登录信息已失效,请重新登录！",
        type: "warning",
      });
      // 清除本地存储中的登录信息
      removeAccess();
      // 返回一个 rejected Promise，以便外部调用方能够捕获错误
      return Promise.reject("登录信息已过期,请重新登录！");
    }
    // 返回响应数据
    return Promise.reject(error);
  }
);

export default instance;
