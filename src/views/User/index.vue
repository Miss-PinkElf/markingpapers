<script setup>
import router from '@/router';
import {ref} from 'vue'
import { useRouter } from 'vue-router';
const activeIndex = ref('1');

</script>

<template>

<div class="common-layout">
    <el-container>
      <el-header><el-menu
    :default-active="activeIndex"
    class="el-menu-demo"
    mode="horizontal"
 
  >
    <el-menu-item index="1" @click="$router.replace({path:'/info'})">个人信息</el-menu-item>
    <el-menu-item index="2" @click="$router.replace({path:'/faceImage'})">头像</el-menu-item>
    <el-menu-item index="3" @click="$router.replace({path:'/pwdChange'})">修改密码</el-menu-item>
  </el-menu></el-header>
      <el-main style="margin: 50px;">
        <RouterView/>
      </el-main>
    </el-container>
  </div>
 
</template>