
<script  setup>
import { ref } from 'vue'
import { Menu as IconMenu, Message, Setting } from '@element-plus/icons-vue'
import Header from '../Layout/components/Header.vue';
const item = {
  date: '2016-05-02',
  name: 'Tom',
  address: 'No. 189, Grove St, Los Angeles',
}
const tableData = ref(Array.from({ length: 20 }).fill(item))
const imageSrc = new URL('../views/Layout/image.jpg', import.meta.url).href;
</script>


<template>
    <el-container class="layout-container-demo" style="height: 700px">


       


      <el-aside width="200px">
      
        <el-scrollbar>
          <el-menu :default-openeds="['1', '3']">
            <el-sub-menu index="1">
              <template #title>
                <el-icon><message /></el-icon>Navigator One
              </template>
              <el-menu-item-group>
                <template #title>Group 1</template>
                <el-menu-item index="1-1"  @click="$router.replace('/courseList')">我的课程</el-menu-item>
                <el-menu-item index="1-2"  @click="$router.replace('/userInfo')">我的信息</el-menu-item>
             <!--    <el-menu-item index="1-3"  @click="$router.replace('/nine')">九宫格</el-menu-item>
                <el-menu-item index="1-4"  @click="$router.replace('/chapter')">章节测试</el-menu-item>
                <el-menu-item index="1-4"  @click="$router.replace('/chapterTree')">章节Tree测试</el-menu-item> -->
              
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
  