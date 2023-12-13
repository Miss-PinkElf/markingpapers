<template>
    <el-row :gutter="20">
      <!-- 循环遍历课程或项目数组 -->
      <el-col :span="6" v-for="item in courses" :key="item.id">
        <el-card style="margin-top: 10px;">
          <img :src="item.image" class="image" />
          <div style="padding: 14px">
            <span>{{ item.title }}</span>
            <div class="bottom clearfix">
              <time class="time">{{ item.date }}</time>
              <el-button type="text" class="button">查看详情</el-button>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
</template>
  
  <script setup>
  import { ref } from 'vue';

  // 假设 courses 是一个包含课程信息的数组
  const courses = ref([
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        }, {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
        {
            image: '/public/courseImage.png',
        title:'HuTao'
        },
    // ...您的课程或项目数据
  ]);
  </script>
  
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
  