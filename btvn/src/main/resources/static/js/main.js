// MiniShop — Lightweight UI Helpers

function copyText(text, btn) {
    if (!navigator.clipboard) {
        return;
    }
    navigator.clipboard.writeText(text).then(() => {
        if (btn) {
            const old = btn.textContent;
            btn.textContent = "Đã sao chép ✓";
            setTimeout(() => btn.textContent = old, 2000);
        }
    });
}

document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".alert .alert-close").forEach(btn => {
        btn.addEventListener("click", () => {
            btn.closest(".alert").remove();
        });
    });

    // Tự động ẩn thông báo thành công sau 4.5 giây
    document.querySelectorAll(".alert-success").forEach(el => {
        setTimeout(() => {
            el.style.transition = "opacity 0.3s ease";
            el.style.opacity = "0";
            setTimeout(() => el.remove(), 350);
        }, 4500);
    });
});
