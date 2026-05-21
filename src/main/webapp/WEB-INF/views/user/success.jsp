<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Успех</title></head>
<body>

<h1>Валидация успешно пройдена!</h1>

<p>Имя: ${userDto.name}</p>
<p>Возраст: ${userDto.age}</p>
<p>Промокод: ${userDto.promoCode}</p>
<p>Login: ${userDto.login}</p>

<a href="<c:url value='/user'/>">Назад к форме</a>
</body>
</html>