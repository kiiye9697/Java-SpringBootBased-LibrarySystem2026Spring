<template>
  <div class="add-borrow-container">
    <el-card>
      <h3>借阅图书</h3>
      <el-form :model="borrowForm" :rules="rules" ref="borrowFormRef" label-width="100px">
        <el-form-item label="选择图书" prop="bookId">
          <el-select v-model="borrowForm.bookId" placeholder="请选择图书">
            <el-option 
              v-for="book in availableBooks" 
              :key="book.id" 
              :label="`${book.title} (作者: ${book.author})`" 
              :value="book.id" 
            />
          </el-select>
        </el-form-item>
        <el-form-item label="借阅人" prop="borrowerName">
          <el-input v-model="borrowForm.borrowerName" placeholder="请输入借阅人姓名" />
        </el-form-item>
        <el-form-item label="借阅日期" prop="borrowDate">
          <el-date-picker 
            v-model="borrowForm.borrowDate" 
            type="date" 
            placeholder="选择借阅日期"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">提交</el-button>
          <el-button @click="goBack">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { bookApi, borrowApi } from '../api'

const router = useRouter()

const borrowFormRef = ref(null)
const availableBooks = ref([])

const borrowForm = reactive({
  bookId: '',
  borrowerName: '',
  borrowDate: ''
})

const rules = {
  bookId: [
    { required: true, message: '请选择图书', trigger: 'change' }
  ],
  borrowerName: [
    { required: true, message: '请输入借阅人', trigger: 'blur' }
  ],
  borrowDate: [
    { required: true, message: '请选择借阅日期', trigger: 'change' }
  ]
}

const loadAvailableBooks = async () => {
  try {
    const result = await bookApi.getAvailableBooks()
    availableBooks.value = result.data || []
  } catch (error) {
    console.error('加载可借阅图书失败:', error)
  }
}

const submitForm = async () => {
  borrowFormRef.value.validate((valid) => {
    if (valid) {
      createBorrow()
    }
  })
}

const createBorrow = async () => {
  try {
    await borrowApi.borrowBook(borrowForm)
    ElMessage.success('借阅成功')
    router.push('/borrows')
  } catch (error) {
    ElMessage.error('借阅失败')
  }
}

const goBack = () => {
  router.push('/borrows')
}

onMounted(() => {
  loadAvailableBooks()
})
</script>

<style scoped>
.add-borrow-container {
  max-width: 600px;
  margin: 0 auto;
}

.el-card {
  padding: 20px;
}

.el-card h3 {
  margin-bottom: 20px;
  font-size: 18px;
}
</style>
