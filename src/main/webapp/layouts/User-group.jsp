<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:import url="../layouts/headerlinks.jsp" />

<!--====================== Menubar ======================= -->
<div> <c:import url="../layouts/user-menubar.jsp" /></div> 

<!-- Shop content placeholder -->
<div id="shop-content"></div>

<!--======================= footer ======================= -->
<div> <c:import url="../layouts/footer.jsp" /></div>

<script>
// Page load မှာ auto load Shop content
window.addEventListener('DOMContentLoaded', (event) => {
    // Shop content ကို /card URL ကနေ load
    fetch('${pageContext.request.contextPath}/card')
        .then(response => response.text())
        .then(html => {
            document.getElementById('shop-content').innerHTML = html;
        })
        .catch(err => console.error('Error loading shop:', err));
});
</script>
