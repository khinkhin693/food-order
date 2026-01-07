<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!--===================== Login Modal ==================-->
<div class="modal fade" id="loginModal" data-bs-backdrop="static" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable modal-lg">
        <div class="modal-content p-3">
            
            <!-- Header -->
            <div class="modal-header border-bottom-0">
                <h4 class="modal-title fw-bold">Login Form</h4>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>

            <!-- Body -->
            <div class="modal-body">
                <form action="${pageContext.request.contextPath}/login?mode=checkLogin" method="post">


                    <div class="col-md-6">
                        <label for="userName" class="form-label">Email *</label>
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

<!-- Bootstrap JS Bundle (includes Popper) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
    // Page load အချိန်မှာ modal ကို auto show
    var loginModal = new bootstrap.Modal(document.getElementById('loginModal'));
    loginModal.show();
</script>

</body>
</html>
