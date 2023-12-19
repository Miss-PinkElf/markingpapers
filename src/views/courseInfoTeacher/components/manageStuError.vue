<script setup>
import { ElMessage } from 'element-plus';
import { ref } from 'vue';

const uploadRef = ref(null);
const fileList = ref([]);

const formLabelWidth = '140px'
const dialogFormVisible = ref(false);
const openDialog = () => {
    dialogFormVisible.value = true;
}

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
          type:'warning'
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
    uploadRef.value.submit();
  }
}

// 点击下载模板
function downloadTemplate() {
  // 假设 'template.xlsx' 是你的模板文件名
  const url = '/path-to-your-template/template.xlsx'; // 更改为你的模板文件路径
  window.open(url, '_blank');
}
//成功上传
const handleFileSuccess = (response, file, fileList) => {
 
  console.log("fileResponse", response);
  fileList.value = [];
  dialogFormVisible.value = false;
}
//失败上传
const handleFileError = () => {
  ElMessage({
    message: '上传失败请重试',
    type:'warning'
  })
}
</script>

<template>
    <div class="common-layout">
        <el-container>
            <el-header>
                <el-button @click="openDialog">添加学生</el-button>
            </el-header>
            <el-main>


                <el-dialog v-model="dialogFormVisible" title="添加学生">

                    <div>
                        <!-- 下载模板按钮 -->
                        <el-button type="primary" @click="downloadTemplate">下载模板</el-button>

                        <!-- 上传组件 -->
                        <el-upload ref="uploadRef" action="http://localhost:8080/upload/file" 
                            :on-change="handleFileChange"
                            :before-upload="beforeUpload"
                            :on-success="handleFileSuccess"
                            :on-error="handleFileError"
                            v-model:file-list="fileList"
                            :on-remove="handleRemove"
                            :limit="1"
                            accept=".xls,.xlsx" 
                            :auto-upload="false"
                            >
                            <!-- 触发上传的按钮 -->
                            <el-button slot="trigger" size="small" type="primary">选择文件</el-button>
                            <!-- 上传文件到服务器的按钮 -->
                            <el-button class="ml-3" size="small" type="success" @click="submitUpload"
                                :disabled="fileList.length === 0">上传文件</el-button>
                            <!-- 提示信息 -->
                            <div slot="tip" class="el-upload__tip">只能上传 .xls 或 .xlsx 文件</div>
                        </el-upload>
                    </div>

                </el-dialog>


            </el-main>
        </el-container>
    </div>
</template>