<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:import url="../layouts/headerlinks.jsp" />
<c:import url="../layouts/user-menubar.jsp" />

<body>

<div class="container">
        <div class="row">
              <!-- ================= Product List ================= -->
        <div class="col-md-10 mt-5 mx-auto">
            <h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">Order List</h5>
            
            <div class="d-flex justify-content-between mt-3 mb-3">
			    <p class="mb-0">Date: ${orderDate}</p>
			    <p class="mb-0">Customer: ${username}</p>
			</div>
            
            <table class="table table-bordered table-striped">
                <thead>
				<tr>
				    <th>No</th>
				    <th>Image</th>
				    <th>Name</th>
				    <th>Quantity</th>
				    <th>Price</th>
                    <th>Sub Total</th>
				</tr>
				</thead>
				<tbody>
				<c:forEach items="${cartList}" var="c" varStatus="i">
				<tr>
				    <td>${i.index+1}</td>
				
				    <td>
				       <img src="data:image/jpeg;base64,${c.imageBase64}" width="60" height="60">

				    </td>
				
				    <td>${c.productName}</td>
				    <td>${c.qty}</td>
				    <td>${c.price}</td>
				    <td>${c.calculatedSubTotal}</td>

				</tr>
				</c:forEach>
				</tbody>

					
					<tfoot>
					<tr>
					    <td colspan="5">Total</td>
					    <td>${total}</td>
					</tr>
					</tfoot>

            </table>

			<form action="${pageContext.request.contextPath}/order-submit" method="post">
			
			    <div class="mb-3 w-50">
			        <label class="form-label">Payment Type</label>
			
			        <select name="payment_id" class="form-control" required>
			            <option value="">-- Select Payment --</option>
			
			            <c:forEach items="${paymentList}" var="p">
			                <option value="${p.id}">
			                    ${p.method}
			                </option>
			            </c:forEach>
			        </select>
			    </div>
			
			    <style>
			    .btn-confirm {
			        background-color: #f87b28;
			        color: #fff;
			        border-radius: 6px;
			        transition: background-color 0.3s ease;
			    }
			
			    .btn-confirm:hover {
			        background-color: #ff9c50;
			    }
			</style>

				<button type="submit" class="btn btn-confirm">Confirm</button>
			</form>
            
            </div>
        </div>
        </div>
    </div>
 
</body>
