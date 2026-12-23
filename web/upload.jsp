<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Upload File</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #f093fb, #f5576c);
            margin: 0;
            padding: 0;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        header {
            background-color: #003366;
            color: white;
            text-align: center;
            padding: 18px 0;
            font-size: 22px;
            font-weight: bold;
            box-shadow: 0 4px 8px rgba(0,0,0,0.2);
            letter-spacing: 1px;
        }

        main {
            flex: 1;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .upload-container {
            background-color: #fff;
            width: 400px;
            padding: 30px 40px;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            text-align: center;
        }

        h2 {
            color: #2c3e50;
            margin-bottom: 25px;
        }

        form {
            display: flex;
            flex-direction: column;
            gap: 15px;
        }

        label {
            text-align: left;
            font-weight: bold;
            color: #333;
            margin-bottom: 5px;
        }

        input[type="text"],
        input[type="file"] {
            border: 1px solid #ccc;
            border-radius: 8px;
            padding: 10px;
            font-size: 15px;
            outline: none;
            transition: border 0.3s;
        }

        input[type="text"]:focus,
        input[type="file"]:focus {
            border-color: #3498db;
        }

        button {
            background-color: #3498db;
            color: white;
            border: none;
            border-radius: 8px;
            padding: 10px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: background-color 0.3s, transform 0.2s;
        }

        button:hover {
            background-color: #1d6fa5;
            transform: scale(1.05);
        }

        .back-link {
            margin-top: 20px;
        }

        .back-link a {
            text-decoration: none;
            color: #3498db;
            font-weight: bold;
            transition: color 0.3s;
        }

        .back-link a:hover {
            color: #1d6fa5;
            text-decoration: underline;
        }

        footer {
            text-align: center;
            background-color: #003366;
            color: white;
            padding: 8px 0;
            font-size: 14px;
            box-shadow: 0 -4px 8px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>

    <header>
        Privacy-Preserving Data Exchange in Federated Cloud Environments
    </header>

    <main>
        <div class="upload-container">
            <h2>Upload File</h2>
            <form action="UploadServlet" method="post" enctype="multipart/form-data">
                <label>Title:</label>
                <input type="text" name="title" placeholder="Enter file title" required/>

                <label>File:</label>
                <input type="file" name="file" required/>

                <button type="submit">Upload</button>
            </form>

            <div class="back-link">
                <a href="viewFiles.jsp">← Back to My Files</a>
            </div>
        </div>
    </main>

    <footer>
        © 2026 Secure Data Sharing Project
    </footer>

</body>
</html>
