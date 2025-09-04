<template>
  <a-layout-footer class="footer">
    <div class="footer-content">
      <div class="footer-brand">
        <div class="footer-logo">
          <div class="cube-mini">
            <div class="face front"></div>
            <div class="face back"></div>
            <div class="face right"></div>
            <div class="face left"></div>
            <div class="face top"></div>
            <div class="face bottom"></div>
          </div>
        </div>
        <span class="footer-title">CodeCube</span>
      </div>
      <p class="footer-slogan">扭转思路，即刻生成 · 化繁为简，应用的诞生从未如此简单</p>
      <p class="footer-copyright">&copy; 2024 CodeCube. All rights reserved.</p>
      <div class="footer-links">
        <a
          href="https://github.com/WYLong27/CodeCube"
          target="_blank"
          rel="noopener noreferrer"
          class="github-link"
        >
          <svg class="github-icon" viewBox="0 0 24 24" fill="currentColor">
            <path
              d="M12 0c-6.626 0-12 5.373-12 12 0 5.302 3.438 9.8 8.207 11.387.599.111.793-.261.793-.577v-2.234c-3.338.726-4.033-1.416-4.033-1.416-.546-1.387-1.333-1.756-1.333-1.756-1.089-.745.083-.729.083-.729 1.205.084 1.839 1.237 1.839 1.237 1.07 1.834 2.807 1.304 3.492.997.107-.775.418-1.305.762-1.604-2.665-.305-5.467-1.334-5.467-5.931 0-1.311.469-2.381 1.236-3.221-.124-.303-.535-1.524.117-3.176 0 0 1.008-.322 3.301 1.23.957-.266 1.983-.399 3.003-.404 1.02.005 2.047.138 3.006.404 2.291-1.552 3.297-1.23 3.297-1.23.653 1.653.242 2.874.118 3.176.77.84 1.235 1.911 1.235 3.221 0 4.609-2.807 5.624-5.479 5.921.43.372.823 1.102.823 2.222v3.293c0 .319.192.694.801.576 4.765-1.589 8.199-6.086 8.199-11.386 0-6.627-5.373-12-12-12z"
            />
          </svg>
          GitHub
        </a>
      </div>
    </div>
  </a-layout-footer>
</template>

<script setup lang="ts">
// 无需额外的响应式数据
</script>

<style scoped>
.footer {
  background: linear-gradient(135deg, #0f172a 0%, #1e293b 50%, #0f172a 100%);
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  text-align: center;
  padding: 40px 20px;
  margin-top: 0;
  position: relative;
  overflow: hidden;
}

.footer::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background:
    radial-gradient(1px 1px at 20px 15px, rgba(255, 255, 255, 0.2), transparent),
    radial-gradient(1px 1px at 60px 25px, rgba(255, 255, 255, 0.4), transparent),
    radial-gradient(0.5px 0.5px at 100px 10px, #ffffff, transparent);
  background-repeat: repeat;
  background-size: 150px 50px;
  animation: footerStars 40s linear infinite;
  opacity: 0.3;
  pointer-events: none;
}

.footer::after {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 2px;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 50%, #10b981 100%);
  z-index: 2;
}

@keyframes footerStars {
  0%,
  100% {
    transform: translateX(0px);
    opacity: 0.2;
  }
  50% {
    transform: translateX(-10px);
    opacity: 0.4;
  }
}

.footer-content {
  position: relative;
  z-index: 2;
}

.footer-brand {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  margin-bottom: 16px;
}

.footer-logo {
  width: 32px;
  height: 32px;
  position: relative;
}

.cube-mini {
  width: 32px;
  height: 32px;
  position: relative;
  transform-style: preserve-3d;
  animation: rotateCubeMini 8s infinite linear;
}

.cube-mini .face {
  position: absolute;
  width: 32px;
  height: 32px;
  border: 1px solid rgba(59, 130, 246, 0.6);
  background: rgba(59, 130, 246, 0.1);
  backdrop-filter: blur(5px);
}

.cube-mini .front {
  transform: rotateY(0deg) translateZ(16px);
}
.cube-mini .back {
  transform: rotateY(180deg) translateZ(16px);
}
.cube-mini .right {
  transform: rotateY(90deg) translateZ(16px);
}
.cube-mini .left {
  transform: rotateY(-90deg) translateZ(16px);
}
.cube-mini .top {
  transform: rotateX(90deg) translateZ(16px);
}
.cube-mini .bottom {
  transform: rotateX(-90deg) translateZ(16px);
}

@keyframes rotateCubeMini {
  0% {
    transform: rotateX(0deg) rotateY(0deg);
  }
  100% {
    transform: rotateX(360deg) rotateY(360deg);
  }
}

.footer-title {
  font-size: 20px;
  font-weight: 700;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 50%, #10b981 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  text-shadow: 0 2px 4px rgba(59, 130, 246, 0.3);
}

.footer-slogan {
  font-size: 14px;
  color: rgba(255, 255, 255, 0.7);
  margin: 0 0 12px;
  font-weight: 500;
}

.footer-copyright {
  margin: 0 0 20px;
  color: rgba(255, 255, 255, 0.6);
  font-size: 13px;
}

.footer-links {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
}

.github-link {
  display: flex;
  align-items: center;
  gap: 8px;
  color: rgba(255, 255, 255, 0.8);
  text-decoration: none;
  font-size: 14px;
  font-weight: 500;
  padding: 10px 20px;
  border-radius: 8px;
  background: rgba(255, 255, 255, 0.05);
  border: 1px solid rgba(255, 255, 255, 0.1);
  transition: all 0.3s ease;
  backdrop-filter: blur(10px);
}

.github-link:hover {
  color: #ffffff;
  background: rgba(59, 130, 246, 0.2);
  border-color: rgba(59, 130, 246, 0.4);
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}

.github-icon {
  width: 16px;
  height: 16px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .footer {
    padding: 30px 15px;
  }

  .footer-brand {
    flex-direction: column;
    gap: 8px;
  }

  .footer-title {
    font-size: 18px;
  }

  .footer-slogan {
    font-size: 13px;
  }
}
</style>
