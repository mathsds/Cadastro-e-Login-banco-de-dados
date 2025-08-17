<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="css/style.css">
    <title>ENTRAR</title>
   	

</head>

<body>  
    
    <div id="login">

        <div class="caixa">
            <img src="img/logo png.webp" alt="">
           <h1>CADASTRO</h1>
           
           
<% if (request.getAttribute("successMessage") != null) { %>
    <p style="color: green;"><%= request.getAttribute("successMessage") %></p>
<% } %>


<% if (request.getAttribute("errorMessage") != null) { %>
    <p style="color: red;"><%= request.getAttribute("errorMessage") %></p>
<% } %>
    	       
		<form action="CadastroServlet" method="post">			
           <div class="name">
                <input type="text" placeholder="Nome" name="nome">

           </div>

            <div class="email">
                <input type="email" placeholder="E-mail" name="email"> 
            </div>

            <div class="senha"> 
                <input type="password" placeholder="Senha" name="senha"> 
            </div>

            <div class="name">
                <input type="tel" id="telefone" placeholder="Telefone" name="telefone">

            </div>

            <div class="entrar">
                <p>Já possui uma conta? <a href="login.jsp" >Entre agora.</a> </p>
                <input type="submit" value="Cadastre-se">
            </div>

		</form>
        </div>

    </div>


</body>



</html>