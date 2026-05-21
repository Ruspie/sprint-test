<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Ошибка</title></head>
<body>
<h1>Произошла системная ошибка</h1>
<p style="color: red;">${errorMessage}</p>
<a href="<c:url value="/user"/>">Назад к форме</a>
</body>
</html>