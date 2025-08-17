import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        if (email == null || email.trim().isEmpty() ||
            senha == null || senha.trim().isEmpty()) {
            
            request.setAttribute("errorMessage", "Por favor, preencha todos os campos.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        System.out.println("E-mail recebido: " + email);
        System.out.println("Senha recebida: " + senha);
        
        boolean loginSucesso = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cadastro", "root", "V162795@");
                 PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM usuarios WHERE email = ? AND senha = ?")) {
                
                pstmt.setString(1, email);
                pstmt.setString(2, senha); 

                ResultSet rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    loginSucesso = true;
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Erro ao tentar fazer login. Verifique a conexão com o banco de dados.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        if (loginSucesso) {
            response.sendRedirect("sucesso.jsp");
        } else {
            request.setAttribute("errorMessage", "E-mail ou senha incorretos. Tente novamente.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
