// ===== 正方体鼠标旋转控制 JavaScript =====
// 此文件包含使正方体能够通过鼠标拖拽旋转的所有交互逻辑
// 需要配合HTML结构 (.scene 和 .cube) 以及CSS样式使用

// 等待DOM内容加载完成后再执行脚本
document.addEventListener('DOMContentLoaded', function() {
    
    // --- 获取DOM元素 ---
    const scene = document.querySelector('.scene');  // 场景容器，用于监听鼠标事件
    const cube = document.querySelector('.cube');    // 立方体容器，需要旋转的元素
    
    // --- 如果没有找到元素，则退出脚本 ---
    if (!scene || !cube) {
        console.error('找不到必要的DOM元素：请确保.scene和.cube存在');
        return;
    }
    
    // --- 状态变量 ---
    let isDragging = false;          // 是否正在拖拽中
    let startX = 0;                  // 鼠标按下时的初始X坐标
    let startY = 0;                  // 鼠标按下时的初始Y坐标
    let currentRotateX = -20;         // 当前绕X轴旋转角度（与CSS初始值保持一致）
    let currentRotateY = 30;          // 当前绕Y轴旋转角度（与CSS初始值保持一致）
    const SENSITIVITY = 0.5;          // 旋转灵敏度：数值越大，鼠标移动相同距离旋转角度越大
    
    // --- 初始化立方体旋转角度（确保与CSS初始值一致）---
    function initCubeRotation() {
        cube.style.transform = `rotateX(${currentRotateX}deg) rotateY(${currentRotateY}deg)`;
    }
    
    // 调用初始化函数
    initCubeRotation();
    
    // --- 更新立方体变换的函数 ---
    function updateCubeTransform() {
        cube.style.transform = `rotateX(${currentRotateX}deg) rotateY(${currentRotateY}deg)`;
    }
    
    // --- 鼠标/触摸事件处理函数 ---
    
    // 鼠标按下：开始拖拽
    function handleMouseDown(event) {
        // 只响应鼠标左键（button === 0）
        if (event.button !== 0) return;
        
        isDragging = true;
        
        // 记录起始鼠标位置
        startX = event.clientX;
        startY = event.clientY;
        
        // 阻止默认行为（如选中文本、拖拽图片等）
        event.preventDefault();
        
        // 改变鼠标样式已经在CSS中通过:active处理，但也可以在这里显式设置
        scene.style.cursor = 'grabbing';
    }
    
    // 鼠标移动：计算旋转角度并更新
    function handleMouseMove(event) {
        if (!isDragging) return;
        
        // 计算鼠标移动距离
        const deltaX = event.clientX - startX;
        const deltaY = event.clientY - startY;
        
        // 更新旋转角度
        // 水平移动（deltaX）控制绕Y轴旋转：向右移动增加角度
        // 垂直移动（deltaY）控制绕X轴旋转：向下移动减小角度（通过负号实现直观操作）
        currentRotateY += deltaX * SENSITIVITY;
        currentRotateX -= deltaY * SENSITIVITY;
        
        // 可选：限制X轴旋转角度范围，防止立方体翻转过度（如果想完全自由旋转，可以注释掉）
        // 这里不设限制，允许360度自由旋转
        
        // 更新鼠标起始位置，用于连续计算（避免基于初始点的累积误差）
        startX = event.clientX;
        startY = event.clientY;
        
        // 更新立方体变换
        updateCubeTransform();
        
        // 阻止默认行为（如拖拽时选中文字）
        event.preventDefault();
    }
    
    // 鼠标松开：结束拖拽
    function handleMouseUp(event) {
        if (!isDragging) return;
        
        isDragging = false;
        scene.style.cursor = 'grab';
        
        // 阻止默认行为
        event.preventDefault();
    }
    
    // 鼠标离开场景区域时结束拖拽（防止鼠标在场景外松开但拖拽状态未结束）
    function handleMouseLeave(event) {
        if (isDragging) {
            isDragging = false;
            scene.style.cursor = 'grab';
        }
    }
    
    // --- 触摸事件（移动端支持）---
    
    function handleTouchStart(event) {
        // 阻止默认滚动
        event.preventDefault();
        
        if (event.touches.length === 1) {
            isDragging = true;
            startX = event.touches[0].clientX;
            startY = event.touches[0].clientY;
        }
    }
    
    function handleTouchMove(event) {
        event.preventDefault();
        
        if (!isDragging || event.touches.length !== 1) return;
        
        const touch = event.touches[0];
        const deltaX = touch.clientX - startX;
        const deltaY = touch.clientY - startY;
        
        currentRotateY += deltaX * SENSITIVITY;
        currentRotateX -= deltaY * SENSITIVITY;
        
        startX = touch.clientX;
        startY = touch.clientY;
        
        updateCubeTransform();
    }
    
    function handleTouchEnd(event) {
        event.preventDefault();
        isDragging = false;
    }
    
    function handleTouchCancel(event) {
        event.preventDefault();
        isDragging = false;
    }
    
    // --- 注册事件监听器 ---
    
    // 鼠标事件
    scene.addEventListener('mousedown', handleMouseDown);
    window.addEventListener('mousemove', handleMouseMove);  // 使用window确保即使鼠标移出场景也能继续旋转
    window.addEventListener('mouseup', handleMouseUp);
    scene.addEventListener('mouseleave', handleMouseLeave);
    
    // 触摸事件
    scene.addEventListener('touchstart', handleTouchStart, { passive: false });
    scene.addEventListener('touchmove', handleTouchMove, { passive: false });
    scene.addEventListener('touchend', handleTouchEnd);
    scene.addEventListener('touchcancel', handleTouchCancel);
    
    // --- 防止鼠标离开窗口时仍然拖拽（保险措施）---
    window.addEventListener('mouseleave', function() {
        if (isDragging) {
            isDragging = false;
            scene.style.cursor = 'grab';
        }
    });
    
    // --- 可选：添加键盘支持（用方向键旋转）---
    // 如果需要键盘控制，可以取消下面的注释
    /*
    window.addEventListener('keydown', function(event) {
        const step = 5; // 每次按键旋转角度
        
        switch(event.key) {
            case 'ArrowLeft':
                currentRotateY -= step;
                event.preventDefault();
                break;
            case 'ArrowRight':
                currentRotateY += step;
                event.preventDefault();
                break;
            case 'ArrowUp':
                currentRotateX += step;  // 注意：这里方向可能需要根据习惯调整
                event.preventDefault();
                break;
            case 'ArrowDown':
                currentRotateX -= step;
                event.preventDefault();
                break;
            default:
                return; // 不更新
        }
        
        updateCubeTransform();
    });
    */
    
    // 控制台输出提示（可选）
    console.log('正方体鼠标控制已初始化：拖拽鼠标旋转立方体');
});