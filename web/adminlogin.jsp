<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(135deg, #3F0D53, #6D1B7B, #A62F9D);
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            margin: 0;
        }

        header {
            background-color: cyan;
            color: red;
            text-align: center;
            padding: 15px 0;
            font-size: 22px;
            font-weight: 600;
            letter-spacing: 1px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.3);
        }

        footer {
            background-color: cyan;
            color: red;
            text-align: center;
            padding: 12px 0;
            margin-top: auto;
            font-size: 14px;
            letter-spacing: 0.5px;
            box-shadow: 0 -3px 8px rgba(0, 0, 0, 0.3);
        }

        .login-container {
            width: 100%;
            max-width: 400px;
            background-color: #ffffff;
            border-radius: 15px;
            padding: 30px 25px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.25);
            text-align: center;
            margin: 60px auto;
        }

        h3 {
            font-weight: 600;
            color: #003366;
            margin-bottom: 25px;
        }

        form .form-control {
            border-radius: 8px;
            padding: 10px 12px;
            border: 1px solid #ccc;
            transition: border 0.3s;
        }

        form .form-control:focus {
            border-color: #003366;
            outline: none;
            box-shadow: none;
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
            font-weight: 500;
        }

        .links a:hover {
            text-decoration: underline;
        }

        @media (max-width: 500px) {
            .login-container {
                padding: 20px 15px;
                margin: 40px 15px;
            }
        }
    </style>
</head>
<body>

<header>
Privacy-Preserving Data Exchange in Federated Cloud Environments</header>

<div class="login-container">
    <h3>Admin Login</h3>
    <form action="AdminLoginServlet" method="post">
        <div class="mb-3 text-start">
            <label class="form-label">Username</label>
            <input type="text" name="username" class="form-control" required>
        </div>
        <div class="mb-3 text-start">
            <label class="form-label">Password</label>
            <input type="password" name="password" class="form-control" required>
        </div>
        <button type="submit">Login</button>
    </form>
    <div class="links text-center mt-3">
        <a href="index.jsp">Back to Home</a>
    </div>
</div>

<footer>
    &copy; 2026 Secure Cloud Data Sharing | Admin Portal
</footer>

</body>
</html>
