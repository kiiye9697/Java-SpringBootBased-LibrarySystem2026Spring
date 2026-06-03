<template>
  <div class="home-container">
    <el-card class="welcome-card">
      <div class="welcome-content">
        <el-icon class="welcome-icon" size="64">Library</el-icon>
        <h1>欢迎使用图书管理系统</h1>
        <p>管理您的图书资源，轻松追踪借阅记录</p>
      </div>
    </el-card>
    
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card class="stat-card">
          <div class="stat-icon book-icon">
            <el-icon size="32">BookOpen</el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ bookCount }}</div>
            <div class="stat-label">图书总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="stat-card">
          <div class="stat-icon borrow-icon">
            <el-icon size="32">Document</el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ borrowCount }}</div>
            <div class="stat-label">借阅记录</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-card class="quick-actions">
      <h3>快捷操作</h3>
      <el-row :gutter="10">
        <el-col :span="8">
          <el-button type="primary" class="action-btn" @click="goTo('/books')">
            <el-icon>Plus</el-icon>
            添加图书
          </el-button>
        </el-col>
        <el-col :span="8">
          <el-button type="success" class="action-btn" @click="goTo('/borrows/add')">
            <el-icon>Edit</el-icon>
            借阅图书
          </el-button>
        </el-col>
        <el-col :span="8">
          <el-button type="info" class="action-btn" @click="goTo('/borrows')">
            <el-icon>List</el-icon>
            借阅记录
          </el-button>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { bookApi, borrowApi } from '../api'

const router = useRouter()
const bookCount = ref(0)
const borrowCount = ref(0)

const goTo = (path) => {
  router.push(path)
}

const loadStats = async () => {
  try {
    const books = await bookApi.getAllBooks()
    bookCount.value = books.data?.length || 0
    
    const borrows = await borrowApi.getAllRecords()
    borrowCount.value = borrows.data?.length || 0
  } catch (error) {
    console.error('加载统计数据失败:', error)
  }
}

onMounted(() => {
  loadStats()
})
</script>

<style scoped>
.home-container {
  max-width: 900px;
  margin: 0 auto;
}

.welcome-card {
  text-align: center;
  margin-bottom: 20px;
  padding: 40px;
}

.welcome-content {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.welcome-icon {
  color: #409eff;
  margin-bottom: 16px;
}

.welcome-content h1 {
  font-size: 28px;
  margin-bottom: 8px;
}

.welcome-content p {
  color: #999;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.book-icon {
  background-color: #e6f7ff;
  color: #1890ff;
}

.borrow-icon {
  background-color: #f6ffed;
  color: #52c41a;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
}

.stat-label {
  color: #999;
  font-size: 14px;
}

.quick-actions {
  margin-top: 20px;
}

.quick-actions h3 {
  margin-bottom: 16px;
  font-size: 16px;
}

.action-btn {
  width: 100%;
  padding: 12px;
}
</style>
