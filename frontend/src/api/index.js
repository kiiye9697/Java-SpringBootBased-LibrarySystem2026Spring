import axios from 'axios'

const API_BASE_URL = '/api'

const axiosInstance = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000
})

axiosInstance.interceptors.response.use(
  response => response.data,
  error => {
    console.error('API Error:', error)
    throw error
  }
)

export const bookApi = {
  getAllBooks: () => axiosInstance.get('/books'),
  getBookById: (id) => axiosInstance.get(`/books/${id}`),
  searchBooks: (keyword) => axiosInstance.get(`/books/search?keyword=${keyword}`),
  getAvailableBooks: () => axiosInstance.get('/books/available'),
  createBook: (book) => axiosInstance.post('/books', book),
  updateBook: (id, book) => axiosInstance.put(`/books/${id}`, book),
  deleteBook: (id) => axiosInstance.delete(`/books/${id}`)
}

export const borrowApi = {
  getAllRecords: () => axiosInstance.get('/borrows'),
  getRecordById: (id) => axiosInstance.get(`/borrows/${id}`),
  getBorrowingRecords: () => axiosInstance.get('/borrows/borrowing'),
  searchRecords: (keyword) => axiosInstance.get(`/borrows/search?keyword=${keyword}`),
  borrowBook: (record) => axiosInstance.post('/borrows', record),
  returnBook: (id) => axiosInstance.put(`/borrows/${id}/return`),
  deleteRecord: (id) => axiosInstance.delete(`/borrows/${id}`)
}
