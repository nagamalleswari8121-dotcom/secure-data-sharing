<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Privacy-Preserving Data Exchange in Federated Cloud Environments</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <style>
        body {
            background: yellowgreen;
            font-family: 'Segoe UI', sans-serif;
            color: #333;
            margin: 0;
            padding: 0;
        }

        header {
            background-color: #003366;
            color: white;
            padding: 20px 15px;
            text-align: center;
            font-size: 24px;
            font-weight: bold;
            box-shadow: 0 4px 8px rgba(0,0,0,0.2);
            position: relative;
        }

        nav {
            position: absolute;
            top: 20px;
            right: 30px;
        }

        nav a {
            color: white;
            text-decoration: none;
            margin-left: 25px;
            font-size: 18px;
            transition: all 0.3s ease;
        }

        nav a:hover {
            color: #ffcc00;
            text-decoration: underline;
        }

        .container {
            max-width: 1100px;
            margin: 60px auto 40px auto;
            padding: 0 15px;
        }

        .text-center h3 {
            font-size: 28px;
            font-weight: 600;
            color: #003366;
        }

        .text-center p {
            font-size: 16px;
            color: #555;
        }

        .feature-box {
       background-color: whitesmoke;
       border-radius: 12px; 
       box-shadow: 0 4px 15px rgba(0,0,0,0.1); 
       padding: 20px 15px; 
       margin-bottom: 20px; 
       transition: transform 0.3s, box-shadow 0.3s;
       }
        .feature-box:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 30px rgba(0,0,0,0.15);
        }

        .feature-box h4 {
            color: #003366;
            margin-bottom: 15px;
            font-weight: 600;
        }

        .feature-box p, .feature-box ul {
            color: #555;
            line-height: 1.7;
        }

        .feature-box ul {
            padding-left: 20px;
        }

        .btn {
            border-radius: 8px;
            padding: 10px 22px;
            font-size: 16px;
            font-weight: 500;
            transition: all 0.3s ease;
        }

        .btn-primary:hover { background-color: #002244; color: #fff; }
        .btn-success:hover { background-color: #004d00; color: #fff; }
        .btn-dark:hover { background-color: #111111; color: #fff; }

        .img-section img {
            max-width: 100%;
            border-radius: 15px;
            box-shadow: 0 6px 15px rgba(0,0,0,0.1);
            transition: transform 0.3s;
        }

        .img-section img:hover {
            transform: scale(1.05);
        }

        footer {
            text-align: center;
            padding: 20px;
            background-color: #003366;
            color: white;
            font-size: 15px;
            margin-top: 50px;
            box-shadow: 0 -4px 8px rgba(0,0,0,0.1);
        }

        @media (max-width: 768px) {
            nav {
                position: static;
                text-align: center;
                margin-top: 10px;
            }

            nav a {
                display: inline-block;
                margin: 10px 10px 0 10px;
            }

            .feature-box {
                padding: 20px 15px;
            }

            .text-center h3 {
                font-size: 24px;
            }

            .text-center p {
                font-size: 14px;
            }
        }
    </style>
</head>
<body>
<header>
    Privacy-Preserving Data Exchange in Federated Cloud Environments
</header>

<div class="container">
    <!-- Welcome Section -->
    <div class="text-center mb-4">
        <h3>Welcome to the Secure Cloud Data Sharing Platform</h3>
        <p class="text-muted">A Federated Cloud System with End-to-End Encryption and Blockchain-based Audit Ledger</p>
    </div>

    <!-- Action Buttons -->
    <div class="feature-box text-center">
        <h4>🚀 Get Started</h4>
        <p>
            <a href="register.jsp" class="btn btn-primary">Register Now</a>
            <a href="login.jsp" class="btn btn-success">User Login</a>
            <a href="adminlogin.jsp" class="btn btn-dark">Admin Login</a>
        </p>
    </div>

    <!-- Project Objective -->
    <div class="feature-box">
        <h4>🔐 Objective</h4>
        <p>
            The main goal of this project is to securely share sensitive data across multiple cloud environments 
            using end-to-end encryption (E2EE) and a federated authentication model. 
            It also ensures transparency and trust through an immutable blockchain-like audit trail.
        </p>
    </div>

    <!-- Key Features -->
    <div class="feature-box">
        <h4>🧩 Key Features</h4>
        <ul>
            <li><b>Enhanced Data Security:</b> Ensures sensitive information is protected during storage and sharing in cloud environments.</li>
            <li><b>End-to-End Encryption:</b> Guarantees that only intended recipients can access shared data, preventing unauthorized access.</li>
            <li><b>Seamless Multi-Cloud Integration:</b> Enables secure collaboration across multiple cloud platforms without compromising privacy.</li>
            <li><b>Audit and Transparency:</b> Maintains a tamper-proof record of all actions for accountability and trust.</li>
            <li><b>User-Friendly Interface:</b> Provides a simple and intuitive platform for both users and administrators to manage data securely.</li>
            <li><b>Blockchain-Based Verification:</b> Adds an extra layer of integrity to data operations, ensuring authenticity and traceability.</li>
            <li><b>Scalable Architecture:</b> Designed to handle increasing data and user loads efficiently in a federated cloud setup.</li>
        </ul>
    </div>

</div>

<footer>
    <p>© 2026 Secure Data Sharing Project</p>
</footer>
</body>
</html>
