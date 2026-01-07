<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!-- ==================== CSS ==================== -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/mandalay.css">
<!-- Bootstrap Icons -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
<!-- Animate.css (Optional) -->
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/animate.css/4.1.1/animate.min.css"/>

<!-- ==================== JS ==================== -->
<script src="${pageContext.request.contextPath}/js/jquery-3.7.1.min.js"></script>
<script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>

<!-- ==================== Global Like & Cart Functions ==================== -->
<script>
/**
 * Like button function
 * @param button HTML button element
 * @param productId Product ID
 */
window.likeProduct = function(button, productId) {
    fetch('${pageContext.request.contextPath}/liked', {
        method: 'POST',
        headers: {'Content-Type': 'application/x-www-form-urlencoded'},
        body: 'productId=' + productId
    })
    .then(res => {
        if (res.status === 401) {
            alert('ကျေးဇူးပြု၍ Login ဝင်ပါ');
            window.location.href = '${pageContext.request.contextPath}/login';
            return;
        }
        return res.text();
    })
    .then(result => {
        if (result === 'LIKED') {
            button.innerHTML = '<i class="bi bi-heart-fill"></i>';
            button.classList.replace('btn-outline-danger', 'btn-danger');
        } else if (result === 'UNLIKED') {
            button.innerHTML = '<i class="bi bi-heart"></i>';
            button.classList.replace('btn-danger', 'btn-outline-danger');
        }
    })
    .catch(err => console.error('Like fetch error:', err));
};

/**
 * Add to Cart function
 * @param productId Product ID
 * @param price Product price
 */
window.addToCart = function(productId, price) {
    const qtyInput = document.getElementById('qty-' + productId);
    if (!qtyInput) return;

    const qty = qtyInput.value;

    fetch('${pageContext.request.contextPath}/cart', {
        method: 'POST',
        headers: {'Content-Type': 'application/x-www-form-urlencoded'},
        body: 'productId=' + productId + '&prices=' + price + '&qty=' + qty
    })
    .then(res => {
        if (res.status === 401) {
            alert('ကျေးဇူးပြု၍ Login ဝင်ပါ');
            window.location.href = '${pageContext.request.contextPath}/login';
            return;
        }
        return res.text();
    })
    .then(msg => {
        if(msg === 'ADDED') {
            alert('Cart ထဲ ထည့်ပြီးပါပြီ 🛒');
        }
    })
    .catch(err => console.error('AddToCart fetch error:', err));
};
</script>
