<script setup>
import { onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getPersonHomeworkListAPI } from '@/apis/teacher'
const route = useRoute();
const router = useRouter();
const personHomeworkList = ref([]);

const getPersonHomeworkList = async () => {
    const course_id = route.params.course_id;
    const homework_id = route.params.homework_id;
    const res = await getPersonHomeworkListAPI(course_id, homework_id);
    personHomeworkList.value = res.data.data;
    console.log(res.data);
}
const marking = (row) => {
    console.log("marking list row : ",row);
    router.push({
        name: 'marking-detail',
        params: {
            course_id: row.course_id,
            person_id: row.person_id,
            homework_id:row.homework_id
       }
    })
 /*    const path = `/markingDetail/${row.person_id}/${row.course_id}/${row.homework_id}`;
    const fullPath = router.resolve({ path }).href;
    window.open(fullPath, '_blank'); */
}

onMounted(() => {
    console.log("teacher Marking params : ", route.params);
    getPersonHomeworkList();
})
</script>

<template>
    <el-table :data="personHomeworkList" style="width: 70%  height:500px;">
        <el-table-column prop="person_id" label="person_id" width="180" />
        <el-table-column prop="person_name" label="person_name" width="180" />
        <el-table-column label="score">
            <template #default="scope">
                <span v-if="scope.row.score === null">未批改</span>
                <span v-else>{{ scope.row.score }}</span>
            </template>
        </el-table-column>
        <el-table-column >
            <template #default="scope">
                <el-button v-if="scope.row.create_time===null" disable> 未交 </el-button>
                <el-button v-else @click="marking(scope.row)">查看批改</el-button>
            </template>
        </el-table-column>
    </el-table>
</template>