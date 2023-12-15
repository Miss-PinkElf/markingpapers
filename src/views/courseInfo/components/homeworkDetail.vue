<script setup>
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import { getCourseHomeworkMyself } from '@/apis/user'
import finishHomework from '@/views/courseInfo/components/addArticle.vue'
const route = useRoute();
const routeParams = route.params;
const homeworkDetail = ref({});
const getDetail = async () => {
    console.log("params",routeParams);
    const queryHomework = {
        person_id:routeParams.person_id,
        homework_id: routeParams.homework_id,
        course_id:routeParams.course_id
    }
    console.log(queryHomework);
    const res = await getCourseHomeworkMyself(queryHomework);
     res.data.data.person_id = queryHomework.person_id;
    res.data.data.homework_id = queryHomework.homework_id;
    res.data.data.course_id = queryHomework.course_id;
    homeworkDetail.value = res.data.data; 
    console.log("res : ", res.data);
    console.log("homeworkDetail : ",homeworkDetail.value);
}
onMounted(() => {
    getDetail();
})
</script>

<template>
    <div>
        <finishHomework v-if="homeworkDetail && Object.keys(homeworkDetail).length > 0" :homeworkDetail="homeworkDetail"></finishHomework>
    </div>
</template>