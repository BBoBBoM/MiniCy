<%@ page contentType="text/html; charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>MiniCy</title>

    <style>
        body{
            margin:0;
            font-family: Arial, sans-serif;
            background:#f4f4f4;
        }

        .container{
            width:700px;
            margin:100px auto;
            background:#fff;
            border-radius:10px;
            padding:40px;
            box-shadow:0 0 10px rgba(0,0,0,.2);
            text-align:center;
        }

        h1{
            color:#3498db;
        }

        p{
            font-size:18px;
        }

        .success{
            color:green;
            font-weight:bold;
        }
    </style>

</head>
<body>

<div class="container">

    <h1>MiniCy</h1>

    <h2>Spring MVC 연결 테스트</h2>

    <p class="success">
        Spring MVC가 정상적으로 실행되었습니다.
    </p>

    <hr>

    <p>JDK : 17</p>
    <p>Tomcat : 9</p>
    <p>Spring MVC : 5.3.39</p>

</div>

</body>
</html>