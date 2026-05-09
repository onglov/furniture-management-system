<template>
  <div class="furniture-manager">
    <div class="toolbar">
      <el-button type="primary" @click="openCreateDialog">添加家具</el-button>
      <el-input
        v-model="searchKeyword"
        clearable
        placeholder="搜索家具名称或描述"
        class="search-input"
        @clear="fetchFurnitureList"
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button @click="handleSearch">搜索</el-button>
        </template>
      </el-input>
    </div>

    <el-table v-loading="loading" :data="furnitureList" border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="productName" label="名称" min-width="160" />
      <el-table-column prop="productCode" label="编码" width="140" />
      <el-table-column prop="categoryName" label="类别" width="120" />
      <el-table-column prop="description" label="描述" min-width="220" show-overflow-tooltip />
      <el-table-column prop="price" label="价格" width="120" :formatter="priceFormatter" />
      <el-table-column prop="stock" label="库存" width="100" />
      <el-table-column prop="salesVolume" label="销量" width="100" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="180" :formatter="dateFormatter" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="editFurniture(row)">编辑</el-button>
          <el-button type="danger" size="small" @click="deleteFurniture(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="640px" @close="resetForm">
      <el-form :model="form" label-width="96px">
        <div class="form-row">
          <el-form-item label="名称" required>
            <el-input v-model="form.productName" placeholder="请输入家具名称" />
          </el-form-item>
          <el-form-item label="类别" required>
            <el-select v-model="form.categoryId" placeholder="请选择类别" @change="syncCategoryName">
              <el-option
                v-for="category in categories"
                :key="category.id"
                :label="category.name"
                :value="category.id"
              />
            </el-select>
          </el-form-item>
        </div>

        <div class="form-row">
          <el-form-item label="编码">
            <el-input v-model="form.productCode" placeholder="留空自动生成" />
          </el-form-item>
          <el-form-item label="状态">
            <el-select v-model="form.status">
              <el-option label="上架" :value="1" />
              <el-option label="下架" :value="0" />
            </el-select>
          </el-form-item>
        </div>

        <div class="form-row">
          <el-form-item label="价格" required>
            <el-input-number v-model="form.price" :min="0" :precision="2" controls-position="right" />
          </el-form-item>
          <el-form-item label="库存" required>
            <el-input-number v-model="form.stock" :min="0" :step="1" controls-position="right" />
          </el-form-item>
        </div>

        <div class="form-row">
          <el-form-item label="材质">
            <el-input v-model="form.material" placeholder="如：实木、皮质、布艺" />
          </el-form-item>
          <el-form-item label="颜色">
            <el-input v-model="form.color" placeholder="如：原木色、米白色" />
          </el-form-item>
        </div>

        <el-form-item label="尺寸">
          <el-input v-model="form.size" placeholder="如：1800*800*760mm" />
        </el-form-item>

        <el-form-item label="图片地址">
          <el-input v-model="form.imageUrl" placeholder="可选，填写图片 URL" />
        </el-form-item>

        <el-form-item label="描述">
          <el-input v-model="form.description" type="textarea" :rows="4" placeholder="请输入描述" />
        </el-form-item>

        <el-form-item>
          <el-button type="info" @click="generateDescription">AI 生成描述</el-button>
          <el-button @click="clearDescription">清除描述</el-button>
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="saveFurniture">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const categories = [
  { id: 1, name: '沙发' },
  { id: 2, name: '床' },
  { id: 3, name: '桌子' },
  { id: 4, name: '椅子' },
  { id: 5, name: '柜子' },
  { id: 6, name: '其他' }
]

const furnitureList = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('添加家具')
const searchKeyword = ref('')
const isEditing = ref(false)
const loading = ref(false)
const saving = ref(false)

const emptyForm = () => ({
  id: null,
  productName: '',
  productCode: '',
  categoryId: 1,
  categoryName: '沙发',
  price: 0,
  stock: 0,
  description: '',
  imageUrl: '',
  status: 1,
  salesVolume: 0,
  material: '',
  color: '',
  size: ''
})

const form = ref(emptyForm())

const priceFormatter = (row, column, cellValue) => {
  const value = Number(cellValue || 0)
  return `¥${value.toFixed(2)}`
}

const dateFormatter = (row, column, cellValue) => {
  if (!cellValue) return '-'
  return new Date(Number(cellValue)).toLocaleString()
}

const syncCategoryName = () => {
  const category = categories.find((item) => item.id === form.value.categoryId)
  form.value.categoryName = category?.name || '其他'
}

const fetchFurnitureList = async () => {
  loading.value = true
  try {
    const response = await axios.get('/api/furniture')
    furnitureList.value = response.data
  } catch (error) {
    ElMessage.error('获取家具列表失败')
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleSearch = async () => {
  if (!searchKeyword.value.trim()) {
    await fetchFurnitureList()
    return
  }

  loading.value = true
  try {
    const response = await axios.get('/api/furniture/search', {
      params: { keyword: searchKeyword.value.trim() }
    })
    furnitureList.value = response.data
  } catch (error) {
    ElMessage.error('搜索失败')
    console.error(error)
  } finally {
    loading.value = false
  }
}

const openCreateDialog = () => {
  resetForm()
  dialogVisible.value = true
}

const saveFurniture = async () => {
  if (!form.value.productName.trim()) {
    ElMessage.warning('请输入家具名称')
    return
  }

  syncCategoryName()
  saving.value = true
  try {
    if (isEditing.value) {
      await axios.put(`/api/furniture/${form.value.id}`, form.value)
      ElMessage.success('家具更新成功')
    } else {
      await axios.post('/api/furniture', form.value)
      ElMessage.success('家具添加成功')
    }
    dialogVisible.value = false
    await fetchFurnitureList()
  } catch (error) {
    ElMessage.error(isEditing.value ? '家具更新失败' : '家具添加失败')
    console.error(error)
  } finally {
    saving.value = false
  }
}

const editFurniture = (row) => {
  isEditing.value = true
  dialogTitle.value = '编辑家具'
  form.value = {
    ...emptyForm(),
    ...row,
    material: row.material || '',
    color: row.color || '',
    size: row.size || ''
  }
  syncCategoryName()
  dialogVisible.value = true
}

const deleteFurniture = async (id) => {
  try {
    await ElMessageBox.confirm('确认删除这条家具记录吗？', '删除确认', {
      confirmButtonText: '删除',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await axios.delete(`/api/furniture/${id}`)
    ElMessage.success('家具删除成功')
    await fetchFurnitureList()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('家具删除失败')
      console.error(error)
    }
  }
}

const generateDescription = async () => {
  syncCategoryName()
  try {
    const response = await axios.post('/api/ai/generate-description', form.value)
    form.value.description = response.data
    ElMessage.success('描述生成成功')
  } catch (error) {
    ElMessage.error('描述生成失败')
    console.error(error)
  }
}

const clearDescription = () => {
  form.value.description = ''
}

const resetForm = () => {
  isEditing.value = false
  dialogTitle.value = '添加家具'
  form.value = emptyForm()
}

onMounted(fetchFurnitureList)
</script>

<style scoped>
.furniture-manager {
  width: 100%;
}

.toolbar {
  display: flex;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 16px;
}

.search-input {
  width: min(420px, 100%);
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}

:deep(.el-input-number) {
  width: 100%;
}

@media (max-width: 720px) {
  .toolbar,
  .form-row {
    grid-template-columns: 1fr;
    flex-direction: column;
  }
}
</style>
