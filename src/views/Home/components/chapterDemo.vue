<script setup>
import { ref, watch } from 'vue'
import { ElTable, ElTableColumn, ElButton, ElInput } from 'element-plus'

const tableData = ref([]);
const expandedRows = ref([]);
let nextId = 1;

const addTopChapter = () => {
  const newChapter = {
    id: nextId++,
    name: "新顶级目录 " + tableData.value.length,
    children: [],
    editing: false
  };
  tableData.value.push(newChapter);
};

const addChildrenChapter = (parentIndex) => {
  const newChild = {
    id: nextId++,
    name: "新子目录 " + tableData.value[parentIndex].children.length,
    editing: false
  };
  tableData.value[parentIndex].children.push(newChild);
};

const startEdit = (row) => {
  row.editing = true;
};

const stopEdit = (row) => {
  row.editing = false;
};

const handleExpandChange = (row, expanded) => {
  if (expanded) {
    expandedRows.value.push(row.id);
  } else {
    const index = expandedRows.value.indexOf(row.id);
    if (index !== -1) {
      expandedRows.value.splice(index, 1);
    }
  }
};

// 在数据更新后保持行展开
watch(tableData, () => {
  expandedRows.value = [...expandedRows.value];
}, { deep: true });
</script>


<template>
  <div class="common-layout">
    <el-container>
      <el-aside width="300px">
        <el-button @click="addTopChapter">增加顶级目录</el-button>
        <el-table :data="tableData" style="width: 90%" 
        :row-key="record => record.id" 
        :expanded-row-keys="expandedRows"
        @expand-change="handleExpandChange">

          <el-table-column type="expand">
            <template #default="{ row, $index }">
              <!-- @click.stop 防止事件延DOM树 冒泡 -->
              <el-button @click.stop="addChildrenChapter($index)">增加子目录</el-button>
              <el-table :data="row.children" style="width: 100%">
                <el-table-column prop="name" label="子目录名称">
                  <template #default="{ row }">
                    <span v-if="!row.editing" @dblclick="startEdit(row)">{{ row.name }}</span>
                    <el-input v-else v-model="row.name" @blur="stopEdit(row)" @keyup.enter="stopEdit(row)" />
                  </template>
                </el-table-column>
              </el-table>
            </template>
          </el-table-column>

          <el-table-column prop="name" label="顶级目录名称">
            <template #default="{ row }">
              <span v-if="!row.editing" @dblclick="startEdit(row)">{{ row.name }}</span>
              <el-input v-else v-model="row.name" @blur="stopEdit(row)" @keyup.enter="stopEdit(row)" />
            </template>
          </el-table-column>
          
        </el-table>
      </el-aside>

      <el-main>Main</el-main>
    </el-container>
  </div>
</template>


<style scoped>
/* 可以在这里添加自定义样式 */
</style>
