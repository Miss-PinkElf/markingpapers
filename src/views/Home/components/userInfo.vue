<script setup>
import { useUserStore } from '@/stores/userStore';


const { userInfo } = useUserStore();


</script>
<template>

  
    <el-descriptions
      title="个人信息"
      direction="vertical"
      :column="2"
      size="large"

      border
    >
      <el-descriptions-item label="RealName">{{ userInfo.data.realName }}</el-descriptions-item>
      <el-descriptions-item label="id">{{ userInfo.data.id }}</el-descriptions-item>
      <el-descriptions-item label="School">{{ userInfo.data.school }}</el-descriptions-item>
      <el-descriptions-item label="username">{{ userInfo.data.username }}</el-descriptions-item>
    
    
    </el-descriptions>

  </template>
  
  <script setup lang="ts">
  
  </script>
  
  <style scoped>
  .el-descriptions {
    margin-top: 20px;
    margin-left: 20px;
    width: 500px;
  }
  </style>
  