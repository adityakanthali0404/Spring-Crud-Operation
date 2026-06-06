<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
            color: white;
            margin: 0;
            padding: 0;
            text-align: center;
        }
        h1 {
            margin: 20px 0;
            color: gold;
            text-shadow: 1px 1px 3px black;
        }
        table {
            border-collapse: collapse;
            width: 80%;
            margin: auto;
            background: white;
            color: black;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 4px 20px rgba(0,0,0,0.3);
            animation: fadeIn 0.8s ease-in-out;
        }
        thead {
            background-color: #007BFF;
            color: white;
        }
        th, td {
            padding: 12px;
            text-align: center;
        }
        tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        tr:hover {
            background-color: #d0e3ff;
        }
        a {
            padding: 6px 12px;
            border-radius: 4px;
            text-decoration: none;
            font-weight: bold;
        }
        a.delete {
            background: #dc3545;
            color: white;
        }
        a.delete:hover {
            background: #b02a37;
        }
        a.edit {
            background: #28a745;
            color: white;
        }
        a.edit:hover {
            background: #1e7e34;
        }
        @keyframes fadeIn {
            from {opacity: 0; transform: translateY(-20px);}
            to {opacity: 1; transform: translateY(0);}
        }
    </style>
</head>
<body>
    <h1>✅ Successful Login!</h1>
    <table>
        <thead>
            <tr>
                <th>UID</th>
                <th>NAME</th>
                <th>USER NAME</th>
                <th>PASSWORD</th>
                <th>DELETE</th>
                <th>EDIT</th>
            </tr>
        </thead>
        <tbody>
           <c:forEach items="${userList}" var="user">
                <tr>
                    <td>${user.uid}</td>
                    <td>${user.name}</td>
                    <td>${user.uname}</td>
                    <td>${user.password}
                  
                    <td><a class="delete" href="${pageContext.request.contextPath}/delete/${user.uid}">Delete</a></td>
                    <td><a class="edit" href="${pageContext.request.contextPath}/edit/${user.uid}">Edit</a></td>
                </tr>
           </c:forEach>
        </tbody>
    </table>
</body>
</html>
