<script setup>
import Header from './components/Header.vue';
import HeaderNew from './components/HeaderNew.vue';
import router from '@/router';
</script>

<template>
    <div class="common-layout" style="margin-left: 0px;">
      <el-container style="margin-left: 0px;">
        <el-header style="height: 130px;"> 
          <label @click="router.push({ path: '/login' })"> 爱莉希雅</label>
          <HeaderNew></HeaderNew>
        </el-header>
        <el-main  style="height: 1000px; width: 1300px; margin-left: 0px;">
          <RouterView/>
        </el-main>
        <el-footer>Footer</el-footer>

      </el-container>
    </div>
  </template>
  <style scoped>
  .demo-image .block {
    padding: 30px 0;
    text-align: center;
    border-right: solid 1px var(--el-border-color);
    display: inline-block;
    width: 20%;
    box-sizing: border-box;
    vertical-align: top;
  }
  .demo-image .block:last-child {
    border-right: none;
  }
  .demo-image .demonstration {
    display: block;
    color: var(--el-text-color-secondary);
    font-size: 14px;
    margin-bottom: 20px;
  }
  </style>