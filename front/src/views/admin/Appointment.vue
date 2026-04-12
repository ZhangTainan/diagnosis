<template>
  <div class="head">
    <el-input
      type="text"
      v-model="keyword"
      style="margin-right: 15px"
      @change="handleSearch"
    ></el-input>
    <el-button type="primary" :icon="Search" @click="handleSearch"
      >搜索</el-button
    >
    <el-button type="primary" :icon="Plus" @click="addCallBack">挂号</el-button>
  </div>
  <el-table
    :data="tableData"
    :scrollbar-always-on="true"
    style="width: 100%"
    max-height="450"
  >
    <el-table-column prop="id" label="ID" fixed />
    <el-table-column prop="appointmentNo" label="单号" width="200px" />
    <el-table-column prop="departmentName" label="科室" />
    <el-table-column prop="doctorName" label="医生" />
    <el-table-column prop="doctorPhone" label="医生电话" width="150px" />
    <el-table-column
      sortable
      prop="appointmentDate"
      :formatter="dateFormatter"
      width="100px"
      label="挂号日期"
    />
    <el-table-column prop="patientName" label="病人姓名" />
    <el-table-column prop="patientPhone" label="病人手机号" width="120px" />
    <el-table-column prop="patientIdCard" label="病人身份证号" width="150px" />
    <el-table-column prop="timeSlot" label="时间段" />
    <el-table-column prop="status" label="状态">
      <template #default="{ row: { status } }">
        <el-tag type="primary" v-if="status === '待就诊'">{{ status }}</el-tag>
        <el-tag type="warning" v-if="status === '已过期'">{{ status }}</el-tag>
        <el-tag type="success" v-if="status === '已完成'">{{ status }}</el-tag>
        <el-tag type="danger" v-if="status === '已取消'">{{ status }}</el-tag>
      </template>
    </el-table-column>
    <el-table-column prop="symptoms" label="症状" width="200px" />
    <el-table-column prop="diagnosis" label="诊断结果" width="200px" />
    <el-table-column prop="prescription" label="处方" width="200px" />
    <el-table-column label="操作" fixed="right" width="200px" align="center">
      <template #default="scope">
        <el-popconfirm
          confirm-button-text="确定"
          cancel-button-text="取消"
          :icon="InfoFilled"
          icon-color="#ff6c37"
          title="确定取消吗?"
          @confirm="handleCancel(scope.row.id)"
          @cancel="cancelEvent"
        >
          <template #reference>
            <el-button type="warning" :icon="CircleClose" @click=""
              >取消</el-button
            >
          </template>
        </el-popconfirm>
        <el-popconfirm
          confirm-button-text="确定"
          cancel-button-text="取消"
          :icon="InfoFilled"
          icon-color="#ff6c37"
          title="确定删除吗?"
          @confirm="handleDelete(scope.row.id)"
          @cancel="cancelEvent"
        >
          <template #reference>
            <el-button type="danger" :icon="Delete" @click="">删除</el-button>
          </template>
        </el-popconfirm>
      </template>
    </el-table-column>
  </el-table>
  <div class="pager">
    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="currentSize"
      layout=" prev, pager, next,slot"
      @current-change="handlePaginationChange"
      :total="total"
    >
      <template #default>
        <div class="slot">
          <div class="sizes">
            <el-select
              v-model="currentSize"
              placeholder="页数"
              size="normal"
              @change="handlePaginationChange"
            >
              <el-option
                v-for="size in pageSizes"
                :key="size"
                :label="size + '/页'"
                :value="size"
              />
            </el-select>
          </div>
          <div class="total">
            <div class="label">总数 :</div>
            <div class="value">
              {{ total }}
            </div>
          </div>
          <div class="jumper">
            <div class="label">跳转至</div>
            <div class="input">
              <el-input
                v-model.number="currentPage"
                @change="handlePaginationChange"
                style="width: 50px"
              />
            </div>
          </div>
        </div>
      </template>
    </el-pagination>
  </div>

  <el-dialog v-model="editVisible" width="500" title="修改">
    <el-form>
      <el-form-item label="选择病人" label-position="left">
        <el-select
          v-model="addForm.patientId"
          filterable
          placeholder="选择病人"
          size="normal"
        >
          <el-option
            v-for="patient in patients"
            :key="patient.value"
            :label="patient.label"
            :value="patient.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="选择挂号" label-position="left">
        <el-select
          v-model="addForm.scheduleId"
          placeholder="选择挂号"
          filterable
          size="normal"
        >
          <el-option
            v-for="schedule in schedules"
            :key="schedule.value"
            :disabled="schedule.disabled"
            :label="schedule.label"
            :value="schedule.value"
          />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="editVisible = false">取消</el-button>
        <el-button type="primary" @click="handleEdit"> 确定 </el-button>
      </div>
    </template>
  </el-dialog>

  <el-dialog v-model="addVisible" width="500" title="添加">
    <el-form>
      <el-form-item label="选择病人" label-position="left">
        <el-select
          v-model="addForm.patientId"
          filterable
          placeholder="选择病人"
          size="normal"
        >
          <el-option
            v-for="patient in patients"
            :key="patient.value"
            :label="patient.label"
            :value="patient.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="选择挂号" label-position="left">
        <el-select
          v-model="addForm.scheduleId"
          placeholder="选择挂号"
          filterable
          size="normal"
        >
          <el-option
            v-for="schedule in schedules"
            :key="schedule.value"
            :disabled="schedule.disabled"
            :label="schedule.label"
            :value="schedule.value"
          />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="addVisible = false">取消</el-button>
        <el-button type="primary" @click="handleAdd"> 确定 </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { list, del, update } from "@/api/appointment";
import {
  list as listPatient,
  registration,
  cancelRegistration,
} from "@/api/patient";
import { list as listSchedule } from "@/api/schedule";
import { ElMessage } from "element-plus";
import { Search, Plus, CircleClose, Delete } from "@element-plus/icons-vue";
const tableData = ref([]);

const keyword = ref("");

const currentPage = ref(1);
const currentSize = ref(5);
const pageSizes = [5, 10, 20, 50];
const total = ref(0);

const patients = ref([]);
async function getPatients() {
  const res = await listPatient(0, 1000000);
  if (res.data.code === 200) {
    patients.value = res.data.data.records.map((patient) => ({
      value: patient.id,
      label: `${patient.name} (身份证:${patient.idCard};手机:${patient.phone})`,
    }));
  } else {
    ElMessage({ message: "获取病人列表失败", type: "error" });
  }
}

function handleCancel(appointmentId) {
  cancelRegistration(appointmentId).then((res) => {
    if (res.data.code === 200) {
      getList();
      ElMessage({ message: "取消成功", type: "success" });
    }
  });
}

const schedules = ref([]);
async function getSchedules() {
  const res = await listSchedule(0, 1000000);
  if (res.data.code === 200) {
    schedules.value = res.data.data.records.map((schedule) => ({
      value: schedule.id,
      disabled: schedule.availableAppointments <= 0,
      label: `${schedule.departmentName}-${schedule.doctorName} - ${
        schedule.workDate.split("T")[0]
      } - ${schedule.timeSlot} (${
        schedule.availableAppointments <= 0
          ? "已满"
          : "剩余" + schedule.availableAppointments
      })`,
    }));
  } else {
    ElMessage({ message: "获取排班列表失败", type: "error" });
  }
}

function getList() {
  list(currentPage.value, currentSize.value, keyword.value).then((res) => {
    if (res.data.code === 200) {
      tableData.value = res.data.data.records;
      total.value = res.data.data.total;
    }
  });
}

function handlePaginationChange() {
  getList();
}

onMounted(async () => {
  await getList();
  await getPatients();
  await getSchedules();
  addForm.value = shallowCopyObjectWithEmptyValues(tableData.value[0]);
});

const editVisible = ref(false);
const addVisible = ref(false);

function handleDelete(id) {
  del(id).then((res) => {
    if (res.data.code === 200) {
      getList();
      ElMessage({ message: "删除成功", type: "success" });
    } else {
      ElMessage({ message: "删除失败", type: "error" });
    }
  });
}

const editForm = ref({});

const addForm = ref({});

function editCallBack(row) {
  editForm.value = Object.assign({}, row);
  console.log(editForm.value);
  editVisible.value = true;
}

function addCallBack() {
  addVisible.value = true;
}

function handleSearch() {
  getList();
}

function handleEdit() {
  update(editForm.value).then((res) => {
    if (res.data.code === 200) {
      getList();
      ElMessage({ message: "修改成功", type: "success" });
      editVisible.value = false;
    }
  });
}
function handleAdd() {
  registration(addForm.value).then((res) => {
    if (res.data.code === 200) {
      ElMessage({ message: "挂号成功", type: "success" });
      addVisible.value = false;
      getList();
    }
  });
}

function shallowCopyObjectWithEmptyValues(obj) {
  const copy = {};
  for (const key in obj) {
    if (obj.hasOwnProperty(key)) {
      copy[key] = "";
    }
  }
  return copy;
}

function dateFormatter(a, b, value) {
  if (value) {
    return value.split("T")[0];
  }
}
</script>

<style lang="scss" scoped>
.head {
  width: 50%;
  display: flex;
  justify-content: space-between;
}

.pager {
  margin-top: 10px;
  display: flex;
  justify-content: center;

  .slot {
    display: flex;
    justify-content: space-around;

    .sizes {
      display: flex;
      justify-content: center;
      align-items: center;
      width: 100px;
    }

    .total {
      display: flex;
      padding: 10px;
      align-items: center;

      .label {
        padding: 0 5px;
      }

      .value {
        padding: 0 5px;
        color: #008c8c;
      }
    }

    .jumper {
      display: flex;
      padding: 5px;
      align-items: center;

      .label {
        padding: 5px;
      }

      .input {
        padding: 5px;
      }
    }
  }
}

.list {
  display: flex;
  flex-direction: column;

  .item {
    display: flex;
    justify-content: space-between;
    padding: 10px;

    .label {
      width: 80px;
      font-weight: bold;
      color: #999;
    }

    .value {
      width: 400px;
      font-weight: bold;
    }
  }
}
.detailInfo {
  .item {
    display: flex;
    justify-content: flex-start;

    > div {
      font-weight: bold;
      margin: 5px 0;
    }

    .label {
      color: #999;
      flex: 2;
      margin-right: 20px;
    }

    .value {
      color: #279947;
      flex: 6;
      // text-align: right;
    }
  }
}
</style>
