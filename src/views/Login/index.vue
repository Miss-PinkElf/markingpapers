<script setup>
import { onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';
import { useUserStore } from '@/stores/userStore';
import { ElMessage } from 'element-plus';
const PersonInfo = ref({
  id: '',
  password: ''
})
const rules = {
  id: [
    { required: true, message: 'id不为空', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '密码不为空', trigger: 'blur' }
  ]
}
const router = useRouter();
const personForm = ref(null);
const onSubmit = async () => {
  personForm.value.validate(async (valid) => {
    if (valid) {
      const UserStore = useUserStore();
      const res = await UserStore.getUserInfoLogin(PersonInfo.value);
      console.log("res : ", res);
      if (res.data.code === 1) {
        router.replace({ path: '/home' })
        ElMessage({
          message: '登录成功',
          type: 'success',
        })
      }
      else {
        ElMessage({
          message: '用户名或密码错误',
          type: 'warning',
        })
      }
    }
  })
}
onMounted(() => {
  const { userInfo } = useUserStore();
  userInfo.data = {};
})

</script>

<template>
  <el-form :model="PersonInfo" label-width="120px" :rules="rules" ref="personForm">
    <el-form-item label="id" prop="id">
      <el-input v-model="PersonInfo.id" style="width: 200px;" />
    </el-form-item>

    <el-form-item label="密码" prop="password">

      <el-input v-model="PersonInfo.password" style="width:200px;" />
    </el-form-item>

    <el-form-item>
      <el-button type="primary" @click="onSubmit()">登录</el-button>
      <el-button type="primary" @click="router.replace({ path: '/sign' })">注册</el-button>
    </el-form-item>
  </el-form>
</template>
