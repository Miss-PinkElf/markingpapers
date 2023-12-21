<script setup>
import { onMounted, pushScopeId, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/userStore'
import HomeworkItem from '@/views/courseInfoTeacher/components/homeworkItem.vue'
const route = useRoute();
const router = useRouter();
const course_id = route.params.id;
const homeworkList = ref([]);
const getHomeworkList = async () => {
    const { getPersonHomeworkList } = useUserStore();
    console.log("params : ",route.params);
    const res = await getPersonHomeworkList(course_id);
    console.log("res : ",res.data.data);
    homeworkList.value = res.data.data;
    console.log("homeworkList",homeworkList.value);
}

const addHomework = () => {
    console.log("homeworkListTeacher course_id", course_id);
    const path = `/addHomework/${course_id}`
    const fullPath = router.resolve({ path }).href;
    window.open(fullPath, '_blank');
    //router.push({path:`/addHomework/${course_id}`})
}
onMounted( async () => {
    await getHomeworkList();
    console.log("homeworkList2",homeworkList.value);
})

</script>

<template>
    <div>
        <el-button @click="addHomework">添加作业</el-button>
    </div>
    <div>
        <el-row v-for=" homework in homeworkList" :key="homework.id" :gutter="10">
            <HomeworkItem :courseHomework="homework"></HomeworkItem>
        </el-row>
    </div>
</template>