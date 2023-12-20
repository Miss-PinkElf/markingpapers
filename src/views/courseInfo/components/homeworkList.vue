<script setup>
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router'
import { useUserStore } from '@/stores/userStore'
import HomeworkItem from '@/views/courseInfo/components/homeworkItem.vue'
const route = useRoute();
const homeworkList = ref([]);
const getHomeworkList = async () => {
    const { getPersonHomeworkList } = useUserStore();
    const course_id = route.params.id;
    const res = await getPersonHomeworkList(course_id);
    console.log("res : ",res.data.data);
    homeworkList.value = res.data.data;
    console.log("homeworkList",homeworkList.value);
}
onMounted(() => {
    getHomeworkList();
    console.log("homeworkList2",homeworkList.value);
})

</script>

<template>
    <div>
        <span v-if="homeworkList.length===0"> 暂无作业 </span>
        <el-row v-for=" homework in homeworkList" :key="homework.id" :gutter="10">
            <HomeworkItem :courseHomework="homework"></HomeworkItem>
        </el-row>
    </div>
</template>