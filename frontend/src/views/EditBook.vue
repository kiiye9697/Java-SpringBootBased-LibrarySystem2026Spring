<template>
  <div class="edit-book-container">
    <el-card>
      <h3>编辑图书</h3>
      <el-form :model="bookForm" :rules="rules" ref="bookFormRef" label-width="100px">
        <el-form-item label="书名" prop="title">
          <el-input v-model="bookForm.title" placeholder="请输入书名" />
        </el-form-item>
        <el-form-item label="作者" prop="author">
          <el-input v-model="bookForm.author" placeholder="请输入作者" />
        </el-form-item>
        <el-form-item label="ISBN">
          <el-input v-model="bookForm.isbn" placeholder="请输入ISBN" />
        </el-form-item>
        <el-form-item label="分类">
          <el-input v-model="bookForm.category" placeholder="请输入分类" />
        </el-form-item>
        <el-form-item label="出版日期" prop="publishDate">
          <el-date-picker 
            v-model="bookForm.publishDate" 
            type="date" 
            placeholder="选择出版日期"
          />
        </el-form-item>
        <el-form-item label="库存数量" prop="stock">
          <el-input-number v-model="bookForm.stock" :min="0" />
        </el-form-item>
        <el-form-item label="简介">
          <el-textarea v-model="bookForm.description" placeholder="请输入图书简介" :rows="3" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">保存</el-button>
          <el-button @click="goBack">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { bookApi } from '../api'

const router = useRouter()
const route = useRoute()

const bookFormRef = ref(null)

const bookForm = reactive({
  id: '',
  title: '',
  author: '',
  isbn: '',
  category: '',
  publishDate: '',
  stock: 1,
  description: ''
})

const rules = {
  title: [
    { required: true, message: '请输入书名', trigger: 'blur' }
  ],
  author: [
    { required: true, message: '请输入作者', trigger: 'blur' }
  ],
  publishDate: [
    { required: true, message: '请选择出版日期', trigger: 'change' }
  ],
  stock: [
    { required: true, message: '请输入库存数量', trigger: 'blur' },
    { type: 'number', min: 0, message: '库存数量不能为负数', trigger: 'blur' }
  ]
}

const loadBook = async () => {
  const id = route.params.id
  try {
    const result = await bookApi.getBookById(id)
    const book = result.data
    bookForm.id = book.id
    bookForm.title = book.title
    bookForm.author = book.author
    bookForm.isbn = book.isbn
    bookForm.category = book.category
    bookForm.publishDate = book.publishDate
    bookForm.stock = book.stock
    bookForm.description = book.description
  } catch (error) {
    console.error('加载图书信息失败:', error)
  }
}

const submitForm = async () => {
  bookFormRef.value.validate((valid) => {
    if (valid) {
      updateBook()
    }
  })
}

const updateBook = async () => {
  try {
    await bookApi.updateBook(bookForm.id, bookForm)
    ElMessage.success('图书更新成功')
    router.push('/books')
  } catch (error) {
    ElMessage.error('更新失败')
  }
}

const goBack = () => {
  router.push('/books')
}

onMounted(() => {
  loadBook()
})
</script>

<style scoped>
.edit-book-container {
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
