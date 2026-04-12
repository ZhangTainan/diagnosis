<template>
  <div class="admin">
    <el-row>
      <el-col :span="3" class="nav">
        <el-menu
          :default-active="activeIndex"
          class="el-menu-vertical-demo"
          @select="handleSelect"
        >
          <div class="username">
            <span class="welcome">欢迎您!</span>
            <span class="name"> {{ name }}</span>
          </div>
          <template v-if="user.role === 'admin'">
            <el-menu-item index="/admin/user">
              <el-icon>
                <User-Filled />
              </el-icon>
              用户管理
            </el-menu-item>
            <el-menu-item index="/admin/patient">
              <el-icon>
                <Avatar />
              </el-icon>
              病人管理
            </el-menu-item>
            <el-menu-item index="/admin/doctor">
              <el-icon>
                <Avatar />
              </el-icon>
              医生管理
            </el-menu-item>
            <el-menu-item index="/admin/department">
              <el-icon>
                <HomeFilled />
              </el-icon>
              科室管理
            </el-menu-item>
            <el-menu-item index="/admin/schedule">
              <el-icon>
                <Calendar />
              </el-icon>
              排班管理
            </el-menu-item>
            <el-menu-item index="/admin/medicine">
              <el-icon>
                <Sugar />
              </el-icon>
              药品管理
            </el-menu-item>
            <el-menu-item index="/admin/appointment">
              <el-icon><Document /></el-icon>
              挂号管理
            </el-menu-item>
          </template>
          <template v-if="user.role === 'patient'">
            <el-menu-item index="/patient/info">
              <el-icon>
                <Avatar />
              </el-icon>
              个人信息
            </el-menu-item>
            <el-menu-item index="/patient/appointment">
              <el-icon>
                <Document />
              </el-icon>
              我的挂号
            </el-menu-item>
            <el-menu-item index="/patient/aidiagnosis">
              <el-icon>
                <Service />
              </el-icon>
              智能问诊
            </el-menu-item>
          </template>
          <tempalate v-if="user.role === 'doctor'">
            <el-menu-item index="/doctor/info">
              <el-icon>
                <Avatar />
              </el-icon>
              个人信息
            </el-menu-item>
            <el-menu-item index="/doctor/schedule">
              <el-icon>
                <Calendar />
              </el-icon>
              我的排班
            </el-menu-item>
            <el-menu-item index="/doctor/appointment">
              <el-icon>
                <Document />
              </el-icon>
              我的挂号
            </el-menu-item>
            <el-menu-item index="/doctor/medicine">
              <el-icon>
                <Sugar />
              </el-icon>
              药品查询
            </el-menu-item>
          </tempalate>

          <el-menu-item index="exit">
            <el-icon>
              <SwitchButton />
            </el-icon>
            退出系统
          </el-menu-item>
        </el-menu>
      </el-col>
      <el-col :span="21">
        <div class="container">
          <router-view></router-view>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { useRouter } from "vue-router";
import { ref } from "vue";
import { useRoute } from "vue-router";
import {
  UserFilled,
  Avatar,
  Document,
  Calendar,
  HomeFilled,
  Sugar,
  SwitchButton,
  Service,
  User,
} from "@element-plus/icons-vue";
import { useInfoStore } from "@/store/useInfoStore";
const infoStore = useInfoStore();
const route = useRoute();
const user = infoStore.user;
const name = infoStore.name;
const activeIndex = ref(route.path);
const router = useRouter();

function handleSelect(index) {
  if (index === "exit") {
    localStorage.clear();
    infoStore.clear();
    router.push({
      name: "login",
    });
  } else {
    router.push(index);
  }
}
</script>

<style lang="scss" scoped>
.admin {
  .username {
    text-align: left;
    text-indent: 20px;
    padding: 10px 0;
    font-weight: bold;

    .name {
      padding-left: 10px;
      color: #ff6c37;
    }
  }

  .nav :deep(.el-menu) {
    height: 100vh;
  }

  .container {
    padding: 1em;
  }
}
</style>
