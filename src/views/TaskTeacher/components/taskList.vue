<script setup>
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import { getSignInListAPI } from '@/apis/teacher'
import TaskSignInItem from './taskSignInItem.vue';
const route = useRoute();
const course_id = route.params.id;
const signInList = ref([]);
const getSignInLis = async() => {
    const res = getSignInListAPI(course_id);
    signInList.value = (await res).data.data;

}
onMounted(() => {
    getSignInLis();
})

</script>

<template>
    <div>
        <span v-if="signInList.length===0"> 暂无签到 </span>
        <el-row v-for=" signIn in signInList" :key="signIn.id" :gutter="10">
            <TaskSignInItem :signInInfo=signIn></TaskSignInItem>
        </el-row>
    </div>
</template>