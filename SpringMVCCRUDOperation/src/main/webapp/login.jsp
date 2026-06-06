<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Login</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #6a11cb, #2575fc);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }
    .login-container {
        background: white;
        padding: 30px 40px;
        border-radius: 12px;
        box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
        width: 350px;
        text-align: center;
        animation: fadeIn 0.8s ease-in-out;
    }
    h2 {
        margin-bottom: 20px;
        color: #333;
    }
    table {
        width: 100%;
    }
    td {
        padding: 10px 0;
        color: #555;
    }
    input[type="text"],
    input[type="password"] {
        width: 100%;
        padding: 8px 10px;
        border-radius: 6px;
        border: 1px solid #ccc;
        outline: none;
        transition: 0.3s;
    }
    input[type="text"]:focus,
    input[type="password"]:focus {
        border-color: #2575fc;
        box-shadow: 0 0 5px rgba(37, 117, 252, 0.4);
    }
    input[type="submit"] {
        background: #2575fc;
        color: white;
        padding: 10px;
        border: none;
        border-radius: 6px;
        cursor: pointer;
        transition: 0.3s;
        width: 100%;
        font-weight: bold;
    }
    input[type="submit"]:hover {
        background: #1e63d3;
    }
    a {
        color: #2575fc;
        text-decoration: none;
        font-size: 14px;
    }
    a:hover {
        text-decoration: underline;
    }
    @keyframes fadeIn {
        from {opacity: 0; transform: translateY(-20px);}
        to {opacity: 1; transform: translateY(0);}
    }
</style>
</head>
<body>

<div class="login-container">
    <h2>Login</h2>
    ${mag}<br>
    <form action="login">
        <table>
            <tr>
                <td>User Name:</td>
                <td><input type="text" name="uname" required></td>
            </tr>
            <tr>
                <td>Password:</td>
                <td><input type="password" name="password" required></td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="SUBMIT">
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <a href="registrationPage">Register User</a>
                </td>
            </tr>
        </table>
    </form>
</div>

</body>
</html>
