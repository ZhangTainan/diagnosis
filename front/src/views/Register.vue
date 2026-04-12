<template>
  <div>
    <img class="bg" :src="bg" />
    <div class="form">
      <div class="title">智能挂号问诊平台</div>
      <el-form label-width="auto">
        <el-form-item label="身份证号" label-position="left">
          <el-input v-model="user.idCard" />
        </el-form-item>
        <el-form-item label="手机号" label-position="left">
          <el-input v-model="user.phone" />
        </el-form-item>
        <el-form-item label="姓名" label-position="left">
          <el-input v-model="user.name" />
        </el-form-item>
        <el-form-item label="性别" label-position="left">
          <el-radio-group v-model="user.gender">
            <el-radio value="男">男</el-radio>
            <el-radio value="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div class="login-btn">
        <el-button type="primary" @click="handleSubmit" :loading
          >注册</el-button
        >
        <router-link to="/login">
          <el-button type="success">登录</el-button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import bg from "@/assets/bg.png";
import { reactive, ref } from "vue";
import { add } from "@/api/patient";
import { ElMessage } from "element-plus";
import { useRouter } from "vue-router";
const router = useRouter();

const user = reactive({
  idCard: "",
  phone: "",
  gender: "男",
  name: "",
});
const loading = ref(false);
async function handleSubmit() {
  loading.value = true;
  const res = await add(user);
  if (res.data.code === 200) {
    ElMessage({
      type: "success",
      message: "注册成功",
    });
    router.push({ name: "login" });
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
  height: 300px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin: auto;
  left: 60%;
  top: 20%;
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
