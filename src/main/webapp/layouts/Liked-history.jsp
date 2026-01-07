<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:import url="../layouts/headerlinks.jsp" />
<c:import url="../layouts/user-menubar.jsp" />
<div class="container mt-4">
    <h4>Your Liked Products</h4>
    <br><br>
    <div class="row">
        <c:forEach var="p" items="${likedProducts}">
            <div class="col-md-2 mb-4">
				<div class="card h-80 shadow-sm" style="border-radius:20px;">
				    <c:if test="${p.image != null}">
				        <img src="${pageContext.request.contextPath}/product-image?id=${p.id}" 
				             class="card-img-top" style="height:130px; object-fit:cover; border-radius:20px;">
				    </c:if>
				    <div class="card-body">
				        <h6>${p.name}</h6>
				        <p>${p.price} Ks</p>
				    </div>
				</div>

            </div>
        </c:forEach>
    </div>
</div>
