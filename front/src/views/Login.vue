<template>
  <div>
    <img class="bg" :src="bg" />
    <div class="form">
      <div class="title">智能挂号问诊平台</div>
      <el-form label-width="auto">
        <el-form-item label="用户名" label-position="left">
          <el-input v-model="user.username" />
        </el-form-item>
        <el-form-item label="密码" label-position="left">
          <el-input type="password" v-model="user.password" />
        </el-form-item>
      </el-form>
      <div class="login-btn">
        <el-button type="primary" @click="handleSubmit" :loading
          >登录</el-button
        >
        <router-link to="/register">
          <el-button type="success">注册</el-button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import bg from "@/assets/bg.png";
import { reactive, ref } from "vue";
import { login } from "@/api/user";
import { ElMessage } from "element-plus";
import { useRouter } from "vue-router";
import { useInfoStore } from "@/store/useInfoStore";
import { getByPhone as getPatient } from "@/api/patient";
import { getByPhone as getDoctor } from "@/api/doctor";
const router = useRouter();
const infoStore = useInfoStore();
const user = reactive({
  username: "",
  password: "",
});
const loading = ref(false);
async function handleSubmit() {
  loading.value = true;
  const res = await login(user.username, user.password);
  if (res.data.code === 200) {
    const user = res.data.data;
    infoStore.setUser(user);

    if (user.role === "patient") {
      const res = await getPatient(user.username);
      const patient = res.data.data;
      infoStore.setPatient(patient);
    }
    if (user.role === "doctor") {
      const res = await getDoctor(user.username);
      const doctor = res.data.data;
      infoStore.setDoctor(doctor);
    }

    ElMessage({
      type: "success",
      message: res.msg || "登录成功",
    });
    router.push({ name: "home" });
  }
  loading.value = false;
}
</script>

<style lang="scss" scoped>
.bg {
  width: 100vw;
  height: 100vh;
  position: absolute;
  left: 0;
  top: 0;
}

.form {
  position: absolute;
  border-radius: 10px;
  box-shadow: 5px 5px 10px 10px rgba(0, 0, 0, 0.3);
  width: 400px;
  height: 200px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin: auto;
  left: 60%;
  top: 30%;
  opacity: 0.85;
  padding: 1em;
  .login-btn {
    width: 100%;
    position: absolute;
    display: flex;
    justify-content: center;
    bottom: 2em;
    gap: 1em;
  }
  .title {
    color: #fff;
    position: absolute;
    font-family: "Courier New", Courier, monospace;
    font-weight: bold;
    font-size: 18px;
    top: 2em;
  }
}
</style>
