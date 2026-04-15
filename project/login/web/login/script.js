const form = document.getElementById('loginForm');

form.addEventListener('submit', async (e) => {
    e.preventDefault(); // 关键：不走浏览器默认提交
    submitLogin();
});

function getFormData() {
    return {
        username: document.getElementById('text').value.trim(),
        password: document.getElementById('password').value,
        email: document.getElementById('email').value.trim(),
    };
}

function setFormDisabled(disabled) {
    form.querySelectorAll('input, button').forEach(el => {
        el.disabled = disabled;
    });
}

function setFieldError(fieldId, message) {
    const input = document.getElementById(fieldId);
    const item = input.closest('.form-item');

    item.classList.add('error');

    let msg = item.querySelector('.error-msg');
    if (!msg) {
        msg = document.createElement('span');
        msg.className = 'error-msg';
        item.appendChild(msg);
    }
    msg.textContent = message;
}

function clearErrors() {
    form.querySelectorAll('.form-item').forEach(item => {
        item.classList.remove('error');
        const msg = item.querySelector('.error-msg');
        if (msg) msg.remove();
    });
}

async function submitLogin() {
    clearErrors();
    setFormDisabled(true);

    const data = getFormData();

    try {
        const res = await fetch('http://localhost:8080/api/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Accept': 'application/json', 
            },
            body: JSON.stringify(data),
        });

        const result = await res.json();

        if (!res.ok) {
            // 假设后端返回 { field, message }
            setFieldError(result.field, result.message);
            return;
        }

        // 登录成功
        console.log('login success');
        // window.location.href = '/dashboard';

    } catch (err) {
        // 网络错误 / 服务不可用
        alert('网络异常，请稍后再试');
    } finally {
        setFormDisabled(false);
    }
}