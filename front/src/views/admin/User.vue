<template>
    <div class="head">
        <el-input type="text" v-model="keyword" style="margin-right:15px;" </el-input>
            <el-button type="primary" :icon="Search" @click="handleSearch">搜索</el-button>
            <!-- <el-button type="primary" :icon="Plus" @click="addCallBack">添加</el-button> -->

    </div>
    <el-table :data="tableData" :scrollbar-always-on="true" style="width: 100%" max-height="450">
        <el-table-column prop="id" label="ID" fixed />
        <el-table-column prop="username" label="用户名" />
        <el-table-column prop="role" label="角色" :formatter="roleFormatter" />
        <el-table-column label="操作" fixed="right" width="300px" align="center">
            <template #default="scope">
                <el-button type="primary" :icon="Edit" @click="editCallBack(scope.row)">修改密码</el-button>
                <el-popconfirm confirm-button-text="确定" cancel-button-text="取消" :icon="InfoFilled" icon-color="#ff6c37"
                    title="确定删除吗?" @confirm="handleDelete(scope.row.id)" @cancel="cancelEvent">
                    <template #reference>
                        <el-button type="danger" :icon="Delete" :disabled="scope.row.role === 'admin'">删除</el-button>
                    </template>
                </el-popconfirm>

            </template>
        </el-table-column>
    </el-table>
    <div class="pager">
        <el-pagination v-model:current-page="currentPage" v-model:page-size="currentSize"
            layout=" prev, pager, next,slot" @current-change="handlePaginationChange" :total="total">
            <template #default>
                <div class="slot">
                    <div class="sizes">
                        <el-select v-model="currentSize" placeholder="页数" size="normal"
                            @change="handlePaginationChange">
                            <el-option v-for="size in pageSizes" :key="size" :label="size + '/页'" :value="size" />
                        </el-select>
                    </div>
                    <div class="total">
                        <div class="label">
                            总数 :
                        </div>
                        <div class="value">
                            {{ total }}
                        </div>
                    </div>
                    <div class="jumper">
                        <div class="label">
                            跳转至
                        </div>
                        <div class="input">
                            <el-input v-model.number="currentPage" @change="handlePaginationChange"
                                style="width: 50px;" />
                        </div>
                    </div>
                </div>
            </template>
        </el-pagination>
    </div>


    <el-dialog v-model="editVisible" width="500" title="修改密码">
        <el-input type="text" v-model="editForm.username" placeholder="" disabled />
        <el-input type="password" v-model="editForm.password" placeholder="密码,不填则不会修改" />
        <template #footer>
            <div class="dialog-footer">
                <el-button @click="editVisible = false">取消</el-button>
                <el-button type="primary" @click="handleEdit">
                    确定
                </el-button>
            </div>
        </template>
    </el-dialog>


</template>

<script setup>
import { ref, onMounted } from "vue";
import { list,update,del } from "@/api/user";
import { ElMessage } from "element-plus";
import { Search, Edit } from "@element-plus/icons-vue"
const tableData = ref([]);

const keyword = ref("");

const currentPage = ref(1);
const currentSize = ref(5);
const pageSizes = [5, 10, 20, 50]
const total = ref(0)

function roleFormatter(row, column, cellValue) {
    if (cellValue === 'admin') {
        return '管理员';
    } else if (cellValue === 'patient') {
        return '病人';
    } else if (cellValue === 'doctor') {
        return '医生';
    }
}

function getList() {
    list( currentPage.value, currentSize.value,keyword.value).then((res) => {
        console.log(res.data);
        
        if (res.data.code === 200) {
            tableData.value = res.data.data.records;
            total.value = res.data.data.total
        }
    });

}


function handlePaginationChange() {
    getList();
}

onMounted(async () => {
    await getList();
});

const editVisible = ref(false);

const editForm = ref({})

function editCallBack(row) {
    editForm.value = Object.assign({}, row)
    if (editForm.value.password) {
        editForm.value.password = ""
    }
    editVisible.value = true
}

function handleSearch() {
    getList();
}

function handleEdit() {
    const formData = new FormData();
    for (const key of Object.keys(editForm.value)) {
        if (editForm.value[key]) {
            formData.append(key, editForm.value[key])
        }
    }

    update(formData).then((res) => {
        if (res.data.code === 200) {
            getList();
            ElMessage({ message: "修改成功", type: "success" })
            editVisible.value = false
        }
    });
}

function handleDelete(id) {
    del(id).then((res) => {
        if (res.data.code === 200) {
            ElMessage({ message: "删除成功", type: "success" })
            getList();
        }
    });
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
</style>
