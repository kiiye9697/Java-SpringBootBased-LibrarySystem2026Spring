<template>
  <div class="book-list-container">
    <div class="toolbar">
      <el-input 
        v-model="searchKeyword" 
        placeholder="搜索图书" 
        class="search-input"
        @keyup.enter="searchBooks"
      >
        <template #append>
          <el-button @click="searchBooks">
            <el-icon>Search</el-icon>
          </el-button>
        </template>
      </el-input>
      <el-button type="primary" @click="goToAdd">
        <el-icon>Plus</el-icon>
        添加图书
      </el-button>
    </div>
    
    <el-table :data="books" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="title" label="书名" />
      <el-table-column prop="author" label="作者" />
      <el-table-column prop="isbn" label="ISBN" />
      <el-table-column prop="category" label="分类" />
      <el-table-column prop="stock" label="库存" />
      <el-table-column prop="publishDate" label="出版日期" />
      <el-table-column prop="available" label="状态">
        <template #default="scope">
          <el-tag :type="scope.row.available ? 'success' : 'warning'">
            {{ scope.row.available ? '可借阅' : '已借出' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button size="small" @click="editBook(scope.row.id)">编辑</el-button>
          <el-button size="small" type="danger" @click="deleteBook(scope.row.id)">删除</el-button>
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
import { bookApi } from '../api'

const router = useRouter()
const books = ref([])
const searchKeyword = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const loadBooks = async () => {
  try {
    const result = await bookApi.getAllBooks()
    books.value = result.data || []
    total.value = books.value.length
  } catch (error) {
    console.error('加载图书列表失败:', error)
  }
}

const searchBooks = async () => {
  try {
    const result = await bookApi.searchBooks(searchKeyword.value)
    books.value = result.data || []
    total.value = books.value.length
    currentPage.value = 1
  } catch (error) {
    console.error('搜索图书失败:', error)
  }
}

const goToAdd = () => {
  router.push('/books/add')
}

const editBook = (id) => {
  router.push(`/books/edit/${id}`)
}

const deleteBook = (id) => {
  ElMessageBox.confirm('确定要删除这本图书吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await bookApi.deleteBook(id)
      ElMessage.success('删除成功')
      loadBooks()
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
  loadBooks()
})
</script>

<style scoped>
.book-list-container {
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
