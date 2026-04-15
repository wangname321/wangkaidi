const track = document.getElementById('track');
const prevBtn = document.getElementById('prevBtn');
const nextBtn = document.getElementById('nextBtn');
const slides = document.querySelectorAll('.slide');
const totalSlides = slides.length;

let currentIndex = 0;
let isTransitioning = false;
let autoPlayInterval;

function goToSlide(index, withTransition = true) {
    if (index < 0 || index >= totalSlides) return;
    if (isTransitioning && withTransition) return;
    
    currentIndex = index;
    track.style.transition = withTransition ? 'transform 0.45s cubic-bezier(0.2, 0.9, 0.3, 1)' : 'none';
    track.style.transform = `translateX(-${currentIndex * 100}%)`;
    
    if (withTransition) {
        isTransitioning = true;
        const onTransitionEnd = () => {
            isTransitioning = false;
            track.removeEventListener('transitionend', onTransitionEnd);
        };
        track.addEventListener('transitionend', onTransitionEnd, { once: true });
        setTimeout(() => { isTransitioning = false; }, 500);
    }
}

function nextSlide() { if (!isTransitioning) goToSlide((currentIndex + 1) % totalSlides); }
function prevSlide() { if (!isTransitioning) goToSlide((currentIndex - 1 + totalSlides) % totalSlides); }

function startAutoPlay() {
    if (autoPlayInterval) clearInterval(autoPlayInterval);
    autoPlayInterval = setInterval(nextSlide, 4500);
}

function stopAutoPlay() {
    if (autoPlayInterval) {
        clearInterval(autoPlayInterval);
        autoPlayInterval = null;
    }
}

prevBtn.addEventListener('click', () => { stopAutoPlay(); prevSlide(); setTimeout(startAutoPlay, 5000); });
nextBtn.addEventListener('click', () => { stopAutoPlay(); nextSlide(); setTimeout(startAutoPlay, 5000); });

document.getElementById('carousel').addEventListener('mouseenter', stopAutoPlay);
document.getElementById('carousel').addEventListener('mouseleave', () => { if (!autoPlayInterval) startAutoPlay(); });

goToSlide(0, false);
startAutoPlay();