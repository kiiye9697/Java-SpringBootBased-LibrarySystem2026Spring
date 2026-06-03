<template>
  <div class="borrow-list-container">
    <div class="toolbar">
      <el-input 
        v-model="searchKeyword" 
        placeholder="搜索借阅人" 
        class="search-input"
        @keyup.enter="searchRecords"
      >
        <template #append>
          <el-button @click="searchRecords">
            <el-icon>Search</el-icon>
          </el-button>
        </template>
      </el-input>
      <el-button type="primary" @click="goToAdd">
        <el-icon>Plus</el-icon>
        借阅图书
      </el-button>
    </div>
    
    <el-table :data="records" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column label="图书名称">
        <template #default="scope">
          {{ scope.row.book?.title || '' }}
        </template>
      </el-table-column>
      <el-table-column prop="borrowerName" label="借阅人" />
      <el-table-column prop="borrowDate" label="借阅日期" />
      <el-table-column prop="returnDate" label="归还日期" />
      <el-table-column prop="returned" label="状态">
        <template #default="scope">
          <el-tag :type="scope.row.returned ? 'success' : 'warning'">
            {{ scope.row.returned ? '已归还' : '借阅中' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button 
            v-if="!scope.row.returned" 
            size="small" 
            type="success" 
            @click="returnBook(scope.row.id)"
          >
            归还
          </el-button>
          <el-button size="small" type="danger" @click="deleteRecord(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-pagination
      :current-page="currentPage"
      :page-size="pageSize"
      :total="total"
      layout="prev, pager, next"
      @current-change="handlePageChange"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessageBox, ElMessage } from 'element-plus'
import { borrowApi } from '../api'

const router = useRouter()
const records = ref([])
const searchKeyword = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const loadRecords = async () => {
  try {
    const result = await borrowApi.getAllRecords()
    records.value = result.data || []
    total.value = records.value.length
  } catch (error) {
    console.error('加载借阅记录失败:', error)
  }
}

const searchRecords = async () => {
  try {
    const result = await borrowApi.searchRecords(searchKeyword.value)
    records.value = result.data || []
    total.value = records.value.length
    currentPage.value = 1
  } catch (error) {
    console.error('搜索借阅记录失败:', error)
  }
}

const goToAdd = () => {
  router.push('/borrows/add')
}

const returnBook = async (id) => {
  ElMessageBox.confirm('确定要归还这本图书吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'info'
  }).then(async () => {
    try {
      await borrowApi.returnBook(id)
      ElMessage.success('归还成功')
      loadRecords()
    } catch (error) {
      ElMessage.error('归还失败')
    }
  }).catch(() => {
    ElMessage.info('已取消归还')
  })
}

const deleteRecord = (id) => {
  ElMessageBox.confirm('确定要删除这条借阅记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await borrowApi.deleteRecord(id)
      ElMessage.success('删除成功')
      loadRecords()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}

const handlePageChange = (page) => {
  currentPage.value = page
}

onMounted(() => {
  loadRecords()
})
</script>

<style scoped>
.borrow-list-container {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
}

.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.search-input {
  width: 300px;
}

.el-table {
  margin-bottom: 20px;
}
</style>
