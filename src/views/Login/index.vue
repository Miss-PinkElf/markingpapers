<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';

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
      const res = await UserStore.getUserInfo({ account: PersonInfo.value.id, password: PersonInfo.value.password });
      console.log("res : ", res);
      if (res.code === 1) {
        if (res.data.status === 0)
          router.replace({ path: '/stu' })
        else
          router.replace({ path: '/teacher' })
      }

    }
  })
}

</script>

<template>
  <el-form :model="PersonInfo" label-width="120px" :rules="rules" ref="personForm">
    <el-form-item label="id" prop="id">
      <el-input v-model="PersonInfo.id" />
    </el-form-item>

    <el-form-item label="密码" prop="password">

      <el-input v-model="PersonInfo.password" />
    </el-form-item>

    <el-form-item>
      <el-button type="primary" @click="onSubmit()">登录</el-button>
      <el-button type="primary" @click="router.replace({path:'/sign'})">注册</el-button>
    </el-form-item>
  </el-form>
</template>