<%@ page import="java.sql.*, util.DBConnection" %>
<%
    if (session.getAttribute("userId") == null || !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/Login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Info</title>
<style>
body {background:#111; color:white; font-family:Arial;}
table {width:90%; margin:auto; border-collapse:collapse; margin-top:20px;}
th, td {padding:12px; border:1px solid #444; text-align:center;}
th {background:#00c3ff; color:#111;}
h2 {text-align:center; margin-top:20px; color:#00c3ff;}
.role-driver {color:#00ff9d; font-weight:bold;}
.role-other {color:#ffaa00; font-weight:bold;}
</style>
</head>
<body>

<h2>Registered Users</h2>

<table>
<tr>
    <th>Name</th>
    <th>Email</th>
    <th>Phone</th>
    <th>Role</th>
    <th>Joined On</th>
</tr>

<%
    Connection con = null;
    try {
        con = DBConnection.getConnection();

        // Only show users who are not ADMIN
        String sql = "SELECT name, email, phone, role, created_at "
                   + "FROM users WHERE role <> 'ADMIN' ORDER BY created_at DESC";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        boolean hasData = false;

        while (rs.next()) {
            hasData = true;
            String role = rs.getString("role");
%>

<tr>
    <td><%= rs.getString("name") %></td>
    <td><%= rs.getString("email") %></td>
    <td><%= rs.getString("phone") %></td>

    <td class="<%= role.equals("DRIVER") ? "role-driver" : "role-other" %>">
        <%= role %>
    </td>

    <td><%= rs.getTimestamp("created_at") %></td>
</tr>

<%
        }

        if (!hasData) {
%>
<tr><td colspan="5" style="color:red;">No users found</td></tr>
<%
        }

    } catch(Exception e) {
        e.printStackTrace();
    } finally {
        if(con != null) con.close();
    }
%>

</table>

</body>
</html>
