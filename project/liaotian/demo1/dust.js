/**
 * 灰尘层（空气感）
 * - 极低存在感
 * - 不响应鼠标
 * - 超慢漂浮
 * - 高性能
 */

(() => {
  const canvas = document.getElementById("dustCanvas");
  if (!canvas) return;

  const ctx = canvas.getContext("2d");
  let width, height, dpr;

  const PARTICLE_COUNT = 100; // 50–150 都可以
  const particles = [];

  function resize() {
    dpr = window.devicePixelRatio || 1;
    width = window.innerWidth;
    height = window.innerHeight;

    canvas.width = Math.floor(width * dpr);
    canvas.height = Math.floor(height * dpr);
    canvas.style.width = width + "px";
    canvas.style.height = height + "px";

    ctx.setTransform(dpr, 0, 0, dpr, 0, 0);
  }

  function createParticle() {
    return {
      x: Math.random() * width,
      y: Math.random() * height,
      r: Math.random() * 1.2 + 0.3, // 0.3 – 1.5px
      vx: (Math.random() - 0.5) * 0.02, // 极慢
      vy: (Math.random() - 0.5) * 0.02,
      alpha: Math.random() * 0.15 + 0.1 // 0.1 – 0.25
    };
  }

  function init() {
    resize();
    particles.length = 0;
    for (let i = 0; i < PARTICLE_COUNT; i++) {
      particles.push(createParticle());
    }
  }

  function update() {
    ctx.clearRect(0, 0, width, height);

    for (const p of particles) {
      p.x += p.vx;
      p.y += p.vy;

      // 出界就从另一侧回来（无“消失感”）
      if (p.x < -10) p.x = width + 10;
      if (p.x > width + 10) p.x = -10;
      if (p.y < -10) p.y = height + 10;
      if (p.y > height + 10) p.y = -10;

      ctx.beginPath();
      ctx.arc(p.x, p.y, p.r, 0, Math.PI * 2);
      ctx.fillStyle = `rgba(0, 0, 0, ${p.alpha})`;
      ctx.fill();
    }

    requestAnimationFrame(update);
  }

  init();
  update();

  window.addEventListener("resize", init);
})();
