<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(135deg, #004d4d, #006666, #008080);
            margin: 0;
            padding: 0;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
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

        .login-container {
            max-width: 400px;
            width: 100%;
            background-color: #ffffff;
            padding: 30px 25px;
            border-radius: 15px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.2);
            text-align: center;
            margin: auto;
            margin-top: 60px;
            margin-bottom: 60px;
        }

        h2 {
            color: #003366;
            margin-bottom: 25px;
            font-weight: 600;
        }

        form label {
            display: block;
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

        .links {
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

        @media (max-width: 500px) {
            .login-container {
                padding: 20px 15px;
                margin-top: 30px;
                margin-bottom: 30px;
            }
        }
    </style>
</head>
<body>

<header>
    Privacy-Preserving Data Exchange in Federated Cloud Environments
</header>

<div class="login-container">
    <h2>Login</h2>
    <form action="${pageContext.request.contextPath}/LoginServlet" method="post">
        <label>Username</label>
        <input name="username" required/>

        <label>Password</label>
        <input name="password" type="password" required/>

        <button type="submit">Login</button>
    </form>

    <div class="links">
        <p>
            <a href="register.jsp">Register</a> | 
            <a href="index.jsp">Home</a>
        </p>
    </div>
</div>

<footer>
    @C 2026 Secure Cloud Data Sharing | All Rights Reserved
</footer>

</body>
</html>
