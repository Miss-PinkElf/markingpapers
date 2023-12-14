<script setup>
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router'
import {useUserStore} from '@/stores/userStore'
const route = useRoute();
const homeworkList = ref([]);
const getHomeworkList = async () => {
    const { getPersonHomeworkList } = useUserStore();
    const course_id = route.params.id;
    const res = await getPersonHomeworkList(course_id);
    homeworkList.value = res.data.data;
}
onMounted(() => {
    getHomeworkList();
})

</script>

<template>

</template>