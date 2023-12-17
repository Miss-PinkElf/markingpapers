<script setup>
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import {getPersonHomeworkListAPI} from '@/apis/teacher'
const route = useRoute();
const personHomeworkList = ref([]);

const getPersonHomeworkList = async () => {
    const course_id = route.params.course_id;
    const homework_id = route.params.homework_id;
    const res = await getPersonHomeworkListAPI(course_id, homework_id);
    console.log(res.data);
}


onMounted(() => {
    console.log("teacher Marking params : ", route.params);
    getPersonHomeworkList();
})
</script>

<template>

    <el-table :data="tableData" style="width: 100%">
        <el-table-column prop="date" label="Date" width="180" />
        <el-table-column prop="name" label="Name" width="180" />
        <el-table-column prop="address" label="Address" />
    </el-table>
    
</template>