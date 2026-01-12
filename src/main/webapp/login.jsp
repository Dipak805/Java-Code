<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', sans-serif;
}

body {
    height: 100vh;
    background: linear-gradient(135deg, #667eea, #764ba2);
    display: flex;
    align-items: center;
    justify-content: center;
}

/* Card */
.login-card {
    width: 360px;
    padding: 35px;
    background: rgba(255, 255, 255, 0.15);
    backdrop-filter: blur(15px);
    border-radius: 15px;
    box-shadow: 0 15px 35px rgba(0, 0, 0, 0.3);
    text-align: center;
    color: white;
}

/* Heading */
.login-card h2 {
    margin-bottom: 25px;
    font-size: 28px;
    letter-spacing: 1px;
}

/* Input */
.login-card input {
    width: 100%;
    padding: 12px;
    margin: 12px 0;
    border: none;
    outline: none;
    border-radius: 8px;
    font-size: 15px;
}

/* Button */
.login-card button {
    width: 100%;
    padding: 12px;
    margin-top: 20px;
    background: #00c6ff;
    background: linear-gradient(to right, #00c6ff, #0072ff);
    border: none;
    border-radius: 25px;
    color: white;
    font-size: 16px;
    cursor: pointer;
    transition: 0.3s ease;
}

.login-card button:hover {
    transform: scale(1.05);
    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.3);
}

/* Footer text */
.login-card p {
    margin-top: 15px;
    font-size: 13px;
    opacity: 0.9;
}
</style>
</head>

<body>

<div class="login-card">
    <h2>Welcome Back</h2>

    <form action="login" method="post">
        <input type="email" name="email" placeholder="Enter Email" required>
        <input type="password" name="password" placeholder="Enter Password" required>
        <button type="submit">Login</button>
    </form>

    <p>Secure Login System</p>
</div>

</body>
</html>
