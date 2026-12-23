<%@ page import="com.nt.dao.DocumentDAO,com.nt.dao.UserDAO,com.nt.model.Document" %>
<%@ page session="true" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");
    if (userId == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    java.util.List<Document> docs = DocumentDAO.findByOwner(userId);
%>
<html>
<head>
    <title>My Files</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #f093fb, #f5576c);
            color: #333;
            margin: 0;
            padding: 0;
            display: flex;
            flex-direction: column;
            min-height: 100vh;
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
        }

        h2 {
            text-align: center;
            color: #2c3e50;
            margin-top: 30px;
        }

        p {
            text-align: center;
            margin-bottom: 30px;
        }

        a {
            text-decoration: none;
            color: #3498db;
            font-weight: bold;
        }

        a:hover {
            text-decoration: underline;
            color: #1d6fa5;
        }

        table {
            border-collapse: collapse;
            width: 80%;
            margin: 0 auto;
            background: #fff;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            border-radius: 10px;
            overflow: hidden;
        }

        th {
            background: #3498db;
            color: #fff;
            text-align: left;
            padding: 12px 15px;
            font-size: 16px;
        }

        td {
            padding: 12px 15px;
            border-bottom: 1px solid #ddd;
            font-size: 15px;
        }

        tr:hover {
            background-color: #f1f9ff;
        }
        button {
            padding: 5px 10px;
            border-radius: 6px;
            border: none;
            cursor: pointer;
            font-size: 14px;
            font-weight: bold;
            margin-right: 5px;
            transition: 0.3s;
        }
        .btn-decrypt {
            background-color: #2ecc71;
            color: white;
        }
        .btn-decrypt:hover {
            background-color: #27ae60;
        }
        .btn-encrypted {
            background-color: #e67e22;
            color: white;
        }
        .btn-encrypted:hover {
            background-color: #d35400;
        }


        form {
            display: inline;
        }

        input[type="text"],
        input[name="toUser"] {
            border: 1px solid #ccc;
            border-radius: 6px;
            padding: 5px 8px;
            margin-left: 5px;
            font-size: 14px;
        }

        button {
            background-color: #2ecc71;
            color: white;
            border: none;
            border-radius: 6px;
            padding: 6px 12px;
            cursor: pointer;
            font-size: 14px;
            font-weight: bold;
            transition: 0.3s;
        }


        .top-links a {
            background-color: #3498db;
            color: white;
            padding: 8px 15px;
            border-radius: 6px;
            margin: 0 5px;
            transition: 0.3s;
        }

        .top-links a:hover {
            background-color: #1d6fa5;
        }

        footer {
            text-align: center;
            padding: 3px;
            background-color: #003366;
            color: white;
            font-size: 15px;
            margin-top: auto;
            box-shadow: 0 -4px 8px rgba(0,0,0,0.1);
        }

    </style>
</head>
<body>
    <header>
        Privacy-Preserving Data Exchange in Federated Cloud Environments
    </header>
    <main>
        <h2>Welcome, <%= session.getAttribute("username") %></h2>
        <p class="top-links">
            <a href="upload.jsp">Upload New File</a> |
            <a href="index.jsp">Home Page</a> |
            <a href="ViewReceivedServlet">Received Files</a>
            
        </p>

        <h3 style="text-align:center; color:#2c3e50;">Your Documents</h3>
        <table>
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Action</th>
            </tr>
            <% for (Document d : docs) { %>
                <tr>
                    <td><%= d.getId() %></td>
                    <td><%= d.getTitle() %></td>
                    <td>
   
                    <a href="DownloadServlet?docId=<%= d.getId() %>&mode=decrypt">
                        <button class="btn-decrypt">Decrypt</button>
                    </a>

                    <a href="DownloadServlet?docId=<%= d.getId() %>&mode=encrypted">
                        <button class="btn-encrypted">Encrypted</button>
                    </a>

                        &nbsp;|&nbsp;
                        <form action="ShareServlet" method="post">
                            <input type="hidden" name="docId" value="<%= d.getId() %>"/>
                            To: <input type="text" name="toUser" placeholder="Enter username" required/>
                            <button type="submit">Share</button>
                        </form>
                    </td>
                </tr>
            <% } %>
        </table>
    </main>

    <footer>
        <p>© 2026 Secure Data Sharing Project</p>
    </footer>
</body>
</html>
