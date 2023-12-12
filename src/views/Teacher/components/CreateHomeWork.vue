<script setup>
import { ref } from 'vue';
import { addHomework } from '@/apis/teacher';
import moment from 'moment';

const homeworkInfo = ref({
  teacher_id:"1",
  title: '',
  content: '',
  begin_time: '',
  class_id: 1,
  class_name:'123',
  end_time: '',
  file: null // 初始化为 null
});
const range_time = ref([]);
//时间格式和后端对应
const formatDateTime = (date) => {
  return moment(date).format('YYYY-MM-DDTHH:mm:ss');
};

const Submit = async () => {
  // 更新时间范围
  homeworkInfo.value.begin_time = formatDateTime(range_time[0]);
  homeworkInfo.value.end_time = formatDateTime(range_time[1]);

  // 提交作业信息
  try {
    const response = await addHomework(homeworkInfo.value);
    console.log(response); // 处理响应
  } catch (error) {
    console.error(error); // 处理错误
  }
};

const handleUploadChange = (file, fileList) => {
  // 更新 homeworkInfo.file 为选择的文件
  if (fileList.length > 0) {
    homeworkInfo.value.file = fileList[0].raw;
    console.log("file : ",homeworkInfo.value.file);
  }
};
</script>

<template>
  <el-form :model="homeworkInfo" label-width="70px" style="margin-left: 50px; margin-top: 20px;">
    <el-form-item label="Title">
      <el-input v-model="homeworkInfo.title" />
    </el-form-item>
    <el-form-item label="时间">
      <el-date-picker v-model="range_time" type="datetimerange" start-placeholder="开始日期" end-placeholder="结束日期"
      format="YYYY-MM-DDTHH:mm:ss" style="width: 200px;" />
    </el-form-item>
    <el-form-item label="Content">
      <el-input v-model="homeworkInfo.content" type="textarea" style="width:300px;"/>
    </el-form-item>
    <el-form-item label="文件">
      <el-upload
        class="upload-demo"
        :on-change="handleUploadChange"
        :auto-upload="false">
        <el-button slot="trigger" size="small" type="primary">选择文件</el-button>
      </el-upload>
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="Submit">提交</el-button>
      <el-button>取消</el-button>
    </el-form-item>
  </el-form>
</template>
