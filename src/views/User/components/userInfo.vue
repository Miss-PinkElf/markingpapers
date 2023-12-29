<script  setup>
import { useUserStore } from '@/stores/userStore';
import { onMounted, ref } from 'vue'
import {updateUserInfoAPI} from '@/apis/user'
import { ElMessage } from 'element-plus';
const info = ref({

});

onMounted(() => {
  const { userInfo } = useUserStore();
  info.value = userInfo.data;
})
const onSubmit = async () => {

  console.log("personInfo", info.value);
  const { userInfo } = useUserStore();
  userInfo.data = info.value;
  //应该更新一下store中的info
  await updateUserInfoAPI(info.value);
  ElMessage({
    message: '修改成功',
    type: 'success',
  })
}
</script>


<template>
    <el-form :model="info" label-width="120px" >
      <el-form-item label="id">
        <el-input disabled v-model="info.id" style="width: 200px;" />
      </el-form-item>

      <el-form-item label="昵称">
        <el-input v-model="info.name" />
      </el-form-item>  

      <el-form-item label="真是姓名">
        <el-input v-model="info.realName" />
      </el-form-item> 
      
      <el-form-item label="邮箱">
        <el-input disabled v-model="info.email" />
      </el-form-item>

      <el-form-item label="个性签名">
        <el-input type="textarea" v-model="info.slogan" style="width: 300px;"/>
      </el-form-item>
     
      <el-form-item>
        <el-button type="primary" @click="onSubmit">保存</el-button>
        <el-button>Cancel</el-button>
      </el-form-item>
    </el-form>
  </template>
  
 
  <style>
  .el-input{
    width: 200px;
  }
</style>