<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', sans-serif;
}

body {
    height: 100vh;
    background: linear-gradient(135deg, #43cea2, #185a9d);
    display: flex;
    align-items: center;
    justify-content: center;
}

/* Card */
.register-card {
    width: 380px;
    padding: 35px;
    background: rgba(255, 255, 255, 0.15);
    backdrop-filter: blur(15px);
    border-radius: 15px;
    box-shadow: 0 15px 35px rgba(0, 0, 0, 0.3);
    text-align: center;
    color: white;
}

/* Heading */
.register-card h2 {
    margin-bottom: 25px;
    font-size: 28px;
    letter-spacing: 1px;
}

/* Input */
.register-card input {
    width: 100%;
    padding: 12px;
    margin: 12px 0;
    border: none;
    outline: none;
    border-radius: 8px;
    font-size: 15px;
}

/* Button */
.register-card button {
    width: 100%;
    padding: 12px;
    margin-top: 20px;
    background: linear-gradient(to right, #ff9966, #ff5e62);
    border: none;
    border-radius: 25px;
    color: white;
    font-size: 16px;
    cursor: pointer;
    transition: 0.3s ease;
}

.register-card button:hover {
    transform: scale(1.05);
    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.3);
}

/* Footer text */
.register-card p {
    margin-top: 15px;
    font-size: 13px;
    opacity: 0.9;
}
</style>
</head>

<body>

<div class="register-card">
    <h2>Create Account</h2>

    <form action="register" method="post">
        <input type="text" name="name" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email Address" required>
        <input type="password" name="password" placeholder="Create Password" required>

        <button type="submit">Register</button>
    </form>

    <p>Already have an account? Login</p>
</div>

</body>
</html>
