<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!--===================== Registration Modal ==================-->
<div class="modal fade" id="mymodal1" data-bs-backdrop="static" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable modal-lg">
        <div class="modal-content p-3">

            <!-- Header -->
            <div class="modal-header border-bottom-0">
                <h4 class="modal-title fw-bold">Registration Form</h4>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>

            <!-- Body -->
            <div class="modal-body">
                <form action="${pageContext.request.contextPath}/user" method="post" class="row g-3">

                    <div class="col-md-6">
                        <label for="userName" class="form-label">Username *</label>
                        <input type="text" name="userName" id="userName" class="form-control" placeholder="Your Username" required>
                    </div>

                    <div class="col-md-6">
                        <label for="email" class="form-label">Email *</label>
                        <input type="email" name="email" id="email" class="form-control" placeholder="Your email address" required>
                    </div>

                    <div class="col-md-6">
                        <label for="password" class="form-label">Password *</label>
                        <input type="password" name="password" id="password" class="form-control" placeholder="Your Password" required>
                    </div>

                    <!-- Footer -->
                    <div class="modal-footer border-top-0 justify-content-between">
                        <button type="submit" class="btn btn-success">Register</button>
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
    var regModal = new bootstrap.Modal(document.getElementById('mymodal1'));
    regModal.show();
</script>

</body>
</html>
