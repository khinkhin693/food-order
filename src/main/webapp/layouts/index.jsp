<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nomi food order app</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!--====================== Menubar ======================= -->
<div> 
    <c:import url="../layouts/menubar.jsp" />
</div>

<!-- Login Modal -->
<div class="modal fade" id="mymodal" data-bs-backdrop="static" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable modal-lg">
        <div class="modal-content p-3">
            <!-- Header -->
            <div class="modal-header border-bottom-0">
                <h4 class="modal-title fw-bold">Login Form</h4>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <!-- Body -->
            <div class="modal-body">
                <form action="${pageContext.request.contextPath}/login?mode=checkLogin" method="post" class="row g-3">
                    <div class="col-md-6">
                        <label for="email" class="form-label">Email *</label>
                        <input type="text" name="email" id="email" class="form-control" placeholder="Your Email" required>
                    </div>
                    <div class="col-md-6">
                        <label for="password" class="form-label">Password *</label>
                        <input type="password" name="password" id="password" class="form-control" placeholder="Your Password" required>
                    </div>
                    <!-- Footer -->
                    <div class="modal-footer border-top-0 justify-content-between">
                        <button type="submit" class="btn btn-success">Login</button>
                    </div>
                    <!-- Error Message -->
                    <c:if test="${not empty errorMessage}">
                        <div class="alert alert-danger mt-2">${errorMessage}</div>
                    </c:if>
                </form>
            </div>
        </div>
    </div>
</div>

<!-- Other page sections -->
<div> <c:import url="../layouts/homepage-cover.jsp" /></div>
<div> <c:import url="../layouts/main-sliter.jsp" /></div>
<div> <c:import url="../layouts/choose-location.jsp" /></div>
<div> <c:import url="../layouts/main-sliter2.jsp" /></div>
<!--  --><div> <c:import url="../layouts/choose-favorite-food.jsp" /></div>-->
<div> <c:import url="../layouts/popular-shop.jsp" /></div>
<div> <c:import url="../layouts/healthy.jsp" /></div>
<div> <c:import url="../layouts/delivery.jsp" /></div>
<div> <c:import url="../layouts/footer.jsp" /></div>

<!-- Bootstrap JS Bundle (includes Popper) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
    // Login button နိပ်တိုင်း modal ဖွင့်ဖို့
    document.addEventListener('DOMContentLoaded', function() {
        var loginModal = new bootstrap.Modal(document.getElementById('mymodal'));

        // menubar.jsp ထဲ Login button ကို id="loginBtn" သတ်မှတ်ထားတယ်လို့ယူထားခြင်း
        var loginBtn = document.getElementById('loginBtn');
        if(loginBtn) {
            loginBtn.addEventListener('click', function() {
                loginModal.show();
            });
        }
    });
</script>

</body>
</html>
