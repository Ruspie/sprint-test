<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Регистрация</title>
    <style>.error {
        color: red;
    }</style>
</head>
<body>
<h2>Форма пользователя</h2>
<form:form action="/user" modelAttribute="userDto" method="post">
    <div>
        <label>Имя:</label>
        <form:input path="name"/>
        <form:errors path="name" cssClass="error"/>
    </div>
    <br/>
    <div>
        <label>Возраст:</label>
        <form:input path="age" type="number"/>
        <form:errors path="age" cssClass="error"/>
    </div>
    <br/>
    <div>
        <label>Промокод:</label>
        <form:input path="promoCode"/>
        <form:errors path="promoCode" cssClass="error"/>
    </div>
    <br/>
    <div>
        <label>Login:</label>
        <form:input path="login"/>
        <form:errors path="login" cssClass="error"/>
    </div>
    <br/>
    <button type="submit">Отправить</button>
</form:form>
</body>
</html>