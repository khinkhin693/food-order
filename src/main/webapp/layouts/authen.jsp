<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Authentication Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
</head>
<body>

<c:import url="../layouts/mdy-menubar.jsp" />

<div class="container mt-4">
    <div class="row">

        <!-- ================= Authen Form ================= -->
        <div class="col-md-4">
           <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">${authen == null ? "Add User" : "Edit User"}</h5>

            <form action="${pageContext.request.contextPath}/authen"
                  method="post">

                <input type="hidden" name="id" value="${authen.id}">

                <!-- Username -->
                <div class="mb-2">
                    <label class="form-label">Username</label>
                    <input type="text" name="userName" class="form-control"
                           value="${authen.userName}" required>
                </div>

                <!-- Email -->
                <div class="mb-2">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control"
                           value="${authen.email}" required>
                </div>

                <!-- Password -->
                <div class="mb-2">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control" value="${authen.password }"
                           required>
                </div>

                <!-- Role -->
                <div class="mb-2">
                    <label class="form-label">Role</label>
                    <select name="role" class="form-control" required>
                        <option value="USER" ${authen != null && authen.role == 'USER' ? 'selected' : ''}>USER</option>
                        <option value="ADMIN" ${authen != null && authen.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
                    </select>
                </div>
                <style>
				    .btn-confirm {
				        background-color: #f87b28;
				        color: #fff;
				        border-radius: 6px;
				        padding:8px 18px;
				        transition: background-color 0.3s ease;
				    }
				
				    .btn-confirm:hover {
				    	color:#fff;
				        background-color: #e63f52;
				    }
				</style>
                <button type="submit"  class="btn btn-confirm" > ${authen == null ? "Add" : "Update"} </button>

                <a href="${pageContext.request.contextPath}/authen?action=list"
                   class="btn" style="background:#5b5b5b;color:#fff;padding:8px 18px;border-radius:6px;">Cancel</a>
            </form>
        </div>

        <!-- ================= Authen List ================= -->
        <div class="col-md-8">
              <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">User List</h5>

            <table class="table table-bordered table-striped">
                <thead>
                    <tr>
                        <th>No</th>
                        <th>Username</th>
                        <th>Email</th>
                        <th>Role</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="a" items="${authens}" varStatus="s">
                    <tr>
                        <td>${s.index + 1}</td>
                        <td>${a.userName}</td>
                        <td>${a.email}</td>
                        <td>${a.role}</td>
                        <td>
                            <a href="authen?action=edit&id=${a.id}" class="btn" style="background:#f87b28;color:#fff;padding:3px 12px;border-radius:6px;">Edit</a>
                            <a href="authen?action=delete&id=${a.id}" class="btn btn-danger btn-sm"
                               onclick="return confirm('Delete this authen?');">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
                <tfoot>
                    <tr>
                        <td colspan="2">Total Authens:</td>
                        <td colspan="3">${authens != null ? authens.size() : 0}</td>
                    </tr>
                </tfoot>
            </table>
        </div>

    </div>
</div>

<br><br><br>
<c:import url="../layouts/footer.jsp" />
<script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
</body>
</html>
