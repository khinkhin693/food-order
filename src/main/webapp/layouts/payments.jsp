<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />
<c:import url="../layouts/mdy-menubar.jsp" />

<div class="container mt-4">
<div class="row">
<div class="col-md-4">
	<h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">${payment != null ? "Edit Payment" : "Add Payment"}</h5>
	
	<form action="${pageContext.request.contextPath}/payment" method="post">
		<input type="hidden" name="id" value="${payment.id}">
		
		<label for="name" class="form-label">Method</label>
		<input class="form-control mb-2" name="method" value="${payment.method}" required>
		
		<label for="name" class="form-label">Description</label>
		<input class="form-control mb-2" name="description" value="${payment.description}" required>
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
		<button type="submit"  class="btn btn-confirm"> Add</button>
		<a href="payment" class="btn" style="background:#5b5b5b;color:#fff;padding:8px 18px;border-radius:6px;">Cancel</a>
	</form>
</div>
<div class="col-md-8">
<h5 style="background:#5b5b5b;color:#fff;padding:10px 15px;border-radius:8px;">Payment List</h5>
	<table class="table table-bordered">
	<thead>
		<tr>
			<th>No</th>
			<th>Method</th>
			<th>Description</th>
			<th>Action</th>
		</tr>
	</thead>
	<tbody>
	<c:forEach items="${payments}" var="p" varStatus="s">
		<tr>
			<td>${s.index+1}</td>
			<td>${p.method}</td>
			<td>${p.description}</td>
			<td>
				<a href="payment?action=edit&id=${p.id}" class="btn" style="background:#f87b28;color:#fff;padding:3px 12px;border-radius:6px;">Edit</a>
				<a href="payment?action=delete&id=${p.id}" class="btn btn-danger btn-sm"
				   onclick="return confirm('Delete?')">Delete</a>
			</td>
		</tr>
	</c:forEach>
	</tbody>
	<tfoot>
       <tr>
           <td colspan="2">Total Count</td>
           <td colspan="2">${payments != null ? payments.size() : 0}</td>
       </tr>
    </tfoot>
	</table>
</div>
</div>
	

</div>
<br><br><br>

<c:import url="../layouts/footer.jsp" />
