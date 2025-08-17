<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Chiron+Hei+HK:ital,wght@0,200..900;1,200..900&family=Roboto:ital,wght@0,100..900;1,100..900&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">
    <title>ENTRAR</title>

</head>

<body>  
    
    <div id="login">

        <div class="caixa">
            <img src="img/logo png.webp" alt="">
           <h1>LOGIN</h1>
           
            <% 

                String successMessage = (String) session.getAttribute("successMessage");
                if (successMessage != null && !successMessage.isEmpty()) {
                    out.println("<p style='color: green; text-align: center; margin-bottom: 15px;'>" + successMessage + "</p>");
                    session.removeAttribute("successMessage");
                }

                String errorMessage = (String) request.getAttribute("errorMessage");
                if (errorMessage != null && !errorMessage.isEmpty()) {
                    out.println("<p style='color: red; text-align: center; margin-bottom: 15px;'>" + errorMessage + "</p>");
                }
            %>

		<form action="LoginServlet" method="post">
            <div class="email">
                <input type="email" placeholder="E-mail" name="email"> 
            </div>

            <div class="senha"> 
                <input type="password" placeholder="Senha" name="senha"> 
            </div>

            <div class="entrar">
                <p>Ainda não tem uma conta? <a href="cadastro.jsp" >Crie agora.</a> </p>
                <input type="submit" value="Entrar">
            </div>
		</form>
        </div>

    </div>


</body>


</html>