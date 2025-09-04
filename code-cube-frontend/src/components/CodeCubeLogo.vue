<template>
  <div class="codecube-logo-container">
    <div class="codecube-3d">
      <div class="cube-face front">
        <div class="cube-content">
          <div class="code-symbol">&lt;/&gt;</div>
        </div>
      </div>
      <div class="cube-face back">
        <div class="cube-content">
          <div class="code-symbol">{ }</div>
        </div>
      </div>
      <div class="cube-face right">
        <div class="cube-content">
          <div class="code-symbol">[ ]</div>
        </div>
      </div>
      <div class="cube-face left">
        <div class="cube-content">
          <div class="code-symbol">( )</div>
        </div>
      </div>
      <div class="cube-face top">
        <div class="cube-content">
          <div class="code-symbol">C</div>
        </div>
      </div>
      <div class="cube-face bottom">
        <div class="cube-content">
          <div class="code-symbol">C</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
// CodeCube 3D Logo 组件
</script>

<style scoped>
.codecube-logo-container {
  perspective: 1000px;
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.codecube-3d {
  position: relative;
  width: 40px;
  height: 40px;
  transform-style: preserve-3d;
  animation: codecubeRotate 8s linear infinite;
}

.cube-face {
  position: absolute;
  width: 40px;
  height: 40px;
  background: linear-gradient(135deg, #3b82f6 0%, #8b5cf6 50%, #10b981 100%);
  border: 2px solid rgba(255, 255, 255, 0.3);
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  color: white;
  font-size: 12px;
  box-shadow:
    inset 0 0 20px rgba(255, 255, 255, 0.2),
    0 0 20px rgba(59, 130, 246, 0.3);
}

.cube-content {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 100%;
  height: 100%;
}

.code-symbol {
  font-family: 'Fira Code', 'Monaco', 'Consolas', monospace;
  font-weight: 700;
  text-shadow: 0 0 10px rgba(255, 255, 255, 0.5);
}

.front {
  transform: rotateY(0deg) translateZ(20px);
}

.back {
  transform: rotateY(180deg) translateZ(20px);
}

.right {
  transform: rotateY(90deg) translateZ(20px);
}

.left {
  transform: rotateY(-90deg) translateZ(20px);
}

.top {
  transform: rotateX(90deg) translateZ(20px);
}

.bottom {
  transform: rotateX(-90deg) translateZ(20px);
}

@keyframes codecubeRotate {
  0% {
    transform: rotateX(0deg) rotateY(0deg);
  }
  25% {
    transform: rotateX(0deg) rotateY(90deg);
  }
  50% {
    transform: rotateX(90deg) rotateY(90deg);
  }
  75% {
    transform: rotateX(90deg) rotateY(180deg);
  }
  100% {
    transform: rotateX(0deg) rotateY(360deg);
  }
}

/* 移除悬停效果，保持纯3D旋转 */
</style>
