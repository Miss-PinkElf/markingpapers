<script  setup>
import { onMounted, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router';
import { getStuHasSignInListAPI, getStuNoSignInListAPI } from '@/apis/teacher'
const route = useRoute();
const selectTab = ref('');
const signInStuList = ref([]);
const taskSignInInfo = {
  course_id: route.params.id,
  id:route.params.task_id,
}
const getHasStuList = async () => {
  selectTab.value = 'has';
  const res = getStuHasSignInListAPI(taskSignInInfo);
  signInStuList.value = (await res).data.data;
}
const getNoStuList = async () => {
  selectTab.value = 'hasNo';
  const res = getStuNoSignInListAPI(taskSignInInfo);
  signInStuList.value = (await res).data.data;
}
const noSignIn = () => {
  getNoStuList();
  console.log("NoList",signInStuList.value);
}

const hasSignIn = () => {
  getHasStuList();
  console.log("hasList",signInStuList.value);
}
onMounted(() => {
  getNoStuList();
  console.log("params : ",route.params);
})
</script>
<template>
    <el-button :class="{active:selectTab==='hasNo'}" @click="noSignIn">未签到</el-button>
    <el-button :class="{active:selectTab==='has'}" @click="hasSignIn">已经签到</el-button>
    <br>
    <span v-if="route.params.code!==''">签到码为{{ route.params.code }}</span>
    <el-table ref="tableRef" :data="signInStuList" style="width: 100%">
      <el-table-column prop="person_name" label="Name" width="180" />
      <el-table-column prop="create_time" label="签到时间" />
      <el-table-column>
        <template #default="scope">
          <el-tag v-if="selectTab==='has'">已签</el-tag>
          <el-tag v-else>未签</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </template>
  

  <style>
  .active {
  background-color: blue;
  color: white;

}
</style>