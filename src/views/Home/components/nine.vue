<template>
    <div class="gesture-password">
      <canvas
        ref="canvas"
        @mousedown="handleStart"
        @mousemove="handleMove"
        @mouseup="handleEnd"
        @mouseleave="handleEnd"
        @touchstart="handleStart"
        @touchmove="handleMove"
        @touchend="handleEnd"
        width="300"
        height="300"
      ></canvas>
      <el-button @click="clearCanvas">RESET</el-button>
    </div>
    
  </template>
  
  <script setup>
  import { ref, onMounted } from 'vue';
  
  const canvas = ref(null);
  const ctx = ref(null);
  const isDrawing = ref(false);
  const gridSize = 100; // 格子大小
  const radius = 20; // 圆点的半径
  const circles = []; // 存储圆点的位置和状态
  const path = ref([]); // 记录手势路径
  function clearCanvas() {
  ctx.value.clearRect(0, 0, canvas.value.width, canvas.value.height);
  // 重新初始化 Canvas，重新绘制九宫格的圆点
        initializeCanvas();
        path.value = [];
}
  onMounted(() => {
    if (canvas.value) {
      ctx.value = canvas.value.getContext('2d');
      initializeCanvas();
    }
  });
  
  function initializeCanvas() {
    for (let i = 0; i < 3; i++) {
      for (let j = 0; j < 3; j++) {
        const x = i * gridSize + gridSize / 2;
        const y = j * gridSize + gridSize / 2;
        drawCircle(x, y, radius);
        circles.push({ x, y, used: false });
      }
    }
  }
  
  function drawCircle(x, y, radius) {
    ctx.value.beginPath();
    ctx.value.arc(x, y, radius, 0, Math.PI * 2, true);
    ctx.value.closePath();
    ctx.value.stroke();
  }
  
  function isInsideCircle(x, y, circle) {
    return Math.sqrt((x - circle.x) ** 2 + (y - circle.y) ** 2) < radius;
  }
  
  function getEventLocation(event) {
    const rect = canvas.value.getBoundingClientRect();
    if (event.touches) {
      const touch = event.touches[0];
      return {
        x: touch.clientX - rect.left,
        y: touch.clientY - rect.top
      };
    } else {
      return {
        x: event.clientX - rect.left,
        y: event.clientY - rect.top
      };
    }
  }
  
  function handleStart(event) {
    const { x, y } = getEventLocation(event);
    isDrawing.value = true;
    checkAndUpdatePath(x, y);
  }
  
  function handleMove(event) {
    if (!isDrawing.value) return;
    const { x, y } = getEventLocation(event);
    if (checkAndUpdatePath(x, y)) {
      drawLine();
    }
    event.preventDefault();
  }
  
  function checkAndUpdatePath(x, y) {
    const circle = circles.find(c => isInsideCircle(x, y, c) && !c.used);
    if (circle && circle.used===false) {
        circle.used = true;
        console.log("circle,",circle);
      console.log("circle indexOf,",circles.indexOf(circle));
      path.value.push(circles.indexOf(circle));
      return true;
    }
    return false;
  }
  
  function drawLine() {
    ctx.value.clearRect(0, 0, canvas.value.width, canvas.value.height);
    initializeCanvas();
    
    ctx.value.beginPath();
    for (let i = 0; i < path.value.length; i++) {
      const point = circles[path.value[i]];
      if (i === 0) {
        ctx.value.moveTo(point.x, point.y);
      } else {
        ctx.value.lineTo(point.x, point.y);
      }
    }
    ctx.value.stroke();
  }
  
  function handleEnd(event) {
    isDrawing.value = false;
    console.log('手势密码顺序:', path.value);
    circles.forEach(c => c.used = false);

  }
  </script>
  
  <style>
  .gesture-password {
    border: 1px solid #ccc;
    position: relative;
    margin: auto;
  }
  </style>
  