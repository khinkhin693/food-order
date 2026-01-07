<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />
<c:import url="../layouts/mandalay-coverpage.jsp" />

<div class="container mt-4">
    <h4>Available Food Now</h4>
    <br>

    <!-- Category Filter -->
    <div class="mb-3">
        <select id="categorySelect" class="form-select w-auto">
            <option value="0">All</option>
            <c:forEach var="c" items="${categories}">
                <option value="${c.id}" ${selectedCategoryId == c.id ? 'selected' : ''}>${c.name}</option>
            </c:forEach>
        </select>
    </div>

    <!-- Product Cards -->
    <div class="row">
        <c:forEach var="p" items="${products}">
            <div class="col-md-2 mb-4">
                <div class="card h-100 shadow-sm" style="border-radius:20px;">
                    <c:if test="${p.image != null}">
                        <img src="${pageContext.request.contextPath}/product-image?id=${p.id}"
                             class="card-img-top"
                             style="height:150px; object-fit:cover; border-radius:20px;">
                    </c:if>

                    <div class="card-body d-flex flex-column">
                        <h6>${p.name}</h6>

                        <!-- Price + Like -->
                        <div class="d-flex justify-content-between align-items-center mb-2">
                            <span>${p.price} Ks</span>
                            <a href="javascript:void(0)"
                               class="btn btn-outline-danger btn-sm"
                               onclick="likeProduct(this, ${p.id})"
                               style="border-radius:50%;">
                                <i class="bi bi-heart"></i>
                            </a>
                        </div>

                        <!-- Quantity + Cart -->
                        <div class="d-flex justify-content-between align-items-center mt-auto">
                            <input type="number"
                                   id="qty-${p.id}"
                                   class="form-control form-control-sm text-center"
                                   value="1"
                                   min="1"
                                   style="width:70px;">
                            <button class="btn"
                                    style="background:#5b5b5b;color:#fff;padding:3px 6px;border-radius:6px;transition:0.2s;"
                                    onmouseover="this.style.background='#f87b28';"
                                    onmouseout="this.style.background='#5b5b5b';"
                                    onclick="addToCart(${p.id}, ${p.price})">
                                Cart
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<br><br>

<script>
document.getElementById('categorySelect').addEventListener('change', function() {
    window.location.href =
        '${pageContext.request.contextPath}/product?action=list&categoryId=' + this.value;
});

// ---------------- Add to Cart JS ----------------
function addToCart(productId, price) {
    const qtyInput = document.getElementById('qty-' + productId);
    const qty = qtyInput.value;

    // c:url ensures contextPath is correct
    fetch('<c:url value="/cart"/>', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        },
        body: 'productId=' + productId + '&prices=' + price + '&qty=' + qty
    })
    .then(response => {
        if (response.status === 401) {
            alert('ကျေးဇူးပြု၍ Login ဝင်ပါ');
            return;
        }
        return response.text();
    })
    .then(data => {
        if (data === 'ADDED') {
            alert('Cart ထဲ ထည့်ပြီးပါပြီ 🛒');
        }
    })
    .catch(err => {
        console.error(err);
        alert('Error ဖြစ်နေပါတယ်');
    });
}
</script>
