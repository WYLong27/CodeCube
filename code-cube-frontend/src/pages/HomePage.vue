<script setup lang="ts">
import { ref, reactive, onMounted, nextTick } from 'vue'
import { useRouter } from 'vue-router'
import { message } from 'ant-design-vue'
import { useLoginUserStore } from '@/stores/loginUser'
import { addApp, listMyAppVoByPage, listGoodAppVoByPage } from '@/api/appController'
import { getDeployUrl } from '@/config/env'
import AppCard from '@/components/AppCard.vue'

const router = useRouter()
const loginUserStore = useLoginUserStore()

// 用户提示词
const userPrompt = ref('')
const creating = ref(false)

// 背景效果元素的ref
const matrixContainerRef = ref<HTMLElement>()
const cubesContainerRef = ref<HTMLElement>()

// 我的应用数据
const myApps = ref<API.AppVO[]>([])
const myAppsPage = reactive({
  current: 1,
  pageSize: 6,
  total: 0,
})

// 精选应用数据
const featuredApps = ref<API.AppVO[]>([])
const featuredAppsPage = reactive({
  current: 1,
  pageSize: 6,
  total: 0,
})

// 设置提示词
const setPrompt = (prompt: string) => {
  userPrompt.value = prompt
}

// 优化提示词功能已移除

// 创建应用
const createApp = async () => {
  if (!userPrompt.value.trim()) {
    message.warning('请输入应用描述')
    return
  }

  if (!loginUserStore.loginUser.id) {
    message.warning('请先登录')
    await router.push('/user/login')
    return
  }

  creating.value = true
  try {
    const res = await addApp({
      initPrompt: userPrompt.value.trim(),
    })

    if (res.data.code === 0 && res.data.data) {
      message.success('应用创建成功')
      // 跳转到对话页面，确保ID是字符串类型
      const appId = String(res.data.data)
      await router.push(`/app/chat/${appId}`)
    } else {
      message.error('创建失败：' + res.data.message)
    }
  } catch (error) {
    console.error('创建应用失败：', error)
    message.error('创建失败，请重试')
  } finally {
    creating.value = false
  }
}

// 加载我的应用
const loadMyApps = async () => {
  if (!loginUserStore.loginUser.id) {
    return
  }

  try {
    const res = await listMyAppVoByPage({
      pageNum: myAppsPage.current,
      pageSize: myAppsPage.pageSize,
      sortField: 'createTime',
      sortOrder: 'desc',
    })

    if (res.data.code === 0 && res.data.data) {
      myApps.value = res.data.data.records || []
      myAppsPage.total = res.data.data.totalRow || 0
    }
  } catch (error) {
    console.error('加载我的应用失败：', error)
  }
}

// 加载精选应用
const loadFeaturedApps = async () => {
  try {
    const res = await listGoodAppVoByPage({
      pageNum: featuredAppsPage.current,
      pageSize: featuredAppsPage.pageSize,
      sortField: 'createTime',
      sortOrder: 'desc',
    })

    if (res.data.code === 0 && res.data.data) {
      featuredApps.value = res.data.data.records || []
      featuredAppsPage.total = res.data.data.totalRow || 0
    }
  } catch (error) {
    console.error('加载精选应用失败：', error)
  }
}

// 查看对话
const viewChat = (appId: string | number | undefined) => {
  if (appId) {
    router.push(`/app/chat/${appId}?view=1`)
  }
}

// 查看作品
const viewWork = (app: API.AppVO) => {
  if (app.deployKey) {
    const url = getDeployUrl(app.deployKey)
    window.open(url, '_blank')
  }
}

// 格式化时间函数已移除，不再需要显示创建时间

// 页面加载时获取数据
onMounted(() => {
  loadMyApps()
  loadFeaturedApps()

  // 鼠标跟随光效
  const handleMouseMove = (e: MouseEvent) => {
    const { clientX, clientY } = e
    const { innerWidth, innerHeight } = window
    const x = (clientX / innerWidth) * 100
    const y = (clientY / innerHeight) * 100

    document.documentElement.style.setProperty('--mouse-x', `${x}%`)
    document.documentElement.style.setProperty('--mouse-y', `${y}%`)
  }

  // 创建代码矩阵雨
  const createMatrixRain = () => {
    const matrixContainer = matrixContainerRef.value
    if (!matrixContainer) {
      console.log('Matrix container not found')
      return
    }
    console.log('Creating matrix rain...')

    // 清空容器
    matrixContainer.innerHTML = ''

    const codeChars = [
      '0',
      '1',
      '{',
      '}',
      '<',
      '>',
      '/',
      '\\',
      '(',
      ')',
      '[',
      ']',
      ';',
      ':',
      '=',
      '+',
      '-',
      '*',
      '%',
      '&',
      '|',
      '^',
      '~',
      '?',
      '!',
      '@',
      '#',
      '$',
    ]

    for (let i = 0; i < 30; i++) {
      const column = document.createElement('div')
      column.className = 'matrix-column'
      column.style.cssText = `
        position: absolute;
        left: ${Math.random() * 100}%;
        top: -100%;
        font-family: 'Fira Code', monospace;
        font-size: 16px;
        color: #10b981;
        animation: matrixFall ${Math.random() * 8 + 4}s linear infinite;
        animation-delay: ${Math.random() * 3}s;
        text-shadow: 0 0 10px #10b981;
        white-space: pre;
        line-height: 1.2;
      `

      let text = ''
      for (let j = 0; j < 15; j++) {
        text += codeChars[Math.floor(Math.random() * codeChars.length)] + '\n'
      }
      column.textContent = text

      matrixContainer.appendChild(column)
    }
  }

  // 创建浮动立方体
  const createFloatingCubes = () => {
    const cubesContainer = cubesContainerRef.value
    if (!cubesContainer) {
      console.log('Cubes container not found')
      return
    }
    console.log('Creating floating cubes...')

    // 清空容器
    cubesContainer.innerHTML = ''

    for (let i = 0; i < 15; i++) {
      const cube = document.createElement('div')
      cube.className = 'floating-cube'
      cube.style.cssText = `
        position: absolute;
        left: ${Math.random() * 100}%;
        bottom: -50px;
        width: 30px;
        height: 30px;
        background: linear-gradient(135deg, rgba(59, 130, 246, 0.8) 0%, rgba(139, 92, 246, 0.8) 100%);
        border: 2px solid rgba(59, 130, 246, 0.9);
        border-radius: 6px;
        transform-style: preserve-3d;
        animation: floatCube ${Math.random() * 12 + 8}s linear infinite;
        animation-delay: ${Math.random() * 8}s;
        box-shadow: 0 0 20px rgba(59, 130, 246, 0.6);
      `

      cubesContainer.appendChild(cube)
    }
  }

  document.addEventListener('mousemove', handleMouseMove)

  // 使用nextTick确保DOM已渲染
  nextTick(() => {
    console.log('DOM ready, creating effects...')
    console.log('Matrix container:', matrixContainerRef.value)
    console.log('Cubes container:', cubesContainerRef.value)
    setTimeout(() => {
      createMatrixRain()
      createFloatingCubes()
    }, 500) // 增加更长延迟确保元素完全渲染
  })

  // 清理事件监听器
  return () => {
    document.removeEventListener('mousemove', handleMouseMove)
  }
})
</script>

<template>
  <div id="homePage">
    <!-- 代码矩阵雨 -->
    <div class="code-matrix" ref="matrixContainerRef"></div>

    <!-- 浮动立方体 -->
    <div class="floating-cubes" ref="cubesContainerRef"></div>

    <!-- 鼠标跟随光效 -->
    <div class="mouse-glow"></div>

    <div class="container">
      <!-- 网站标题和描述 -->
      <div class="hero-section">
        <h1 class="hero-title">CodeCube</h1>
        <p class="hero-subtitle">扭转思路，即刻生成</p>
        <p class="hero-description">化繁为简，应用的诞生从未如此简单</p>
      </div>

      <!-- 用户提示词输入框 -->
      <div class="input-section">
        <a-textarea
          v-model:value="userPrompt"
          placeholder="帮我创建个人博客网站"
          :rows="4"
          :maxlength="1000"
          class="prompt-input"
        />
        <div class="input-actions">
          <a-button type="primary" size="large" @click="createApp" :loading="creating">
            <template #icon>
              <span>↑</span>
            </template>
          </a-button>
        </div>
      </div>

      <!-- 快捷按钮 -->
      <div class="quick-actions">
        <a-button
          type="default"
          @click="
            setPrompt(
              '创建一个现代化的个人博客网站，包含文章列表、详情页、分类标签、搜索功能、评论系统和个人简介页面。采用简洁的设计风格，支持响应式布局，文章支持Markdown格式，首页展示最新文章和热门推荐。',
            )
          "
          >个人博客网站</a-button
        >
        <a-button
          type="default"
          @click="
            setPrompt(
              '设计一个专业的企业官网，包含公司介绍、产品服务展示、新闻资讯、联系我们等页面。采用商务风格的设计，包含轮播图、产品展示卡片、团队介绍、客户案例展示，支持多语言切换和在线客服功能。',
            )
          "
          >企业官网</a-button
        >
        <a-button
          type="default"
          @click="
            setPrompt(
              '构建一个功能完整的在线商城，包含商品展示、购物车、用户注册登录、订单管理、支付结算等功能。设计现代化的商品卡片布局，支持商品搜索筛选、用户评价、优惠券系统和会员积分功能。',
            )
          "
          >在线商城</a-button
        >
        <a-button
          type="default"
          @click="
            setPrompt(
              '制作一个精美的作品展示网站，适合设计师、摄影师、艺术家等创作者。包含作品画廊、项目详情页、个人简历、联系方式等模块。采用瀑布流或网格布局展示作品，支持图片放大预览和作品分类筛选。',
            )
          "
          >作品展示网站</a-button
        >
      </div>

      <!-- 我的作品 -->
      <div class="section content-section">
        <h2 class="section-title">我的作品</h2>
        <div class="app-grid">
          <AppCard
            v-for="app in myApps"
            :key="app.id"
            :app="app"
            @view-chat="viewChat"
            @view-work="viewWork"
          />
        </div>
        <div class="pagination-wrapper">
          <a-pagination
            v-model:current="myAppsPage.current"
            v-model:page-size="myAppsPage.pageSize"
            :total="myAppsPage.total"
            :show-size-changer="false"
            :show-total="(total: number) => `共 ${total} 个应用`"
            @change="loadMyApps"
          />
        </div>
      </div>

      <!-- 精选案例 -->
      <div class="section content-section">
        <h2 class="section-title">精选案例</h2>
        <div class="featured-grid">
          <AppCard
            v-for="app in featuredApps"
            :key="app.id"
            :app="app"
            :featured="true"
            @view-chat="viewChat"
            @view-work="viewWork"
          />
        </div>
        <div class="pagination-wrapper">
          <a-pagination
            v-model:current="featuredAppsPage.current"
            v-model:page-size="featuredAppsPage.pageSize"
            :total="featuredAppsPage.total"
            :show-size-changer="false"
            :show-total="(total: number) => `共 ${total} 个案例`"
            @change="loadFeaturedApps"
          />
        </div>
      </div>

      <!-- 为什么选择 CodeCube -->
      <div class="section features-section content-section">
        <h2 class="section-title">为什么选择 CodeCube？</h2>
        <div class="features-grid">
          <div class="feature-card">
            <div class="feature-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path
                  d="M13 2L3 14h9l-1 8 10-12h-9l1-8z"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
              </svg>
            </div>
            <h3 class="feature-title">快速生成</h3>
            <p class="feature-description">
              几分钟内生成完整的AI应用，告别繁琐的开发流程，让创意瞬间变为现实。
            </p>
          </div>

          <div class="feature-card">
            <div class="feature-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path
                  d="M9 12l2 2 4-4"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
                <path
                  d="M21 12c-1 0-3-1-3-3s2-3 3-3 3 1 3 3-2 3-3 3"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
                <path
                  d="M3 12c1 0 3-1 3-3s-2-3-3-3-3 1-3 3 2 3 3 3"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
                <path
                  d="M12 3c0 1-1 3-3 3s-3-2-3-3 1-3 3-3 3 2 3 3"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
                <path
                  d="M12 21c0-1-1-3-3-3s-3 2-3 3 1 3 3 3 3-2 3-3"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
              </svg>
            </div>
            <h3 class="feature-title">精准智能</h3>
            <p class="feature-description">
              基于先进AI算法，深度理解用户需求，提供精准的应用生成服务。
            </p>
          </div>

          <div class="feature-card">
            <div class="feature-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path
                  d="M12 3a6.364 6.364 0 0 0 9 9 9 9 0 1 1-9-9Z"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
                <path
                  d="M19 3v4"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
                <path
                  d="M21 5h-4"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
              </svg>
            </div>
            <h3 class="feature-title">易于定制</h3>
            <p class="feature-description">
              灵活的配置选项和模块化设计，满足不同场景的个性化需求。
            </p>
          </div>

          <div class="feature-card">
            <div class="feature-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path
                  d="M21.5 2v6h-6M21.34 15.57a10 10 0 1 1-.57-8.38"
                  stroke="currentColor"
                  stroke-width="2"
                  stroke-linecap="round"
                  stroke-linejoin="round"
                />
              </svg>
            </div>
            <h3 class="feature-title">持续优化</h3>
            <p class="feature-description">
              不断更新迭代，融入最新技术趋势，保持行业技术领先地位。
            </p>
          </div>
        </div>
      </div>

      <!-- 技术优势 -->
      <div class="section tech-section content-section">
        <h2 class="section-title">技术优势</h2>
        <div class="tech-grid">
          <div class="tech-item">
            <div class="tech-number">01</div>
            <div class="tech-content">
              <h4>AI驱动架构</h4>
              <p>采用最新的大语言模型技术，智能理解需求并生成高质量代码</p>
            </div>
          </div>
          <div class="tech-item">
            <div class="tech-number">02</div>
            <div class="tech-content">
              <h4>云原生部署</h4>
              <p>基于容器化技术，支持弹性扩缩容，确保应用稳定运行</p>
            </div>
          </div>
          <div class="tech-item">
            <div class="tech-number">03</div>
            <div class="tech-content">
              <h4>安全可靠</h4>
              <p>企业级安全防护，数据加密传输，符合行业安全标准</p>
            </div>
          </div>
          <div class="tech-item">
            <div class="tech-number">04</div>
            <div class="tech-content">
              <h4>开放生态</h4>
              <p>支持多种开发框架和第三方服务集成，构建完整解决方案</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
#homePage {
  width: 100%;
  margin: 0;
  padding: 0;
  min-height: 100vh;
  position: relative;
  overflow: hidden;
  background: #0a0e1a;
}

/* 主背景层 - 深空渐变 */
#homePage::before {
  content: '';
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background:
    radial-gradient(ellipse at top, #1e3a8a 0%, #0f172a 50%, #000000 100%),
    radial-gradient(ellipse at bottom right, #1e40af 0%, transparent 50%),
    radial-gradient(ellipse at bottom left, #7c3aed 0%, transparent 50%),
    radial-gradient(ellipse at top right, #059669 0%, transparent 50%);
  z-index: 1;
  pointer-events: none;
}

/* 星空效果 */
#homePage::after {
  content: '';
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-image:
    radial-gradient(2px 2px at 20px 30px, #ffffff, transparent),
    radial-gradient(2px 2px at 40px 70px, rgba(255, 255, 255, 0.8), transparent),
    radial-gradient(1px 1px at 90px 40px, #ffffff, transparent),
    radial-gradient(1px 1px at 130px 80px, rgba(255, 255, 255, 0.6), transparent),
    radial-gradient(2px 2px at 160px 30px, #ffffff, transparent);
  background-repeat: repeat;
  background-size: 200px 100px;
  animation: starTwinkle 60s linear infinite;
  z-index: 2;
  pointer-events: none;
  opacity: 0.6;
}

@keyframes starTwinkle {
  0%,
  100% {
    transform: translateY(0px) rotate(0deg);
    opacity: 0.4;
  }
  50% {
    transform: translateY(-3px) rotate(90deg);
    opacity: 0.8;
  }
}

@keyframes matrixFall {
  0% {
    transform: translateY(-100vh);
    opacity: 1;
  }
  100% {
    transform: translateY(100vh);
    opacity: 0;
  }
}

@keyframes floatCube {
  0% {
    transform: translateY(100vh) rotateX(0deg) rotateY(0deg);
    opacity: 0;
  }
  10% {
    opacity: 1;
  }
  90% {
    opacity: 1;
  }
  100% {
    transform: translateY(-100px) rotateX(360deg) rotateY(360deg);
    opacity: 0;
  }
}

/* 代码矩阵雨效果 */
.code-matrix {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  z-index: 100;
  pointer-events: none;
  opacity: 0.5;
}

.matrix-column {
  position: absolute;
  top: -100%;
  font-family: 'Fira Code', monospace;
  font-size: 14px;
  color: #10b981;
  animation: matrixFall linear infinite;
  text-shadow: 0 0 10px #10b981;
}

/* 浮动立方体 */
.floating-cubes {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  z-index: 101;
  pointer-events: none;
}

.floating-cube {
  position: absolute;
  width: 25px;
  height: 25px;
  background: linear-gradient(135deg, rgba(59, 130, 246, 0.6) 0%, rgba(139, 92, 246, 0.6) 100%);
  border: 2px solid rgba(59, 130, 246, 0.8);
  border-radius: 4px;
  transform-style: preserve-3d;
  animation: floatCube linear infinite;
  box-shadow: 0 0 15px rgba(59, 130, 246, 0.4);
}

/* 鼠标跟随光效 */
.mouse-glow {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  z-index: 5;
  pointer-events: none;
  background: radial-gradient(
    600px circle at var(--mouse-x, 50%) var(--mouse-y, 50%),
    rgba(59, 130, 246, 0.15) 0%,
    rgba(139, 92, 246, 0.1) 30%,
    rgba(16, 185, 129, 0.05) 60%,
    transparent 100%
  );
  transition: opacity 0.3s ease;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
  position: relative;
  z-index: 10;
  width: 100%;
  box-sizing: border-box;
}

/* 移除居中光束效果 */

/* 英雄区域 */
.hero-section {
  text-align: center;
  padding: 100px 0 80px;
  margin-bottom: 40px;
  color: #ffffff;
  position: relative;
  overflow: hidden;
}

.hero-section::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background:
    radial-gradient(ellipse 800px 400px at center, rgba(59, 130, 246, 0.12) 0%, transparent 70%),
    linear-gradient(45deg, transparent 30%, rgba(139, 92, 246, 0.05) 50%, transparent 70%),
    linear-gradient(-45deg, transparent 30%, rgba(16, 185, 129, 0.04) 50%, transparent 70%);
  animation: heroGlow 10s ease-in-out infinite alternate;
}

@keyframes heroGlow {
  0% {
    opacity: 0.6;
    transform: scale(1);
  }
  100% {
    opacity: 1;
    transform: scale(1.02);
  }
}

@keyframes rotate {
  0% {
    transform: translate(-50%, -50%) rotate(0deg);
  }
  100% {
    transform: translate(-50%, -50%) rotate(360deg);
  }
}

.hero-title {
  font-size: 64px;
  font-weight: 800;
  margin: 0 0 16px;
  line-height: 1.1;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 30%, #10b981 70%, #06b6d4 100%);
  background-size: 300% 300%;
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  letter-spacing: -2px;
  position: relative;
  z-index: 2;
  animation: titleShimmer 4s ease-in-out infinite;
  text-shadow: 0 0 40px rgba(59, 130, 246, 0.3);
}

@keyframes titleShimmer {
  0%,
  100% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
}

.hero-subtitle {
  font-size: 28px;
  font-weight: 600;
  margin: 0 0 16px;
  color: #60a5fa;
  position: relative;
  z-index: 2;
  letter-spacing: 0.5px;
  text-shadow: 0 0 20px rgba(96, 165, 250, 0.5);
}

.hero-description {
  font-size: 20px;
  margin: 0;
  opacity: 0.9;
  color: #cbd5e1;
  position: relative;
  z-index: 2;
  text-shadow: 0 0 10px rgba(203, 213, 225, 0.3);
}

/* 输入区域 */
.input-section {
  position: relative;
  margin: 0 auto 24px;
  max-width: 800px;
}

.prompt-input {
  border-radius: 20px;
  border: 2px solid transparent;
  font-size: 16px;
  padding: 24px 70px 24px 24px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(20px);
  box-shadow:
    0 20px 60px rgba(0, 0, 0, 0.15),
    0 0 0 1px rgba(59, 130, 246, 0.1),
    inset 0 1px 0 rgba(255, 255, 255, 0.8);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  position: relative;
}

.prompt-input::before {
  content: '';
  position: absolute;
  top: -2px;
  left: -2px;
  right: -2px;
  bottom: -2px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6, #10b981);
  border-radius: 22px;
  z-index: -1;
  opacity: 0;
  transition: opacity 0.3s;
}

.prompt-input:focus {
  background: rgba(255, 255, 255, 1);
  box-shadow:
    0 25px 80px rgba(59, 130, 246, 0.25),
    0 0 0 1px rgba(59, 130, 246, 0.3),
    inset 0 1px 0 rgba(255, 255, 255, 1);
  transform: translateY(-3px);
}

.prompt-input:focus::before {
  opacity: 1;
}

.input-actions {
  position: absolute;
  bottom: 16px;
  right: 16px;
  display: flex;
  gap: 8px;
  align-items: center;
}

.input-actions .ant-btn {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 100%);
  border: none;
  color: white;
  font-size: 18px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 8px 25px rgba(59, 130, 246, 0.4);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  position: relative;
  overflow: hidden;
}

.input-actions .ant-btn::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.2) 0%, transparent 100%);
  border-radius: 50%;
  transform: scale(0);
  transition: transform 0.3s;
}

.input-actions .ant-btn:hover {
  transform: translateY(-2px) scale(1.05);
  box-shadow: 0 12px 35px rgba(59, 130, 246, 0.5);
}

.input-actions .ant-btn:hover::before {
  transform: scale(1);
}

.input-actions .ant-btn:active {
  transform: translateY(0) scale(0.95);
}

/* 快捷按钮 */
.quick-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
  margin-bottom: 60px;
  flex-wrap: wrap;
}

.quick-actions .ant-btn {
  border-radius: 25px;
  padding: 8px 20px;
  height: auto;
  background: rgba(255, 255, 255, 0.8);
  border: 1px solid rgba(59, 130, 246, 0.2);
  color: #475569;
  backdrop-filter: blur(15px);
  transition: all 0.3s;
  position: relative;
  overflow: hidden;
}

.quick-actions .ant-btn::before {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(59, 130, 246, 0.1), transparent);
  transition: left 0.5s;
}

.quick-actions .ant-btn:hover::before {
  left: 100%;
}

.quick-actions .ant-btn:hover {
  background: rgba(255, 255, 255, 0.9);
  border-color: rgba(59, 130, 246, 0.4);
  color: #3b82f6;
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(59, 130, 246, 0.2);
}

/* 区域标题 */
.section {
  margin-bottom: 60px;
}

.section-title {
  font-size: 32px;
  font-weight: 600;
  margin-bottom: 32px;
  color: #f1f5f9;
  text-shadow: 0 0 20px rgba(241, 245, 249, 0.3);
}

/* 我的作品网格 */
.app-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 24px;
  margin-bottom: 32px;
}

/* 精选案例网格 */
.featured-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 24px;
  margin-bottom: 32px;
}

/* 分页 */
.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 32px;
  padding: 20px;
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 12px;
  border: 1px solid rgba(255, 255, 255, 0.2);
}

/* 分页组件样式覆盖 */
.pagination-wrapper :deep(.ant-pagination) {
  color: #ffffff !important;
}

.pagination-wrapper :deep(.ant-pagination-item) {
  background: rgba(255, 255, 255, 0.1) !important;
  border: 1px solid rgba(255, 255, 255, 0.3) !important;
  border-radius: 8px !important;
}

.pagination-wrapper :deep(.ant-pagination-item a) {
  color: #ffffff !important;
}

.pagination-wrapper :deep(.ant-pagination-item:hover) {
  background: rgba(59, 130, 246, 0.3) !important;
  border-color: rgba(59, 130, 246, 0.5) !important;
}

.pagination-wrapper :deep(.ant-pagination-item-active) {
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 100%) !important;
  border-color: #3b82f6 !important;
}

.pagination-wrapper :deep(.ant-pagination-item-active a) {
  color: #ffffff !important;
}

.pagination-wrapper :deep(.ant-pagination-prev),
.pagination-wrapper :deep(.ant-pagination-next) {
  color: #ffffff !important;
  background: rgba(255, 255, 255, 0.1) !important;
  border: 1px solid rgba(255, 255, 255, 0.3) !important;
  border-radius: 8px !important;
}

.pagination-wrapper :deep(.ant-pagination-prev:hover),
.pagination-wrapper :deep(.ant-pagination-next:hover) {
  background: rgba(59, 130, 246, 0.3) !important;
  border-color: rgba(59, 130, 246, 0.5) !important;
}

.pagination-wrapper :deep(.ant-pagination-total-text) {
  color: #cbd5e1 !important;
  font-weight: 500 !important;
  text-shadow: 0 0 10px rgba(203, 213, 225, 0.3) !important;
}

.pagination-wrapper :deep(.ant-pagination-disabled) {
  opacity: 0.5 !important;
}

.pagination-wrapper :deep(.ant-pagination-disabled a) {
  color: rgba(255, 255, 255, 0.5) !important;
}

/* 统一的内容区域样式 */
.content-section {
  background: rgba(255, 255, 255, 0.05);
  backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 16px;
  padding: 48px;
  margin: 48px 0;
  transition: all 0.3s ease;
}

.content-section:hover {
  background: rgba(255, 255, 255, 0.08);
  border-color: rgba(96, 165, 250, 0.2);
  box-shadow: 0 10px 30px rgba(59, 130, 246, 0.15);
}

/* 统一标题样式 */
.content-section .section-title {
  margin-bottom: 32px;
  margin-top: 0;
}

/* 统一网格容器的上边距 */
.content-section .features-grid,
.content-section .tech-grid,
.content-section .app-grid,
.content-section .featured-grid {
  margin-top: 32px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .hero-title {
    font-size: 32px;
  }

  .hero-description {
    font-size: 16px;
  }

  .app-grid,
  .featured-grid {
    grid-template-columns: 1fr;
  }

  .quick-actions {
    justify-content: center;
  }
}

/* 功能特性区域 */
.features-section {
  /* 移除独立样式，使用统一的content-section样式 */
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 32px;
  margin-top: 48px;
}

.feature-card {
  background: rgba(255, 255, 255, 0.05);
  backdrop-filter: blur(20px);
  border: 1px solid rgba(59, 130, 246, 0.2);
  border-radius: 16px;
  padding: 32px 24px;
  text-align: center;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
}

.feature-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(135deg, rgba(59, 130, 246, 0.1) 0%, rgba(139, 92, 246, 0.1) 100%);
  opacity: 0;
  transition: opacity 0.3s ease;
}

.feature-card:hover {
  transform: translateY(-8px);
  border-color: rgba(59, 130, 246, 0.4);
  box-shadow: 0 20px 40px rgba(59, 130, 246, 0.2);
}

.feature-card:hover::before {
  opacity: 1;
}

.feature-icon {
  width: 64px;
  height: 64px;
  margin: 0 auto 24px;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 100%);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  z-index: 1;
}

.feature-icon svg {
  width: 32px;
  height: 32px;
  color: white;
}

.feature-title {
  font-size: 20px;
  font-weight: 600;
  color: #f1f5f9;
  margin: 0 0 16px;
  position: relative;
  z-index: 1;
}

.feature-description {
  font-size: 16px;
  color: #cbd5e1;
  line-height: 1.6;
  margin: 0;
  position: relative;
  z-index: 1;
}

/* 技术优势区域 */
.tech-section {
  /* 移除独立样式，使用统一的content-section样式 */
}

.tech-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  margin-top: 48px;
}

.tech-item {
  display: flex;
  align-items: flex-start;
  gap: 24px;
  padding: 32px;
  background: rgba(255, 255, 255, 0.03);
  border: 1px solid rgba(59, 130, 246, 0.15);
  border-radius: 12px;
  transition: all 0.3s ease;
}

.tech-item:hover {
  background: rgba(255, 255, 255, 0.05);
  border-color: rgba(59, 130, 246, 0.3);
  transform: translateX(8px);
}

.tech-number {
  flex-shrink: 0;
  width: 48px;
  height: 48px;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 100%);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  font-weight: 700;
  color: white;
}

.tech-content h4 {
  font-size: 18px;
  font-weight: 600;
  color: #f1f5f9;
  margin: 0 0 8px;
}

.tech-content p {
  font-size: 14px;
  color: #94a3b8;
  line-height: 1.5;
  margin: 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .features-grid {
    grid-template-columns: 1fr;
    gap: 24px;
  }

  .tech-grid {
    grid-template-columns: 1fr;
  }

  .tech-item {
    flex-direction: column;
    text-align: center;
  }

  .features-section,
  .tech-section {
    margin-top: 40px;
    padding: 40px 0;
  }
}
</style>
