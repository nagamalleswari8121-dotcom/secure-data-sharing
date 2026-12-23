<%@ page import="java.util.*,com.nt.dao.UserDAO,com.nt.dao.DocumentDAO,com.nt.model.User,com.nt.model.Document,java.sql.*" %>
<%@ page session="true" %>
<%
    Boolean admin = (Boolean) session.getAttribute("admin");
    if (admin == null || !admin) {
        response.sendRedirect("adminLogin.jsp");
        return;
    }

    List<User> users = new ArrayList<>();
    try { users = UserDAO.findAll(); } catch(Exception e) { e.printStackTrace(); }
    List<Document> docs = new ArrayList<>();
    try { docs = DocumentDAO.findAllDocs(); } catch(Exception e) { e.printStackTrace(); }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background:  linear-gradient(135deg, #3F0D53, #6D1B7B, #A62F9D);
            margin: 0;
            padding: 0;
        }
         footer {
            background-color: cyan;
            color: red;
            text-align: center;
            padding: 5px 0;
            margin-top: auto;
            font-size: 14px;
            letter-spacing: 0.5px;
            box-shadow: 0 -3px 8px rgba(0, 0, 0, 0.3);
        }

        .container {
            max-width: 1200px;
            margin-top: 40px;
        }

        h3.text-primary {
            font-weight: 600;
        }

        .card {
            border-radius: 15px;
            box-shadow: 0 6px 20px rgba(0,0,0,0.1);
            padding: 20px;
            margin-bottom: 30px;
            background-color: #ffffff;
        }

        table {
            width: 100%;
            border-collapse: separate;
            border-spacing: 0;
            border: 2px solid #003366; /* Table border color */
            border-radius: 10px;
            overflow: hidden;
        }

        th, td {
            padding: 12px 15px;
            text-align: left;
        }

        th {
            background-color: #003366;
            color: white;
            font-weight: 600;
            border-bottom: 2px solid #002244; /* Header bottom border */
        }

        tr:nth-child(even) {
            background-color: #f8f9fa;
        }

        tr:hover {
            background-color: #e2f0ff;
            transition: background 0.3s;
        }

        td {
            border-bottom: 1px solid #ddd; /* Row separation */
        }

        .btn-sm {
            padding: 4px 10px;
            font-size: 14px;
        }

        .badge-approved {
            background-color: #28a745;
            color: white;
            padding: 4px 8px;
            border-radius: 8px;
            font-size: 13px;
        }

        .badge-pending {
            background-color: #ffc107;
            color: white;
            padding: 4px 8px;
            border-radius: 8px;
            font-size: 13px;
        }

        .logout-btn {
            background-color: #c82333;
            border: none;
            color: white;
            padding: 6px 12px;
            border-radius: 8px;
            font-size: 14px;
            transition: background 0.3s;
        }

        .logout-btn:hover {
            background-color: #a71d2a;
        }

        @media (max-width: 768px) {
            .container {
                margin-top: 20px;
                padding: 0 15px;
            }

            th, td {
                font-size: 14px;
                padding: 10px;
            }

            .btn-sm {
                font-size: 12px;
                padding: 3px 8px;
            }
        }
    </style>
</head>
<body>
    <main>
<div class="container">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3 class="text-primary">Admin Dashboard</h3>
        <div>
            <a href="<%= request.getContextPath() %>/AuditServlet" class="btn btn-info">View Audit Log</a>
            <form action="${pageContext.request.contextPath}/AdminLogoutServlet" method="post" style="display:inline;">
                <button type="submit" class="logout-btn">Logout</button>
            </form>
        </div>
    </div>

    <div class="card">
        <h5 class="mb-3">Registered Users</h5>
        <table>
            <tr><th>ID</th><th>Username</th><th>Email</th><th>Status</th><th>Action</th></tr>
            <% for(User u : users) { %>
                <tr>
                    <td><%=u.getId()%></td>
                    <td><%=u.getUsername()%></td>
                    <td><%=u.getEmail()%></td>
                    <td>
                        <% if(UserDAO.isApproved(u.getId())) { %>
                            <span class="badge-approved">Approved</span>
                        <% } else { %>
                            <span class="badge-pending">Pending</span>
                        <% } %>
                    </td>
                    <td>
                        <% if(!UserDAO.isApproved(u.getId())) { %>
                            <form action="${pageContext.request.contextPath}/ApproveUserServlet" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="<%=u.getId()%>">
                                <button class="btn btn-success btn-sm">Approve</button>
                            </form>
                        <% } else { %>
                            <form action="${pageContext.request.contextPath}/UnapproveUserServlet" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="<%=u.getId()%>">
                                <button class="btn btn-warning btn-sm">Unapprove</button>
                            </form>
                        <% } %>
                    </td>
                </tr>
            <% } %>
        </table>
    </div>

    <div class="card">
        <h5 class="mb-3">Uploaded Documents</h5>
        <table>
            <tr><th>ID</th><th>Title</th><th>Owner ID</th><th>Uploaded On</th></tr>
            <% for(Document d : docs) { %>
                <tr>
                    <td><%=d.getId()%></td>
                    <td><%=d.getTitle()%></td>
                    <td><%=d.getOwnerId()%></td>
                    <td><%=d.getCreatedAt()%></td>
                </tr>
            <% } %>
        </table>
    </div>
</div>
    </main>
        <div>
            <footer>
                &copy; 2026 Secure Cloud Data Sharing | Admin Portal
            </footer>
        </div>
</body>
</html>
