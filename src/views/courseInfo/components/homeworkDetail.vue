<script setup>
import { onMounted } from 'vue';
import { useRoute } from 'vue-router';

const route = useRoute();
const routeState = route.params;
const getDetail = () => {

    console.log("person_");


}

onMounted(() => {
    getDetail();
})
</script>

<template>
    <div>
        测试

        <div>
            <p>Person ID: {{ routeState.person_id }}</p>
            <p>Course ID: {{ routeState.course_id }}</p>
            <p>Homework ID: {{ routeState.homework_id }}</p>
        </div>
    </div>
</template>