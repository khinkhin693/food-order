<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Product Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
</head>
<body>

<c:import url="../layouts/mdy-menubar.jsp" />

<div class="container mt-4">
    <div class="row">

        <!-- ================= Product Form ================= -->
        <div class="col-md-4">
        <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">
            ${product == null ? "Add Product" : "Edit Product"}</h5>

            <form action="${pageContext.request.contextPath}/product"
                  method="post" enctype="multipart/form-data">

                <input type="hidden" name="id" value="${product.id}">

                <!-- Product Name -->
                <div class="mb-3">
                    <label class="form-label">Product Name</label>
                    <input type="text" name="name" class="form-control"
                           value="${product.name}" required>
                </div>
                
				<!-- Product Barcode -->
				<div class="mb-3">
				    <label class="form-label">Barcode</label>
				    <input type="text" name="barcode" class="form-control"
				           value="${product != null ? product.barcode : ''}" required>
				</div>
				
                <!-- Category Dropdown -->
                <div class="mb-3">
                    <label class="form-label">Category</label>
                    <select name="category_id" class="form-control" required>
                        <option value="">-- Select Category --</option>
                        <c:forEach var="c" items="${categories}">
                            <option value="${c.id}" ${product != null && product.categoryId == c.id ? "selected" : ""}>
                                ${c.name}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <!-- Image -->
                <div class="mb-3">
                    <label class="form-label">Product Image</label>
                    <input type="file" name="image" class="form-control" accept="image/*">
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
                <button type="submit" class="btn btn-confirm"> ${product == null ? "Add" : "Update"} </button>

                <a href="${pageContext.request.contextPath}/product?action=list"
                   class="btn" style="background:#5b5b5b;color:#fff;padding:8px 18px;border-radius:6px;">Cancel</a>
            </form>
        </div>

        <!-- ================= Product List ================= -->
        <div class="col-md-8">
            <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">Product List</h5>

            <table class="table table-bordered table-striped">
                <thead>
				<tr>
				    <th>No</th>
				    <th>Image</th>
				    <th>Name</th>
				    <th>Category</th>
				    <th>Quantity</th>
				    <th>Price</th>
				    <th>Action</th>
				</tr>
				</thead>
				<tbody>
				<c:forEach var="p" items="${products}" varStatus="s">
				<tr>
				    <td>${s.index + 1}</td>
				    <td>
				        <c:if test="${p.image != null}">
				            <img src="${pageContext.request.contextPath}/product-image?id=${p.id}" width="60" height="60"
				                 style="object-fit:cover;border-radius:5px;">
				        </c:if>
				    </td>
				    <td>${p.name}</td>
				    <td>${p.categoryName}</td>
				    <td>${p.totalQty}</td>
					<td>${p.price}</td>
				    <td>
				        <a href="product?action=edit&id=${p.id}" class="btn" style="background:#f87b28;color:#fff;padding:3px 12px;border-radius:6px;">Edit</a>
				        <a href="product?action=delete&id=${p.id}" class="btn btn-danger btn-sm"
				           onclick="return confirm('Delete this product?');">Delete</a>
				    </td>
				</tr>
				</c:forEach>
				</tbody>


                <tfoot>
                    <tr>
                        <td colspan="2">
                            Total Products: 
                        </td>
                        <td>
                        	${products != null ? products.size() : 0}
                        </td>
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
