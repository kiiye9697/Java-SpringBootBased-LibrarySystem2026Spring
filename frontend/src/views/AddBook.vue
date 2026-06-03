<template>
  <div class="add-book-container">
    <el-card>
      <h3>添加图书</h3>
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
          <el-input-number v-model="bookForm.stock" :min="1" />
        </el-form-item>
        <el-form-item label="简介">
          <el-textarea v-model="bookForm.description" placeholder="请输入图书简介" :rows="3" />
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
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { bookApi } from '../api'

const router = useRouter()

const bookFormRef = ref(null)

const bookForm = reactive({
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
    { type: 'number', min: 1, message: '库存数量至少为1', trigger: 'blur' }
  ]
}

const submitForm = async () => {
  bookFormRef.value.validate((valid) => {
    if (valid) {
      createBook()
    }
  })
}

const createBook = async () => {
  try {
    await bookApi.createBook(bookForm)
    ElMessage.success('图书添加成功')
    router.push('/books')
  } catch (error) {
    ElMessage.error('添加失败')
  }
}

const goBack = () => {
  router.push('/books')
}
</script>

<style scoped>
.add-book-container {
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
