<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Login | ClothingStore</title>
<style>
/* Same CSS as register.jsp */
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: 'Segoe UI', sans-serif;
}

body {
	background: radial-gradient(circle at top right, #1e293b, #0f172a);
	height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	color: #f8fafc;
}

.auth-card {
	background: rgba(30, 41, 59, 0.7);
	backdrop-filter: blur(12px);
	border: 1px solid rgba(255, 255, 255, 0.1);
	padding: 40px;
	border-radius: 16px;
	width: 400px;
	box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.5);
}

h2 {
	text-align: center;
	margin-bottom: 10px;
}

.subtitle {
	color: #94a3b8;
	text-align: center;
	margin-bottom: 30px;
	font-size: 14px;
}

.form-group {
	margin-bottom: 20px;
}

label {
	display: block;
	font-size: 13px;
	color: #94a3b8;
	margin-bottom: 6px;
}

input {
	width: 100%;
	padding: 12px;
	background: rgba(15, 23, 42, 0.6);
	border: 1px solid #334155;
	border-radius: 8px;
	color: #fff;
	outline: none;
}

.btn-primary {
	width: 100%;
	padding: 12px;
	background-color: #f59e0b;
	color: #0f172a;
	border: none;
	border-radius: 8px;
	font-weight: 600;
	cursor: pointer;
}

.footer-text {
	margin-top: 25px;
	text-align: center;
	font-size: 14px;
	color: #94a3b8;
}

.footer-text a {
	color: #f59e0b;
	text-decoration: none;
	font-weight: 600;
}
</style>
</head>
<body>
	<div class="auth-card">
		<h2>Welcome back</h2>
		<p class="subtitle">Enter your credentials to access your account</p>
		<form action="login" method="post">
			<div class="form-group">
				<label>Email address</label><input type="email" name="uEmail"
					required>
			</div>
			<div class="form-group">
				<label>Password</label><input type="password" name="uPass" required>
			</div>
			<button type="submit" class="btn-primary">Sign in →</button>
		</form>
		<p class="footer-text">
			New here? <a href="register">Create account</a>
		</p>
	</div>
</body>
</html>