<script  setup>
import { ref } from 'vue'
import { useUserStore } from '@/stores/userStore';

const handleSelect = () => {
  
}

</script>


<template>
  <el-menu :default-active="activeIndex" 
  class="el-menu-demo" mode="horizontal" 
  :ellipsis="false" 
  @select="handleSelect">
    <el-menu-item index="0" style="width: 200px;">
      <img style="width: 200px;" src="/images/logo.png" />
    </el-menu-item>

    <div class="flex-grow" />


    <el-menu-item index="0">
      <el-avatar :size="70" src="http://localhost:8080/54b6d768-3156-443f-83c5-c7b679a1e25c.jpg" />
      <el-sub-menu index="2" show-timeout="50">

        <template #title></template>
        <el-menu-item index="2-1">个人信息管理</el-menu-item>
        <el-menu-item index="2-2">加入班级</el-menu-item>
        <el-menu-item index="2-3">退出账号</el-menu-item>
      </el-sub-menu>

    </el-menu-item>


  </el-menu>
</template>
  

  
<style>
.flex-grow {
  flex-grow: 1;
}
.el-menu-demo{
  height: 100px;
}
</style>
  