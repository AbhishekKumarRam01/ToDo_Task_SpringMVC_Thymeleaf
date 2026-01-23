// Form Validation Functions
document.addEventListener('DOMContentLoaded', function() {
    // Initialize all form validations
    initLoginFormValidation();
    initRegisterFormValidation();
    initTaskFormValidation();
});

// ========== LOGIN FORM VALIDATION ==========
function initLoginFormValidation() {
    const loginForm = document.querySelector('form[action*="/login"]');
    if (!loginForm) return;

    loginForm.addEventListener('submit', function(event) {
        const email = loginForm.querySelector('input[type="email"]');
        const password = loginForm.querySelector('input[type="password"]');
        let isValid = true;
        let errorMessage = '';

        // Reset previous errors
        clearErrors(loginForm);

        // Email validation
        if (!email.value.trim()) {
            showError(email, 'Email is required');
            isValid = false;
        } else if (!isValidEmail(email.value)) {
            showError(email, 'Please enter a valid email address');
            isValid = false;
        }

        // Password validation
        if (!password.value.trim()) {
            showError(password, 'Password is required');
            isValid = false;
        } else if (password.value.length < 6) {
            showError(password, 'Password must be at least 6 characters');
            isValid = false;
        }

        if (!isValid) {
            event.preventDefault();
            showNotification('Please fix the errors above', 'error');
        }
    });
}

// ========== REGISTER FORM VALIDATION ==========
function initRegisterFormValidation() {
    const registerForm = document.querySelector('form[action*="/register"]');
    if (!registerForm) return;

    registerForm.addEventListener('submit', function(event) {
        const name = registerForm.querySelector('input[name="name"]');
        const email = registerForm.querySelector('input[type="email"]');
        const password = registerForm.querySelector('input[name="password"]');
        const phone = registerForm.querySelector('input[name="phone"]');
        let isValid = true;

        // Reset previous errors
        clearErrors(registerForm);

        // Name validation
        if (!name.value.trim()) {
            showError(name, 'Full name is required');
            isValid = false;
        }

        // Email validation
        if (!email.value.trim()) {
            showError(email, 'Email is required');
            isValid = false;
        } else if (!isValidEmail(email.value)) {
            showError(email, 'Please enter a valid email address');
            isValid = false;
        }

        // Password validation
        if (!password.value.trim()) {
            showError(password, 'Password is required');
            isValid = false;
        } else if (password.value.length < 6) {
            showError(password, 'Password must be at least 6 characters');
            isValid = false;
        }

        // Phone validation (optional)
		if (phone && phone.value.trim()) {
		    if (!/^[0-9]{10}$/.test(phone.value)) {
		        showError(phone, 'Please enter a valid 10-digit phone number');
		        isValid = false;
		    }
		}


        if (!isValid) {
            event.preventDefault();
            showNotification('Please fill all required fields correctly', 'error');
        } else {
            showNotification('Processing your registration...', 'success');
        }
    });
}

// ========== TASK FORM VALIDATION ==========
function initTaskFormValidation() {
    const taskForm = document.querySelector('form[action*="/saveTask"]');
    if (!taskForm) return;

    taskForm.addEventListener('submit', function(event) {
        const taskName = taskForm.querySelector('input[name="taskname"]');
        const taskDate = taskForm.querySelector('input[type="date"]');
        let isValid = true;

        clearErrors(taskForm);

        // Task name validation
        if (!taskName.value.trim()) {
            showError(taskName, 'Task name is required');
            isValid = false;
        }

        // Date validation (future date)
        if (taskDate && taskDate.value) {
            const selectedDate = new Date(taskDate.value);
            const today = new Date();
            today.setHours(0, 0, 0, 0);

            if (selectedDate < today) {
                showError(taskDate, 'Cannot select past date');
                isValid = false;
            }
        }

        if (!isValid) {
            event.preventDefault();
        }
    });
}

// ========== HELPER FUNCTIONS ==========
function showError(inputElement, message) {
    // Remove existing error
    const existingError = inputElement.parentNode.querySelector('.field-error');
    if (existingError) {
        existingError.remove();
    }

    // Create error element
    const errorDiv = document.createElement('div');
    errorDiv.className = 'field-error';
    errorDiv.style.color = '#dc3545';
    errorDiv.style.fontSize = '14px';
    errorDiv.style.marginTop = '5px';
    errorDiv.textContent = message;

    // Add error after input
    inputElement.parentNode.appendChild(errorDiv);
    
    // Highlight input
    inputElement.style.borderColor = '#dc3545';
    inputElement.style.boxShadow = '0 0 0 3px rgba(220, 53, 69, 0.1)';

    // Remove highlight when user starts typing
    inputElement.addEventListener('input', function() {
        this.style.borderColor = '';
        this.style.boxShadow = '';
        const error = this.parentNode.querySelector('.field-error');
        if (error) error.remove();
    });
}

function clearErrors(form) {
    // Remove all error messages
    const errors = form.querySelectorAll('.field-error');
    errors.forEach(error => error.remove());

    // Reset input styles
    const inputs = form.querySelectorAll('input, select');
    inputs.forEach(input => {
        input.style.borderColor = '';
        input.style.boxShadow = '';
    });
}

function isValidEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

function isValidPhone(phone) {
    const phoneRegex = /^[0-9]{10}$/;
    return phoneRegex.test(phone.replace(/\D/g, ''));
}

function showNotification(message, type) {
    // Remove existing notification
    const existingNotification = document.querySelector('.custom-notification');
    if (existingNotification) {
        existingNotification.remove();
    }

    // Create notification
    const notification = document.createElement('div');
    notification.className = `custom-notification ${type}`;
    notification.textContent = message;
    notification.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        padding: 15px 20px;
        border-radius: 8px;
        color: white;
        font-weight: 500;
        z-index: 1000;
        animation: slideIn 0.3s ease;
        box-shadow: 0 4px 12px rgba(0,0,0,0.15);
    `;

    // Set color based on type
    if (type === 'success') {
        notification.style.backgroundColor = '#28a745';
    } else if (type === 'error') {
        notification.style.backgroundColor = '#dc3545';
    } else {
        notification.style.backgroundColor = '#007bff';
    }

    // Add to DOM
    document.body.appendChild(notification);

    // Remove after 3 seconds
    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => notification.remove(), 300);
    }, 3000);

    // Add animation styles
    if (!document.querySelector('#notification-styles')) {
        const style = document.createElement('style');
        style.id = 'notification-styles';
        style.textContent = `
            @keyframes slideIn {
                from {
                    transform: translateX(100%);
                    opacity: 0;
                }
                to {
                    transform: translateX(0);
                    opacity: 1;
                }
            }
            @keyframes slideOut {
                from {
                    transform: translateX(0);
                    opacity: 1;
                }
                to {
                    transform: translateX(100%);
                    opacity: 0;
                }
            }
        `;
        document.head.appendChild(style);
    }
}

// Auto-hide messages after 5 seconds
document.addEventListener('DOMContentLoaded', function() {
    const messages = document.querySelectorAll('.message, .alert');
    messages.forEach(message => {
        setTimeout(() => {
            message.style.transition = 'opacity 0.5s ease';
            message.style.opacity = '0';
            setTimeout(() => message.remove(), 500);
        }, 5000);
    });
});