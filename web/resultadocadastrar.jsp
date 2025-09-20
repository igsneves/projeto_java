<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Resultado</title>
    <style>
        body {
            font-family: Arial;
            text-align: center;
            margin-top: 100px;
            background-color: #0a1f44;
        }
        #detalhes-produto {
            padding: 20px;
            background-color: #6699ff;
            color: white;
            border-radius: 8px;
            max-width: 600px;
            margin: 0 auto;
            text-align: center;
        }
        a {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            background-color: #0050ff;
            color: #fff;
            padding: 10px 20px;
            border-radius: 8px;
        }
        a:hover {
            background-color: #333;
        }
    </style>
</head>
<body>
    <div id="detalhes-produto">
        <%= request.getAttribute("msg") %>
        <a href="index.html">Voltar</a>
    </div>
</body>
</html>

