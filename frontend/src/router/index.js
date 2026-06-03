import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue')
  },
  {
    path: '/books',
    name: 'BookList',
    component: () => import('../views/BookList.vue')
  },
  {
    path: '/books/add',
    name: 'AddBook',
    component: () => import('../views/AddBook.vue')
  },
  {
    path: '/books/edit/:id',
    name: 'EditBook',
    component: () => import('../views/EditBook.vue')
  },
  {
    path: '/borrows',
    name: 'BorrowList',
    component: () => import('../views/BorrowList.vue')
  },
  {
    path: '/borrows/add',
    name: 'AddBorrow',
    component: () => import('../views/AddBorrow.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
