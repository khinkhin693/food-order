<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Category Management</title>
</head>
<body>
<c:import url="../layouts/mdy-menubar.jsp" />

<div class="container mt-4">
    <div class="row">
        <!-- ====== Category Form ====== -->
        <div class="col-md-4">
            <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">
    			${category != null ? "Edit Category" : "Add Category"}
			</h5>
				<form action="${pageContext.request.contextPath}/category" method="post">
                <input type="hidden" name="id" value="${category.id}">

                <div class="mb-3">
                    <label for="name" class="form-label">Name</label>
                    <input type="text" id="name" name="name" class="form-control"  value="${category.name}" required>
                </div>

                <div class="mb-3">
                    <label for="description" class="form-label">Description</label>
                    <input type="text" id="description" name="description" class="form-control" value="${category.description}" required>
                </div>

                <div class="mb-3"> 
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
                    <button type="submit"class="btn btn-confirm"> ${category != null ? "Update" : "Add"}</button>

                    <a href="category?action=list" class="btn" style="background:#5b5b5b;color:#fff;padding:8px 18px;border-radius:6px;">Cancel</a>
                </div>
            </form>
        </div>

        <!-- ====== Category List ====== -->
        <div class="col-md-8">
            <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;"> Category List </h5>
            <table class="table table-bordered table-striped">
                <thead>
                    <tr>
                        <th>No</th>
                        <th>Name</th>
                        <th>Description</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
				<c:forEach var="cat" items="${categories}" varStatus="status">
				    <tr>
				        <td>${status.index + 1}</td>
				        <td>${cat.name}</td>
				        <td>${cat.description}</td>
				        <td>
				            <a href="category?action=edit&id=${cat.id}" class="btn" style="background:#f87b28;color:#fff;padding:3px 12px;border-radius:6px;">Edit</a>
				            <a href="category?action=delete&id=${cat.id}" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure?');">Delete</a>
				        </td>
				    </tr>
				</c:forEach>
				</tbody>
                <tfoot>
                    <tr>
                        <td colspan="2">Total Count</td>
                        <td colspan="2">${categories != null ? categories.size() : 0}</td>
                    </tr>
                </tfoot>
            </table>
            <br><br>
        </div>
        
    </div>
</div>

<c:import url="../layouts/footer.jsp" />
</body>
</html>
