<script lang="ts" setup>
import { ref } from 'vue'
import router from '@/router';
import { useRoute } from 'vue-router';
const route = useRoute();
const course_id = route.params.id;
const activeIndex = ref('1')
const activeIndex2 = ref('1')
const handleSelect = (key: string, keyPath: string[]) => {
    console.log(key, keyPath)
}
</script>
<template>
    <div class="common-layout">
        <el-container>
            <el-header>
                <el-menu :default-active="activeIndex" class="el-menu-demo" mode="horizontal" @select="handleSelect">
                    <el-menu-item index="1" @click="$router.push({path:`/taskTeaList/${course_id}`})">任务列表</el-menu-item>
                    <el-sub-menu index="2">
                        <template #title>添加</template>
                        <el-menu-item index="2-1" @click="$router.push({path:`/addSignIn/${course_id}`})">签到</el-menu-item>
                        <el-menu-item index="2-2">item two</el-menu-item>
                        <el-menu-item index="2-3">item three</el-menu-item>
                        <el-sub-menu index="2-4">
                            <template #title>item four</template>
                            <el-menu-item index="2-4-1">item one</el-menu-item>
                            <el-menu-item index="2-4-2">item two</el-menu-item>
                            <el-menu-item index="2-4-3">item three</el-menu-item>
                        </el-sub-menu>
                    </el-sub-menu>
                    <el-menu-item index="3" disabled>Info</el-menu-item>
                    <el-menu-item index="4">Orders</el-menu-item>
                </el-menu>
            </el-header>
            <el-main style="margin-top: 50px;">
                <RouterView />
            </el-main>
        </el-container>
    </div>
</template>