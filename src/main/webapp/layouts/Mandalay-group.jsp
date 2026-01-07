<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />

<!--====================== Menubar ======================= -->

<!--====================== Dashboard / Shop ================= -->
<div id="shop-content"></div>

<!--====================== Login ========================= -->
<script>
// Page load မှာ auto load dashboard content
window.addEventListener('DOMContentLoaded', (event) => {
    fetch('${pageContext.request.contextPath}/dashboard')
        .then(response => response.text())
        .then(html => {
            document.getElementById('shop-content').innerHTML = html;
        })
        .catch(err => console.error('Error loading dashboard:', err));
});
</script>
