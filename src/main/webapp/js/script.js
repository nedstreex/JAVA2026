// Глобальные функции для всего сайта

// Функция для валидации форм
function validateForm(formId) {
    const form = document.getElementById(formId);
    if (!form) return true;

    const inputs = form.querySelectorAll('input[required]');
    for (let input of inputs) {
        if (!input.value.trim()) {
            alert('Пожалуйста, заполните все обязательные поля');
            input.focus();
            return false;
        }
    }
    return true;
}

// Функция для подтверждения действий
function confirmAction(message) {
    return confirm(message || 'Вы уверены?');
}

// Функция для форматирования телефона (простой пример)
function formatPhone(input) {
    let phone = input.value.replace(/\D/g, '');
    if (phone.length > 0) {
        if (phone.length <= 3) {
            phone = phone;
        } else if (phone.length <= 6) {
            phone = phone.slice(0, 3) + '-' + phone.slice(3);
        } else {
            phone = phone.slice(0, 3) + '-' + phone.slice(3, 6) + '-' + phone.slice(6, 10);
        }
        input.value = phone;
    }
}

// Анимация появления элементов
document.addEventListener('DOMContentLoaded', function() {
    // Добавляем класс fade-in всем элементам с классом card
    const cards = document.querySelectorAll('.card');
    cards.forEach(card => {
        card.classList.add('fade-in');
    });

    // Добавляем обработчики для ссылок меню
    const menuLinks = document.querySelectorAll('.menu a');
    menuLinks.forEach(link => {
        link.addEventListener('mouseenter', function() {
            this.style.transform = 'scale(1.05)';
        });
        link.addEventListener('mouseleave', function() {
            this.style.transform = 'scale(1)';
        });
    });

    console.log('Сайт загружен и готов к работе!');
});

// Функция для динамической загрузки контента (пример)
function loadContent(url, targetId) {
    fetch(url)
        .then(response => response.text())
        .then(data => {
            document.getElementById(targetId).innerHTML = data;
        })
        .catch(error => {
            console.error('Ошибка загрузки:', error);
        });
}

// Валидация телефона
function validatePhone(phone) {
    const phoneRegex = /^[\d\-\+\s\(\)]+$/;
    return phoneRegex.test(phone);
}

// Валидация имени (только буквы и пробелы)
function validateName(name) {
    const nameRegex = /^[a-zA-Zа-яА-Я\s]+$/;
    return nameRegex.test(name);
}