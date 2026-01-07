<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />
<c:import url="../layouts/mdy-menubar.jsp" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Stock Management</title>
</head>
<body>

<div class="container mt-4">
    <div class="row">

        <!-- ================= Stock Form ================= -->
        <div class="col-md-3">
            <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">${stock == null ? "Add Stock" : "Edit Stock"}</h5>

            <form action="${pageContext.request.contextPath}/stock"
                  method="post">

                <input type="hidden" name="id" value="${stock.id}">

                <!-- Product Dropdown -->
                <div class="mb-3">
                    <label class="form-label">Product</label>
                    <select name="product_id" class="form-control" required>
                        <option value="">-- Select Product --</option>
                        <c:forEach var="p" items="${products}">
                            <option value="${p.id}"
                                ${stock != null && stock.productId == p.id ? "selected" : ""}>
                                ${p.name}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <!-- Insert Quantity -->
                <div class="mb-2">
                    <label class="form-label">Insert Quantity</label>
                    <input type="number" name="insertQty" class="form-control"
                           value="${stock != null ? stock.insertQty : ''}" required>
                </div>

                <!-- Remaining Quantity -->
                <div class="mb-2">
                    <label class="form-label">Remaining Quantity</label>
                    <input type="number" name="remainQty" class="form-control"
                           value="${stock != null ? stock.remainQty : ''}" required>
                </div>

                <!-- Price -->
                <div class="mb-2">
                    <label class="form-label">Price</label>
                    <input type="number" step="0.01" name="price" class="form-control"
                           value="${stock != null ? stock.price : ''}" required>
                </div>

                <!-- Cost -->
                <div class="mb-2">
                    <label class="form-label">Cost</label>
                    <input type="number" step="0.01" name="cost" class="form-control"
                           value="${stock != null ? stock.cost : ''}" required>
                </div>

                <!-- Insert Date -->
                <div class="mb-2">
                    <label class="form-label">Insert Date</label>
                    <input type="date" name="insertDate" class="form-control"
                           value="${stock != null ? stock.insertDate : ''}" required>
                </div>

                <!-- Expiry Date -->
                <div class="mb-2">
                    <label class="form-label">Expiry Date</label>
                    <input type="date" name="expiryDate" class="form-control"
                           value="${stock != null ? stock.expiryDate : ''}">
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
                <button type="submit"  class="btn btn-confirm" > ${stock == null ? "Add" : "Update"} </button>
                <a href="${pageContext.request.contextPath}/stock?action=list"
                   class="btn" style="background:#5b5b5b;color:#fff;padding:8px 18px;border-radius:6px;">Cancel</a>
            </form>
        </div>
         <!-- ================= Stock List ================= -->
    <div class="col-md-9">
        <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">Stock List</h5>

        <table class="table table-bordered table-striped">
            <thead>
                <tr>
                    <th>No</th>
                    <th>Product</th>
                    <th>Insert Qty</th>
                    <th>Remaining Qty</th>
                    <th>Price</th>
                    <th>Cost</th>
                    <th>Insert Date</th>
                    <th>Expiry Date</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="s" items="${stocks}" varStatus="loop">
                    <tr>
                        <td>${loop.index + 1}</td>
                        <td>
                            <c:forEach var="p" items="${products}">
                                <c:if test="${p.id == s.productId}">
                                    ${p.name}
                                </c:if>
                            </c:forEach>
                        </td>
                        <td>${s.insertQty}</td>
                        <td>${s.remainQty}</td>
                        <td>${s.price}</td>
                        <td>${s.cost}</td>
                        <td>${s.insertDate}</td>
                        <td>${s.expiryDate}</td>
                        <td>
                            <a href="stock?action=edit&id=${s.id}" class="btn" style="background:#f87b28;color:#fff;padding:3px 12px;border-radius:6px;">Edit</a>
                            <a href="stock?action=delete&id=${s.id}" class="btn btn-danger btn-sm"
                               onclick="return confirm('Delete this stock?');">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>

            <tfoot>
                <tr>
                    <td colspan="9">
                        Total Stocks: ${stocks != null ? stocks.size() : 0}
                    </td>
                </tr>
            </tfoot>
        </table>
    </div>
        
    </div>

   
</div>

<c:import url="../layouts/footer.jsp" />
</body>
</html>
