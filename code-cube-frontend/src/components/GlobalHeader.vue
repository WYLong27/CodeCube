<template>
  <a-layout-header class="header">
    <div class="header-container">
      <!-- 左侧：Logo和标题 -->
      <div class="header-left">
        <RouterLink to="/" class="brand-link">
          <CodeCubeLogo />
          <h1 class="site-title">CodeCube</h1>
        </RouterLink>
      </div>

      <!-- 中间：导航菜单 -->
      <div class="header-center">
        <a-menu
          v-model:selectedKeys="selectedKeys"
          mode="horizontal"
          :items="menuItems"
          @click="handleMenuClick"
          class="center-menu"
        />
      </div>

      <!-- 右侧：用户操作区域 -->
      <div class="header-right">
        <div class="user-login-status">
          <div v-if="loginUserStore.loginUser.id">
            <a-dropdown>
              <a-space class="user-info">
                <a-avatar :src="loginUserStore.loginUser.userAvatar" />
                <span class="username">{{ loginUserStore.loginUser.userName ?? '无名' }}</span>
              </a-space>
              <template #overlay>
                <a-menu>
                  <a-menu-item @click="doLogout">
                    <LogoutOutlined />
                    退出登录
                  </a-menu-item>
                </a-menu>
              </template>
            </a-dropdown>
          </div>
          <div v-else>
            <a-button type="primary" href="/user/login" class="login-btn">登录</a-button>
          </div>
        </div>
      </div>
    </div>
  </a-layout-header>
</template>

<script setup lang="ts">
import { computed, h, ref } from 'vue'
import { useRouter } from 'vue-router'
import { type MenuProps, message } from 'ant-design-vue'
import { useLoginUserStore } from '@/stores/loginUser.ts'
import { userLogout } from '@/api/userController.ts'
import { LogoutOutlined, HomeOutlined } from '@ant-design/icons-vue'
import CodeCubeLogo from './CodeCubeLogo.vue'

const loginUserStore = useLoginUserStore()
const router = useRouter()
// 当前选中菜单
const selectedKeys = ref<string[]>(['/'])
// 监听路由变化，更新当前选中菜单
router.afterEach((to, from, next) => {
  selectedKeys.value = [to.path]
})

// 菜单配置项
const originItems = [
  {
    key: '/',
    icon: () => h(HomeOutlined),
    label: '主页',
    title: '主页',
  },
  {
    key: '/admin/userManage',
    label: '用户管理',
    title: '用户管理',
  },
  {
    key: '/admin/appManage',
    label: '应用管理',
    title: '应用管理',
  },
]

// 过滤菜单项
const filterMenus = (menus = [] as MenuProps['items']) => {
  return menus?.filter((menu) => {
    const menuKey = menu?.key as string
    if (menuKey?.startsWith('/admin')) {
      const loginUser = loginUserStore.loginUser
      if (!loginUser || loginUser.userRole !== 'admin') {
        return false
      }
    }
    return true
  })
}

// 展示在菜单的路由数组
const menuItems = computed<MenuProps['items']>(() => filterMenus(originItems))

// 处理菜单点击
const handleMenuClick: MenuProps['onClick'] = (e) => {
  const key = e.key as string
  selectedKeys.value = [key]
  // 跳转到对应页面
  if (key.startsWith('/')) {
    router.push(key)
  }
}

// 退出登录
const doLogout = async () => {
  const res = await userLogout()
  if (res.data.code === 0) {
    loginUserStore.setLoginUser({
      userName: '未登录',
    })
    message.success('退出登录成功')
    await router.push('/user/login')
  } else {
    message.error('退出登录失败，' + res.data.message)
  }
}
</script>

<style>
/* 全局样式，不使用scoped以确保能覆盖Ant Design样式 */
.header {
  background: rgba(10, 14, 26, 0.95);
  backdrop-filter: blur(20px);
  padding: 0;
  border-bottom: 1px solid rgba(59, 130, 246, 0.3);
  box-shadow: 0 2px 20px rgba(59, 130, 246, 0.2);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.header-container {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 32px;
  height: 64px;
}

.header-left {
  flex: 0 0 auto;
}

.brand-link {
  display: flex;
  align-items: center;
  gap: 12px;
  text-decoration: none;
  transition: all 0.3s;
}

.brand-link:hover {
  transform: translateY(-1px);
}

.site-title {
  margin: 0;
  font-size: 22px;
  font-weight: 800;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 50%, #10b981 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  letter-spacing: -0.5px;
}

.header-center {
  flex: 1;
  display: flex;
  justify-content: center;
  max-width: 600px;
  margin: 0 40px;
}

.center-menu {
  border-bottom: none !important;
  background: transparent;
  flex: 1;
  justify-content: center;
}

/* 清除并重新定义所有菜单项样式 */
.center-menu .ant-menu-item {
  color: #f1f5f9 !important;
}

.center-menu .ant-menu-item *,
.center-menu .ant-menu-item a,
.center-menu .ant-menu-item span,
.center-menu .ant-menu-item a[href],
.center-menu .ant-menu-item a[target='_blank'],
.center-menu .ant-menu-item .ant-menu-title-content {
  color: #f1f5f9 !important;
  text-decoration: none !important;
}

.center-menu .ant-menu-item:hover {
  color: #60a5fa !important;
}

.center-menu .ant-menu-item:hover *,
.center-menu .ant-menu-item:hover a,
.center-menu .ant-menu-item:hover span,
.center-menu .ant-menu-item:hover a[href],
.center-menu .ant-menu-item:hover a[target='_blank'],
.center-menu .ant-menu-item:hover .ant-menu-title-content {
  color: #60a5fa !important;
}

.center-menu .ant-menu-item-selected {
  color: #60a5fa !important;
}

.center-menu .ant-menu-item-selected *,
.center-menu .ant-menu-item-selected a,
.center-menu .ant-menu-item-selected span,
.center-menu .ant-menu-item-selected a[href],
.center-menu .ant-menu-item-selected a[target='_blank'],
.center-menu .ant-menu-item-selected .ant-menu-title-content {
  color: #60a5fa !important;
}

.center-menu .ant-menu-item {
  border-radius: 8px;
  margin: 0 8px;
  transition: all 0.3s;
  color: #f1f5f9 !important;
  font-weight: 500;
}

/* 超强优先级样式覆盖 - 使用多重选择器提高权重 */
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item *,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item a,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item span,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item a[href],
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item a[target='_blank'],
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item,
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item *,
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item a,
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item span {
  color: #f1f5f9 !important;
  text-decoration: none !important;
}

.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item:hover,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item:hover *,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item:hover a,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item:hover span,
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item:hover a[href],
.header.header .center-menu.center-menu .ant-menu-item.ant-menu-item:hover a[target='_blank'],
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item:hover,
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item:hover *,
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item:hover a,
.header.header .ant-menu-horizontal.ant-menu-horizontal .ant-menu-item.ant-menu-item:hover span {
  color: #60a5fa !important;
}

.header.header .center-menu.center-menu .ant-menu-item-selected.ant-menu-item-selected,
.header.header .center-menu.center-menu .ant-menu-item-selected.ant-menu-item-selected *,
.header.header .center-menu.center-menu .ant-menu-item-selected.ant-menu-item-selected a,
.header.header .center-menu.center-menu .ant-menu-item-selected.ant-menu-item-selected span,
.header.header .center-menu.center-menu .ant-menu-item-selected.ant-menu-item-selected a[href],
.header.header
  .center-menu.center-menu
  .ant-menu-item-selected.ant-menu-item-selected
  a[target='_blank'],
.header.header
  .ant-menu-horizontal.ant-menu-horizontal
  .ant-menu-item-selected.ant-menu-item-selected,
.header.header
  .ant-menu-horizontal.ant-menu-horizontal
  .ant-menu-item-selected.ant-menu-item-selected
  *,
.header.header
  .ant-menu-horizontal.ant-menu-horizontal
  .ant-menu-item-selected.ant-menu-item-selected
  a,
.header.header
  .ant-menu-horizontal.ant-menu-horizontal
  .ant-menu-item-selected.ant-menu-item-selected
  span {
  color: #60a5fa !important;
}

.center-menu .ant-menu-item:hover {
  background: transparent !important;
  color: #60a5fa !important;
}

.center-menu .ant-menu-item-selected {
  background: transparent !important;
  color: #60a5fa !important;
  border-radius: 0;
  border-bottom: 2px solid #60a5fa !important;
}

/* 禁用Ant Design默认的选中边框 */
.center-menu .ant-menu-item-selected::after {
  display: none !important;
}

.header-right {
  flex: 0 0 auto;
}

.user-login-status {
  display: flex;
  align-items: center;
}

.user-info {
  cursor: pointer;
  padding: 6px 12px;
  border-radius: 8px;
  transition: all 0.3s;
  background: transparent;
  border: none;
  margin-right: -12px; /* 对齐导航栏边缘 */
}

.user-info:hover {
  background: rgba(255, 255, 255, 0.08);
  transform: translateY(-1px);
  margin-right: -12px; /* 保持对齐 */
}

.username {
  font-weight: 500;
  color: #f1f5f9;
}

.login-btn {
  border-radius: 20px;
  padding: 8px 24px;
  height: auto;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 100%);
  border: none;
  font-weight: 600;
  box-shadow: 0 4px 15px rgba(59, 130, 246, 0.3);
  transition: all 0.3s;
}

.login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(59, 130, 246, 0.4);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .header-container {
    padding: 0 16px;
  }

  .header-center {
    margin: 0 20px;
  }

  .site-title {
    font-size: 18px;
  }
}
</style>

<!-- 额外的全局样式确保覆盖 -->
<style>
/* 终极覆盖方案 */
.ant-layout-header .ant-menu-horizontal .ant-menu-item,
.ant-layout-header .ant-menu-horizontal .ant-menu-item a,
.ant-layout-header .ant-menu-horizontal .ant-menu-item span,
.ant-layout-header .ant-menu-horizontal .ant-menu-item * {
  color: #f1f5f9 !important;
}

.ant-layout-header .ant-menu-horizontal .ant-menu-item:hover,
.ant-layout-header .ant-menu-horizontal .ant-menu-item:hover a,
.ant-layout-header .ant-menu-horizontal .ant-menu-item:hover span,
.ant-layout-header .ant-menu-horizontal .ant-menu-item:hover * {
  color: #60a5fa !important;
}

.ant-layout-header .ant-menu-horizontal .ant-menu-item-selected,
.ant-layout-header .ant-menu-horizontal .ant-menu-item-selected a,
.ant-layout-header .ant-menu-horizontal .ant-menu-item-selected span,
.ant-layout-header .ant-menu-horizontal .ant-menu-item-selected * {
  color: #60a5fa !important;
}

/* 全局禁用Ant Design默认的选中边框 */
.ant-layout-header .ant-menu-horizontal .ant-menu-item-selected::after,
.center-menu .ant-menu-item-selected::after {
  display: none !important;
  border-bottom: none !important;
}

/* 禁用tooltip */
.ant-layout-header .ant-menu-horizontal .ant-menu-item .ant-menu-title-content {
  color: #f1f5f9 !important;
}

.ant-layout-header .ant-menu-horizontal .ant-menu-item:hover .ant-menu-title-content {
  color: #60a5fa !important;
}

.ant-layout-header .ant-menu-horizontal .ant-menu-item-selected .ant-menu-title-content {
  color: #60a5fa !important;
}
</style>
