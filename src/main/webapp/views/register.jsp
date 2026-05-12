<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Đăng ký</title></head>
<body>
<h2>Trang Đăng Ký</h2>
<form action="${pageContext.request.contextPath}/auth" method="post">
    <input type="hidden" name="action" value="register">
    Tên đăng nhập: <input type="text" name="username" required><br>
    Mật khẩu: <input type="password" name="password" required><br>
    <button type="submit">Đăng ký</button>
</form>

<p>${message}</p>

<p>Đã có tài khoản?
    <a href="${pageContext.request.contextPath}/auth?action=login">Đăng nhập ngay</a>
</p>
</body>
</html>