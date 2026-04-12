<template>
  <div>
    <el-card style="width: 800px" shadow="always">
      <template #header>
        <div class="card-header">个人信息</div>
      </template>
      <div class="item">
        <div class="label">手机号(用户名):</div>
        <div class="value">{{ doctor.phone }}</div>
      </div>
      <div class="item">
        <div class="label">姓名:</div>
        <div class="value">{{ doctor.name }}</div>
      </div>
      <div class="item">
        <div class="label">性别:</div>
        <div class="value">{{ doctor.gender }}</div>
      </div>
      <div class="item">
        <div class="label">科室:</div>
        <div class="value">{{ doctor.departmentName }}</div>
      </div>
      <div class="item">
        <div class="label">职称:</div>
        <div class="value">{{ doctor.title }}</div>
      </div>
      <div class="item">
        <div class="label">个人简介:</div>
        <div class="value">{{ doctor.introduction }}</div>
      </div>
      <div class="item">
        <div class="label">工作经历:</div>
        <div class="value">{{ doctor.workExperience }}</div>
      </div>
      <template #footer>
        <el-button type="primary" @click="dialogVisible = true">
          修改密码
        </el-button>
        <!-- <el-button type="primary" @click="editFormVisible = true">
          修改信息
        </el-button> -->
      </template>
    </el-card>
    <el-dialog v-model="dialogVisible" title="修改密码" width="300px">
      <el-input
        type="password"
        v-model="password"
        placeholder="请输入新密码"
      ></el-input>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleUpdatePassword">
            确定
          </el-button>
        </div>
      </template>
    </el-dialog>
    <!-- <el-dialog v-model="editFormVisible" title="修改信息" width="500px">
      <el-form :model="doctorForm">
        <el-form-item label="手机号">
          <el-input v-model="doctorForm.phone" />
        </el-form-item>
        <el-row :gutter="10">
          <el-col :span="8">
            <el-form-item label="姓名">
              <el-input v-model="doctorForm.name" />
            </el-form-item>
          </el-col>
          <el-col :span="8"
            ><el-form-item label="性别">
              <el-radio-group v-model="doctorForm.gender">
                <el-radio label="男">男</el-radio>
                <el-radio label="女">女</el-radio>
              </el-radio-group>
            </el-form-item></el-col
          >
          <el-col :span="8">
            <el-form-item label="departmentName">
              <el-input v-model.number="doctorForm.age" type="number" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="通讯地址">
          <el-input v-model="doctorForm.address" />
        </el-form-item>
        <el-form-item label="病史">
          <el-input v-model="doctorForm.medicalHistory" />
        </el-form-item>
        <el-form-item label="过敏史">
          <el-input v-model="doctorForm.allergyHistory" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="editFormVisible = false">取消</el-button>
          <el-button type="primary" @click="handleUpdateInfo"> 确定 </el-button>
        </div>
      </template>
    </el-dialog> -->
  </div>
</template>

<script setup>
import { ref, computed, toRef } from "vue";
import { update } from "@/api/user";
import { update as updatedoctor, get as getdoctor } from "@/api/doctor";
import { ElMessage } from "element-plus";
import { useInfoStore } from "@/store/useInfoStore";
const infoStore = useInfoStore();
const user = infoStore.user;
// const doctor = computed(() => infoStore.doctor);

const doctor = toRef(infoStore, "doctor");

const dialogVisible = ref(false);
const editFormVisible = ref(false);
const password = ref("");

const doctorForm = ref({
  ...doctor.value,
});

console.log(doctorForm.value);

async function handleUpdatePassword() {
  user.password = password.value;
  const res = await update(user);
  if (res.data.code === 200) {
    ElMessage({
      type: "success",
      message: "修改成功!",
    });
  }
  dialogVisible.value = false;
}

async function handleUpdateInfo() {
  const res = await updatedoctor(doctorForm.value);

  if (res.data.code === 200) {
    const {
      data: { data },
    } = await getdoctor(doctor.value.id);

    infoStore.setdoctor(data);
    ElMessage({
      type: "success",
      message: "信息修改成功!",
    });
    editFormVisible.value = false;
  } else {
    ElMessage({
      type: "error",
      message: "信息修改失败!",
    });
  }
}
</script>

<style lang="scss" scoped>
.card-header {
  font-weight: bold;
  font-size: 25px;
}
.item {
  display: flex;
  margin-bottom: 20px;
  .label {
    font-weight: bold;
    font-size: 20px;
    width: 200px;
  }
  .value {
    font-weight: bold;
    font-size: 20px;
    color: #008c8c;
  }
}
</style>
