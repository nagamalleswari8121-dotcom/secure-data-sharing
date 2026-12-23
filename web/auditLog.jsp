<%@ page session="true" %>
<%@ page import="java.util.List" %>
<%
    List<String[]> rows = (List<String[]>) request.getAttribute("rows");
%>
<html>
<head>
    <title>Audit Ledger</title>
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
            padding: 40px 0;
        }

        h2 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 25px;
        }

        table {
            width: 90%;
            margin: 0 auto;
            border-collapse: collapse;
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 8px 15px rgba(0,0,0,0.1);
            overflow: hidden;
        }

        th {
            background-color: #3498db;
            color: white;
            padding: 12px 15px;
            text-align: left;
            font-size: 16px;
        }

        td {
            padding: 12px 15px;
            border-bottom: 1px solid #ddd;
            font-size: 14px;
            color: #333;
            word-break: break-all;
        }

        tr:hover {
            background-color: #f1f9ff;
        }

        .small-hash {
            font-size: 11px;
            color: #555;
        }

        .back-link {
            text-align: center;
            margin-top: 25px;
        }

        .back-link a {
            text-decoration: none;
            background-color: #3498db;
            color: white;
            padding: 8px 16px;
            border-radius: 8px;
            font-weight: bold;
            transition: 0.3s;
        }

        .back-link a:hover {
            background-color: #1d6fa5;
        }

        footer {
            background-color: #003366;
            color: white;
            text-align: center;
            padding: 10px 0;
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
        <h2>Audit Ledger</h2>
        <table>
            <tr>
                <th>ID</th>
                <th>Actor</th>
                <th>Action</th>
                <th>Target</th>
                <th>Time</th>
                <th>Previous Hash</th>
                <th>Transaction Hash</th>
            </tr>
            <% for (String[] r : rows) { %>
                <tr>
                    <td><%= r[0] %></td>
                    <td><%= r[1] %></td>
                    <td><%= r[2] %></td>
                    <td><%= r[3] %></td>
                    <td><%= r[4] %></td>
                    <td class="small-hash"><%= r[5] %></td>
                    <td class="small-hash"><%= r[6] %></td>
                </tr>
            <% } %>
        </table>

        <div class="back-link">
            <a href="viewFiles.jsp">? Back to My Files</a>
        </div>
    </main>

    <footer>
        © 2026 Secure Data Sharing Project
    </footer>
</body>
</html>
