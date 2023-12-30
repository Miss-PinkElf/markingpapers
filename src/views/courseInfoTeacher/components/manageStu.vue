<script setup>
import { ElMessage } from 'element-plus';
import { onMounted, ref } from 'vue';
import { ImportStuAPI, getStuListAPI, deleteStuAPI, deleteStuListAPI } from '@/apis/teacher'
import { getCourseNameAPI } from '@/apis/user'
import { useRoute } from 'vue-router';
import { useUserStore } from '@/stores/userStore';
const { userInfo } = useUserStore();
const headers = {
  token: userInfo.data.token,
}
const uploadRef = ref(null);
const fileList = ref([]);
const route = useRoute();
const formLabelWidth = '140px'
const dialogFormVisible = ref(false);
const isDelete = ref(false);
const isDeleteList = ref(false);
const openDialog = () => {
  dialogFormVisible.value = true;
}
//获取数据
const stuList = ref([]);
const getStuList = async () => {
  const res = await getStuListAPI(route.params.id);
  stuList.value = res.data.data;

}
//op
const row_stu = ref({});
const deleteStu = async () => {
  const stuInfo = {
    person_id: row_stu.value.id,
    course_id: route.params.id
  }
  console.log(row_stu.value);
  await deleteStuAPI(stuInfo);
  const index = stuList.value.findIndex(stu => stu.id === row_stu.value.id);
  if (index !== -1) {
    stuList.value.splice(index, 1);
  }
  isDelete.value = false;
  ElMessage({
    message: '删除成功',
    type:'success'
  })
  row_stu.value = {};
}
const openDeleteStu = (row) => {
  row_stu.value = row;
  isDelete.value = true;
}
//多选
const selectStuList = ref([]);
const handleSelectionChange = (val) => {
  selectStuList.value = val;
  console.log("val", selectStuList.value);
}
const deleteStuList = async () => {
  const stuInfo = selectStuList.value.map(stu => ({
    person_id: stu.id,
    course_id: route.params.id
  }));
  if (stuInfo.length === 0) {
    ElMessage({
      message: '无选择',
      type: 'warning'
    })
    isDeleteList.value = false;
    return;
  }
  await deleteStuListAPI(stuInfo);
  // 创建一个包含所有要删除的学生ID的集合
  const idsToDelete = new Set(stuInfo.map(info => info.person_id));

  // 遍历stuList，过滤掉需要删除的学生
  stuList.value = stuList.value.filter(stu => !idsToDelete.has(stu.id));
  isDeleteList.value = false;
  ElMessage({
    message: '删除成功',
    type:'success'
  })

}
onMounted(async () => {
  await getStuList();
})
//上传文件
// 文件选择变化时调用
function handleFileChange(file, fileList) {
  console.log('选中的文件:', file);
}

// 上传文件之前的钩子，用于校验文件类型
function beforeUpload(file) {
  const isExcel = file.name.endsWith('.xls') || file.name.endsWith('.xlsx');
  if (!isExcel) {
    ElMessage({
      message: '只能上传Excel',
      type: 'warning'
    })
  }
  return isExcel;
}

// 移除文件时调用
function handleRemove(file, fileList) {
  console.log('移除的文件:', file);
}

// 提交上传文件到服务器
function submitUpload() {
  if (uploadRef.value) {
    console.log("uploadRef",uploadRef.value);
    console.log("fileList",fileList);
    uploadRef.value.submit();
    //fileList.value = [];
  }
}

// 点击下载模板
function downloadTemplate() {
  // 假设 'template.xlsx' 是你的模板文件名
  const url = 'http://localhost:8080/staticFile/importUserTemplate-alliance.xls'; // 更改为你的模板文件路径
  window.open(url, '_blank');
}
//成功上传
const handleFileSuccess = async (response, file, fileList) => {
  fileList.value = [];
  response.code = route.params.id;
  const res = await getCourseNameAPI(response.code);
  response.msg = res.data.data;

  console.log("fileResponse", response);
  await ImportStuAPI(response);
  dialogFormVisible.value = false;
  ElMessage({
    message: '上传成功',
    type: 'success'
  })
}
//失败上传
const handleFileError = () => {
  ElMessage({
    message: '上传失败请重试',
    type: 'warning'
  })
}
</script>

<template>
  <div class="common-layout">
    <el-container>
      <el-header>
        <el-button @click="openDialog">添加学生</el-button>
        <el-button @click="isDeleteList = true">批量删除</el-button>
      </el-header>
      <el-main>


        <el-dialog v-model="dialogFormVisible" title="添加学生">

          <div>
            <!-- 下载模板按钮 -->
            <el-button type="primary" @click="downloadTemplate">下载模板</el-button>

            <!-- 上传组件 -->
            <el-upload ref="uploadRef" class="upload-demo" action="http://localhost:8080/upload/file"
              :on-success="handleFileSuccess" :before-upload="beforeUpload" :on-error="handleFileError"
              :headers="headers"
              v-model:file-list="fileList" :limit="1" accept=".xls,.xlsx" :auto-upload="false">
              
              <template #trigger>
                <el-button type="primary">select file</el-button>
              </template>

              <el-button :disabled="fileList.length === 0" class="ml-3" type="success" @click="submitUpload">
                upload to server
              </el-button>

              <template #tip>
                <div class="el-upload__tip">
                  只能上传 .xls 或 .xlsx 文件
                </div>
              </template>
            </el-upload>
          </div>

        </el-dialog>


        <el-table :data="stuList" height="600" style="width: 100%; height: 70%;"
          @selection-change="handleSelectionChange">

          <el-table-column type="selection" width="55" />
          <el-table-column prop="realName" label="Name" width="120" />
          <el-table-column prop="school" label="School" width="200" />
          <el-table-column prop="college" label="College" width="120" />
          <el-table-column prop="real_class" label="Real_class" width="600" />

          <el-table-column fixed="right" label="Operations" width="120">
            <template #default="scope">
              <el-button  type="primary" size="small" @click="openDeleteStu(scope.row)" :disabled="scope.row.status===1">delete</el-button>
            </template>
          </el-table-column>

        </el-table>

        <el-dialog v-model="isDelete" title="是否删除">
          <template #footer>
            <span class="dialog-footer">
              <el-button @click="isDelete = false">Cancel</el-button>
              <el-button type="primary" @click="deleteStu">
                Confirm
              </el-button>
            </span>
          </template>
        </el-dialog>


        <el-dialog v-model="isDeleteList" title="是否删除">
          <template #footer>
            <span class="dialog-footer">
              <el-button @click="isDeleteList = false">Cancel</el-button>
              <el-button type="primary" @click="deleteStuList">
                Confirm
              </el-button>
            </span>
          </template>
        </el-dialog>

      </el-main>
    </el-container>
  </div>
</template>