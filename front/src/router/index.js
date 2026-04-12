import { createRouter, createWebHashHistory } from "vue-router";

import routes from "./routes";

import { ElMessage } from "element-plus";
import { useInfoStore } from "@/store/useInfoStore";

const router = createRouter({
  // 4. 内部提供了 history 模式的实现。为了简单起见，我们在这里使用 hash 模式。
  history: createWebHashHistory(),
  routes, // `routes: routes` 的缩写
});

router.beforeEach((to, from, next) => {
  const user = useInfoStore().user; // 提前获取用户信息

  if (to.name === "login" || to.name === "register") {
    next(); // 确保使用next()函数来进行导航
    return;
  }

  if (!user) {
    ElMessage({
      message: "您还没有登录",
      type: "warning",
    });
    next({ name: "login" });
    return;
  }

  const role = user.role;

  if (role !== "admin" && to.path.startsWith("/admin")) {
    ElMessage({
      message: "您没有权限访问该页面",
      type: "warning",
    });
    return false;
  }

  if (role !== "patient" && to.path.startsWith("/patient")) {
    ElMessage({
      message: "您没有权限访问该页面",
      type: "warning",
    });
    return false;
  }

  if (role !== "doctor" && to.path.startsWith("/doctor")) {
    ElMessage({
      message: "您没有权限访问该页面",
      type: "warning",
    });
    return false;
  }

  next();
});

export default router;
