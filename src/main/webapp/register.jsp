<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Sign Up | ClothingStore</title>
<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: 'Segoe UI', sans-serif;
}

body {
	background: radial-gradient(circle at top right, #1e293b, #0f172a);
	min-height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	color: #f8fafc;
	padding: 20px;
}

.auth-card {
	background: rgba(30, 41, 59, 0.7);
	backdrop-filter: blur(12px);
	border: 1px solid rgba(255, 255, 255, 0.1);
	padding: 40px;
	border-radius: 16px;
	width: 100%;
	max-width: 450px;
	box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.5);
}

h2 {
	margin-bottom: 20px;
	text-align: center;
}

.form-group {
	margin-bottom: 15px;
	text-align: left;
}

label {
	display: block;
	font-size: 13px;
	color: #94a3b8;
	margin-bottom: 6px;
}

input, textarea {
	width: 100%;
	padding: 12px;
	background: rgba(15, 23, 42, 0.6);
	border: 1px solid #334155;
	border-radius: 8px;
	color: #fff;
	outline: none;
}

input:focus {
	border-color: #f59e0b;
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
	margin-top: 10px;
}

.footer-text {
	margin-top: 20px;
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
		<h2>Create Account</h2>
		<form action="register" method="post">
			<div class="form-group">
				<label>Full Name</label><input type="text" name="uName" required>
			</div>
			<div class="form-group">
				<label>Email</label><input type="email" name="uEmail" required>
			</div>
			<div class="form-group">
				<label>Password</label><input type="password" name="uPass" required>
			</div>
			<div class="form-group">
				<label>Phone</label><input type="text" name="uPhone">
			</div>
			<div class="form-group">
				<label>Address</label>
				<textarea name="uAddress"></textarea>
			</div>
			<button type="submit" class="btn-primary">Sign up →</button>
		</form>
		<p class="footer-text">
			Already a member? <a href="login">Sign in</a>
		</p>
	</div>
</body>
</html>