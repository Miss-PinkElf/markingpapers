<script  setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/userStore';
import { changeFaceImageAPI } from '@/apis/user';
import { useRouter } from 'vue-router';
const { userInfo } = useUserStore();
const router = useRouter();
const imageUrl = ref('')
const fileList = ref([]);
const header = {
    token: userInfo.data.token
}

const handleAvatarSuccess = (response,uploadFile) => {
    console.log("FaceImage resp",response);
    imageUrl.value = response.data;
    console.log("imageUrl : ",imageUrl.value);
}
const beforeAvatarUpload = (rawFile) => {

    console.log("header : ",header);
 /*  if (rawFile.type !== 'image/jpeg' || rawFile.type !== 'image/png') {
    ElMessage.error('头像必须是  JPG/PNG 格式!')
    return false
  } else if (rawFile.size / 1024 / 1024 > 20) {
    ElMessage.error('头像大小 小于20MB!')
    return false
  }
  return true */
}
const submitUpload = async () => {

  const person = {
    id: userInfo.data.id,
    imgSrc:imageUrl.value
  }
  const res = await changeFaceImageAPI(person);
  console.log(" useUserStore.userInfo.data  :", useUserStore.userInfo);
  const { changeFaceImage } = useUserStore();
  changeFaceImage(imageUrl.value);
  
  ElMessage({
    message: '上传成功',
    type:'success'
  })
  router.replace({ path: '/info' });

}
const changeFile = () => {
  console.log("fileList : ",fileList.value);
}
</script>

<template>
    <el-upload
      class="avatar-uploader"
      action="http://localhost:8080/upload/file"
      :show-file-list="false"
      :on-success="handleAvatarSuccess"
      :headers="header"
      :before-upload="beforeAvatarUpload"
      v-model:file-list="fileList"
      :on-change="changeFile"
    >
    <el-avatar v-if="imageUrl" :size="230" :src="imageUrl" />
      <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>

      
    </el-upload>
    <br>
    <el-button :disabled="fileList.length === 0"  type="success" @click="submitUpload">
               保存
      </el-button>
    

  </template>
  

  
  <style scoped>
  .avatar-uploader .avatar {
    width: 178px;
    height: 178px;
    display: block;
  }
  </style>
  
  <style>
  .avatar-uploader .el-upload {
    border: 1px dashed var(--el-border-color);
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    transition: var(--el-transition-duration-fast);
  }
  
  .avatar-uploader .el-upload:hover {
    border-color: var(--el-color-primary);
  }
  
  .el-icon.avatar-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 178px;
    height: 178px;
    text-align: center;
  }
  </style>
  