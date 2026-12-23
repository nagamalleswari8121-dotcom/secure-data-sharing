<%@ page import="java.util.*" %>

<html>
<head>
    <title>Received Files</title>
    <style>
        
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

<h2>? Files Shared With You</h2>

<a href="viewFiles.jsp">? Back</a>
<br><br>

<table border="1" cellpadding="8">
<tr>
    <th>Document ID</th>
    <th>File Name</th>
    <th>Shared By</th>
    <th>Shared On</th>
    <th>Download</th>
</tr>

<%
List<Map<String,Object>> files =
    (List<Map<String,Object>>) request.getAttribute("receivedFiles");

if (files != null && !files.isEmpty()) {
    for (Map<String,Object> file : files) {
%>
<tr>
    <td><%= file.get("id") %></td>
    <td><%= file.get("filename") %></td>
    <td><%= file.get("sender") %></td>
    <td><%= file.get("date") %></td>

<td>
    <a href="DownloadServlet1?docId=<%= file.get("id") %>&mode=decrypt">
        Decrypt
    </a> |
    <a href="DownloadServlet1?docId=<%= file.get("id") %>&mode=encrypted">
        Encrypted
    </a>
</td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="5">No files shared with you yet.</td>
</tr>
<%
}
%>

</table>

<footer>
        © 2026 Secure Data Sharing Project
    </footer>

</body>
</html>