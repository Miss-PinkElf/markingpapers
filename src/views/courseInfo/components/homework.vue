<script setup>

defineProps({
  courseHomework: {
    type: Object,
    default:()=>{}//默认值用 工厂函数返回
  }
})

</script>


    <template> 
<RouterLink to="">
  <div class="common-layout">
    <el-container>
      <el-aside style="height: 60px; width: 60px; margin-left: 15px; margin-top: 15px;">
        <img src="/public/homeworkImage.png">
      </el-aside>
      <el-container style=" width: 700px; margin-top: 17px; margin-bottom: 15px;">
        <el-header style="height: 40px;">{{courseHomework.title}}</el-header>
        <el-main></el-main>
      </el-container>
    </el-container>
  </div>
</RouterLink>
</template>
