<template>
  <div class="app-container">
    <el-container>
      <el-aside width="200px" class="sidebar">
        <div class="logo">
          <el-icon class="icon" size="32">Library</el-icon>
          <span>图书管理系统</span>
        </div>
        <el-menu :default-active="$route.path" class="menu">
          <el-menu-item index="/">
            <el-icon>Home</el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/books">
            <el-icon>BookOpen</el-icon>
            <span>图书管理</span>
          </el-menu-item>
          <el-menu-item index="/borrows">
            <el-icon>Document</el-icon>
            <span>借阅管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header class="header">
          <span class="title">{{ pageTitle }}</span>
        </el-header>
        <el-main class="main">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()

const pageTitle = computed(() => {
  const titles = {
    '/': '首页',
    '/books': '图书管理',
    '/books/add': '添加图书',
    '/books/edit/:id': '编辑图书',
    '/borrows': '借阅管理',
    '/borrows/add': '借阅图书'
  }
  return titles[route.path] || titles[route.name] || '图书管理系统'
})
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
}

.app-container {
  height: 100vh;
}

.sidebar {
  background-color: #2f4050;
  color: white;
}

.logo {
  padding: 20px;
  text-align: center;
  font-size: 18px;
  font-weight: bold;
  border-bottom: 1px solid #1f2d3d;
}

.logo .icon {
  margin-right: 8px;
}

.menu {
  margin-top: 20px;
}

.header {
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  display: flex;
  align-items: center;
  padding-left: 20px;
}

.header .title {
  font-size: 20px;
  font-weight: bold;
  color: #333;
}

.main {
  padding: 20px;
  background-color: #f3f3f4;
}
</style>
