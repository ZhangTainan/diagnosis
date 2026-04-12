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
    <el-button type="primary" :icon="Plus" @click="addCallBack">添加</el-button>
  </div>
  <el-table
    :data="tableData"
    :scrollbar-always-on="true"
    style="width: 100%"
    max-height="450"
  >
    <el-table-column prop="id" label="ID" fixed />
    <el-table-column prop="idCard" label="身份证号" />
    <el-table-column prop="name" label="姓名" />
    <el-table-column prop="gender" label="性别" />
    <el-table-column prop="age" label="年龄" />
    <el-table-column prop="address" label="通讯地址" />
    <el-table-column prop="medicalHistory" label="病史" />
    <el-table-column prop="allergyHistory" label="过敏史" />
    <el-table-column label="操作" fixed="right" width="200px" align="center">
      <template #default="scope">
        <el-button
          type="primary"
          :icon="Edit"
          circle
          @click="editCallBack(scope.row)"
        ></el-button>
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
            <el-button
              type="danger"
              :icon="Delete"
              @click=""
              circle
            ></el-button>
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

  <el-dialog v-model="editVisible" width="600" title="修改">
    <el-form>
      <el-row>
        <el-col :span="12">
          <el-form-item label="身份证号" label-position="left">
            <el-input
              type="text"
              v-model.trim="editForm.idCard"
              style="width: 200px"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机号" label-position="left">
            <el-input
              type="text"
              v-model.trim="editForm.phone"
              style="width: 200px"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="姓名" label-position="left">
            <el-input v-model="editForm.name" style="width: 100px" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="年龄" label-position="left">
            <el-input
              type="number"
              v-model.number="editForm.age"
              style="width: 100px"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="性别" label-position="left">
            <el-radio-group v-model="editForm.gender">
              <el-radio value="男">男</el-radio>
              <el-radio value="女">女</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="通讯地址" label-position="left">
        <el-input type="text" v-model="editForm.address" />
      </el-form-item>
      <el-form-item label="病史" label-position="left">
        <el-input type="text" v-model="editForm.medicalHistory"></el-input>
      </el-form-item>
      <el-form-item label="过敏史" label-position="left">
        <el-input type="text" v-model="editForm.allergyHistory"></el-input>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="editVisible = false">取消</el-button>
        <el-button type="primary" @click="handleEdit"> 确定 </el-button>
      </div>
    </template>
  </el-dialog>

  <el-dialog v-model="addVisible" width="600" title="添加">
    <el-form>
      <el-row>
        <el-col :span="12">
          <el-form-item label="身份证号" label-position="left">
            <el-input
              type="text"
              v-model.trim="addForm.idCard"
              style="width: 200px"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机号" label-position="left">
            <el-input
              type="text"
              v-model.trim="addForm.phone"
              style="width: 200px"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="姓名" label-position="left">
            <el-input v-model="addForm.name" style="width: 100px" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="年龄" label-position="left">
            <el-input
              type="number"
              v-model.number="addForm.age"
              style="width: 100px"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="性别" label-position="left">
            <el-radio-group v-model="addForm.gender">
              <el-radio value="男">男</el-radio>
              <el-radio value="女">女</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="通讯地址" label-position="left">
        <el-input type="text" v-model="addForm.address" />
      </el-form-item>
      <el-form-item label="病史" label-position="left">
        <el-input type="text" v-model="addForm.medicalHistory"></el-input>
      </el-form-item>
      <el-form-item label="过敏史" label-position="left">
        <el-input type="text" v-model="addForm.allergyHistory"></el-input>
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
import { list, del, update, add } from "@/api/patient";
import { ElMessage } from "element-plus";
import { Search, Plus, Edit, Delete } from "@element-plus/icons-vue";
const tableData = ref([]);

const keyword = ref("");

const currentPage = ref(1);
const currentSize = ref(5);
const pageSizes = [5, 10, 20, 50];
const total = ref(0);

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
  add(addForm.value).then((res) => {
    if (res.data.code === 200) {
      ElMessage({ message: "添加成功", type: "success" });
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
