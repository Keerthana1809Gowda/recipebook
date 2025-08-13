// Client-side form validation
document.addEventListener('DOMContentLoaded', function() {
    // Add event listeners to all required fields
    document.querySelectorAll('[required]').forEach(field => {
        field.addEventListener('input', function() {
            if (this.value.trim()) {
                this.classList.remove('is-invalid');
            }
        });
    });

    // Form submission validation
    document.querySelectorAll('form').forEach(form => {
        form.addEventListener('submit', function(e) {
            let isValid = true;

            // Validate required fields
            this.querySelectorAll('[required]').forEach(field => {
                if (!field.value.trim()) {
                    field.classList.add('is-invalid');
                    isValid = false;
                }
            });

            // Validate file input if exists
            const fileInput = this.querySelector('input[type="file"]');
            if (fileInput && fileInput.files.length > 0) {
                const file = fileInput.files[0];
                if (file.size > 5 * 1024 * 1024) { // 5MB
                    alert('File size must be less than 5MB');
                    isValid = false;
                }
                if (!file.type.match('image.*')) {
                    alert('Only image files are allowed');
                    isValid = false;
                }
            }

            if (!isValid) {
                e.preventDefault();
            }
        });
    });
});

// Confirm before delete
function confirmDelete() {
    return confirm('Are you sure you want to delete this recipe?');
}