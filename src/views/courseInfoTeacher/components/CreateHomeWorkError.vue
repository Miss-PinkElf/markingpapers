<script setup>
import { ref } from 'vue';
import { addHomework } from '@/apis/teacher';
import homeworkContent from '@/views/courseInfoTeacher/components/addArticle.vue'
import moment from 'moment';
import { ElMessage } from 'element-plus';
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
    console.log(response); 
    ElMessage({
    message: '添加成功',
    type:'success'
  })

 
    // 处理响应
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
      <el-input v-model="homeworkInfo.title" style="width: 200px;" />
    </el-form-item>
    <el-form-item label="时间" style="width: 600px;">
      <el-date-picker v-model="range_time" type="datetimerange" start-placeholder="开始日期" end-placeholder="结束日期"
      format="YYYY-MM-DDTHH:mm:ss" style="width: 200px;" />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="Submit">提交2</el-button>
      <el-button>取消</el-button>
    </el-form-item>
  </el-form>

  <homeworkContent :homeworkDetail="homeworkInfo"></homeworkContent>
</template>
