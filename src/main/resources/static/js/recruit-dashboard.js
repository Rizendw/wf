// Dropdown functionality
document.addEventListener('DOMContentLoaded', function() {
    const dropdownItems = document.querySelectorAll('.nav-item-dropdown');
    
    dropdownItems.forEach(item => {
        const menu = item.querySelector('.dropdown-menu');
        
        // Show dropdown on hover for desktop
        if (window.innerWidth > 768) {
            item.addEventListener('mouseenter', () => {
                menu.style.opacity = '1';
                menu.style.visibility = 'visible';
                menu.style.transform = 'translateY(0)';
            });
            
            item.addEventListener('mouseleave', () => {
                menu.style.opacity = '0';
                menu.style.visibility = 'hidden';
                menu.style.transform = 'translateY(-5px)';
            });
        }
    });

    // Help button
    document.querySelector('.help-button').addEventListener('click', () => {
        alert('Help button clicked');
    });

    // Metrics toggle
    document.querySelectorAll('.metrics-toggle input').forEach(input => {
        input.addEventListener('change', function() {
            console.log('Metrics toggle:', this.checked);
        });
    });

    // Activity toggle
    document.querySelectorAll('.activity-toggle input').forEach(input => {
        input.addEventListener('change', function() {
            console.log('Activity toggle:', this.checked);
        });
    });

    // Profile dropdown
    const profileBtn = document.querySelector('.profile-btn');
    if (profileBtn) {
        profileBtn.addEventListener('click', function(e) {
            e.stopPropagation();
            const profileMenu = this.nextElementSibling;
            profileMenu.style.opacity = profileMenu.style.opacity === '0' ? '1' : '0';
            profileMenu.style.visibility = profileMenu.style.visibility === 'hidden' ? 'visible' : 'hidden';
        });

        document.addEventListener('click', () => {
            const profileMenu = document.querySelector('.profile-menu');
            if (profileMenu) {
                profileMenu.style.opacity = '0';
                profileMenu.style.visibility = 'hidden';
            }
        });
    }
});
