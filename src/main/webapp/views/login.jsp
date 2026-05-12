<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Đăng nhập</title></head>
<body>
<h2>Trang Đăng Nhập</h2>
<form action="${pageContext.request.contextPath}/auth" method="post">
    <input type="hidden" name="action" value="login">
    Tên đăng nhập: <input type="text" name="username" required><br>
    Mật khẩu: <input type="password" name="password" required><br>
    <button type="submit">Đăng nhập</button>
</form>
<p>Chưa có tài khoản?
    <a href="${pageContext.request.contextPath}/auth?action=register">Đăng ký tại đây</a>
</p>
<p style="color:red;">${error}</p>
</body>


</html>