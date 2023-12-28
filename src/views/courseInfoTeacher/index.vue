
<script  setup>
import { ref ,onMounted} from 'vue'
import { Menu as IconMenu, Message, Setting } from '@element-plus/icons-vue'
import { useRoute } from 'vue-router';
import {queryCourseAPI} from '@/apis/user'
const route = useRoute();
const id = route.params.id;
const courseInfo = ref({});
const getCourseInfo = async  () => {
  const res =await queryCourseAPI(id);
  console.log("res : ", res.data);
  courseInfo.value = res.data.data;
}
onMounted(async() => {
  await getCourseInfo();
})
const item = {
  date: '2016-05-02',
  name: 'Tom',
  address: 'No. 189, Grove St, Los Angeles',
}
const tableData = ref(Array.from({ length: 20 }).fill(item))
const imageSrc = new URL('../views/Layout/image.jpg', import.meta.url).href;
</script>


<template>
    <el-container class="layout-container-demo" style="height: 700px ">
      <el-aside width="200px" style="margin-left: 0px;">
        <el-header style="text-align: left; height: 100px;">
          <div>
          
            <span>课程名字 :{{ courseInfo?.course_name }}</span>
            <br>
            <span>课程代码 : {{ courseInfo?.id }}</span>
          </div>
        </el-header>
        <el-scrollbar>
          <el-menu :default-openeds="['1', '3']">
            <el-sub-menu index="1">
              <template #title>
                <el-icon><message /></el-icon>Navigator One
              </template>
              <el-menu-item-group>
                <template #title>Group 1</template>
                <el-menu-item index="1-1" @click="$router.push({path:`/homeworkListTeacher/${id}`})">作业管理</el-menu-item>
                <el-menu-item index="1-2" @click="$router.push({path:`/manageStu/${id}`})">人员管理</el-menu-item>
                <el-menu-item index="1-3" @click="$router.push({path:`/taskTea/${id}`})">任务</el-menu-item>
              </el-menu-item-group>
            
            </el-sub-menu>
          </el-menu>
        </el-scrollbar>
      </el-aside>
  
      <el-container>
        
        <el-main>
          <el-scrollbar>
            <RouterView/>
          </el-scrollbar>
        </el-main>
      </el-container>
    </el-container>
  </template>
  

  
  <style scoped>
  .layout-container-demo .el-header {
    position: relative;
    margin-left: 0px;
    background-color: var(--el-color-primary-light-7);
    color: var(--el-text-color-primary);
  }
  .layout-container-demo .el-aside {
    color: var(--el-text-color-primary);
    background: var(--el-color-primary-light-8);
  }
  .layout-container-demo .el-menu {
    border-right: none;
  }
  .layout-container-demo .el-main {
    padding: 0;
  }
  .layout-container-demo .toolbar {
    display: inline-flex;
    align-items: center;
    justify-content: center;
    height: 100%;
    right: 20px;
  }
  </style>
  