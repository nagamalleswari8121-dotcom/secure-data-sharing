<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(135deg, #004d4d, #006666, #008080);
            margin: 0;
            padding: 0;
            display: flex;
            flex-direction: column;
            min-height: 100vh;
        }

        header {
            background-color: cyan;
            color: #c82333;
            padding: 15px 0;
            text-align: center;
            font-size: 22px;
            font-weight: 600;
            letter-spacing: 1px;
            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.3);
        }

        footer {
            background-color: cyan;
            color: #c82333;
            text-align: center;
            padding: 12px 0;
            position: relative;
            bottom: 0;
            width: 100%;
            margin-top: auto;
            font-size: 14px;
            letter-spacing: 0.5px;
        }

        .container {
            max-width: 450px;
            margin: 60px auto;
            background-color: #ffffff;
            padding: 30px 25px;
            border-radius: 15px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
        }

        h2 {
            text-align: center;
            color: #003366;
            margin-bottom: 25px;
        }

        form label {
            font-weight: 500;
            margin-top: 10px;
        }

        form input {
            width: 100%;
            padding: 10px 12px;
            margin-top: 5px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 8px;
            box-sizing: border-box;
            transition: border 0.3s;
        }

        form input:focus {
            border-color: #003366;
            outline: none;
        }

        button {
            width: 100%;
            background-color: #003366;
            color: white;
            padding: 10px;
            font-size: 16px;
            font-weight: 500;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            transition: background 0.3s;
        }

        button:hover {
            background-color: #002244;
        }

        .alert {
            padding: 12px 15px;
            border-radius: 8px;
            margin-top: 15px;
            text-align: center;
            font-weight: 500;
        }

        .alert-success {
            background-color: #d4edda;
            color: #155724;
        }

        .alert-error {
            background-color: #f8d7da;
            color: #721c24;
        }

        .links {
            text-align: center;
            margin-top: 15px;
        }

        .links a {
            text-decoration: none;
            color: #003366;
            margin: 0 10px;
            font-weight: 500;
        }

        .links a:hover {
            text-decoration: underline;
        }

        .error-msg {
            color: red;
            font-size: 14px;
            margin-top: -10px;
            margin-bottom: 10px;
            display: none;
        }

        @media (max-width: 500px) {
            .container {
                margin: 40px 20px;
                padding: 25px 20px;
            }
        }
    </style>
</head>
<body>

<header>
    Privacy-Preserving Data Exchange in Federated Cloud Environments
</header>

<div class="container">
    <h2>Register</h2>
    <!-- Success or Error Messages -->
    <%
        Boolean registered = (Boolean) request.getAttribute("registered");
        if (registered != null && registered) {
    %>
        <div class="alert alert-success">✅ Registration successful! Wait for admin approval.</div>
    <%
        }

        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <div class="alert alert-error">❌ <%= error %></div>
    <%
        }
    %>

    <form id="registerForm" action="${pageContext.request.contextPath}/RegisterServlet" method="post">
        <label>Username</label>
        <input name="username" required/>

        <label>Email</label>
        <input name="email" type="email" id="email" required/>
        <div class="error-msg" id="emailError">❌ Enter a valid email containing '@'</div>

        <label>Password</label>
        <input name="password" type="password" id="password" required
       pattern="(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&])[A-Za-z\d@$!%*#?&]{8,}"/>

        <div class="error-msg" id="passwordError">
            ❌ Password must be at least 8 characters long, contain letters, numbers, and one special symbol.
        </div>

        <button type="submit">Register</button>
    </form>

    <div class="links">
        <p>
            <a href="${pageContext.request.contextPath}/login.jsp">Login</a> | 
            <a href="index.jsp">Back to Home</a>
        </p>
    </div>
</div>

<footer>
    &copy; 2025 Secure Cloud Data Sharing | All Rights Reserved
</footer>

<script>
    document.getElementById('registerForm').addEventListener('submit', function (e) {
        let email = document.getElementById('email').value;
        let password = document.getElementById('password').value;
        let emailError = document.getElementById('emailError');
        let passwordError = document.getElementById('passwordError');
        let valid = true;

        // Email validation
        if (!email.includes('@')) {
            emailError.style.display = 'block';
            valid = false;
        } else {
            emailError.style.display = 'none';
        }

        // Password validation
        let pwdPattern = /^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&])[A-Za-z\d@$!%*#?&]{8,}$/;
        if (!pwdPattern.test(password)) {
            passwordError.style.display = 'block';
            valid = false;
        } else {
            passwordError.style.display = 'none';
        }

        if (!valid) {
            e.preventDefault();
        }
    });
</script>

</body>
</html>
