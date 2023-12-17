<script setup>
import { onMounted, ref } from 'vue';
import { useUserStore } from '@/stores/userStore';
import { useRouter } from 'vue-router';
const router = useRouter();
// 假设 courses 是一个包含课程信息的数组
const courses = ref([]);
const getCourseList = async () => {
  const { getUserCourseList } = useUserStore();
  const res = await getUserCourseList();
  courses.value = res.data.data;
  console.log("courses : ",courses.value);
}
const LookDetail = (id,status) => {
  console.log("course_id : ", id);
  console.log("course_id : ", status);
  if(status===0)
    router.push({ path: `/courseInfo/${id}`})
  else if (status === 1)
    router.push({ path: `/courseInfoTeacher/${id}`})
  
}
onMounted(() => {
  getCourseList();
})

</script>

<template>
    <el-row :gutter="20">
      <!-- 循环遍历课程或项目数组 -->
      <el-col :span="6" v-for="item in courses" :key="item.id">
        <el-card style="margin-top: 10px;">
          <img :src="item.imageSrc" class="image" />
          <div style="padding: 14px">
            <span>{{ item.course_name }}</span>
            <div class="bottom clearfix">
              <el-button type="text" class="button" @click="LookDetail(item.course_id,item.status)">查看详情</el-button>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
</template>
  

  
  <style scoped>
  .image {
    width: 100%;
    display: block;
    border-radius: 4px;
  }
  
  .bottom .time {
    float: left;
    color: #999;
  }
  
  .bottom .button {
    float: right;
  }
  </style>
  