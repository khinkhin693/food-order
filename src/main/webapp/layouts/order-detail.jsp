<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h4>Order Detail</h4>

<p><b>Order No:</b> ${order.order_no}</p>
<p><b>User ID:</b> ${order.user_id}</p>
<p><b>Date:</b> ${order.order_date}</p>
<p><b>Total:</b> ${order.final_total} Ks</p>

<table class="table table-bordered">
    <thead>
        <tr>
            <th>No</th>
            <th>Product ID</th>
            <th>Qty</th>
            <th>Unit Price</th>
            <th>Sub Total</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="d" items="${details}" varStatus="i">
            <tr>
                <td>${i.index + 1}</td>
                <td>${d.product_id}</td>
                <td>${d.qty}</td>
                <td>${d.unit_price}</td>
                <td>${d.sub_total}</td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>