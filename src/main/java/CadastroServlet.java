import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


@WebServlet("/CadastroServlet")
public class CadastroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha"); 
        String telefone = request.getParameter("telefone");
        
        if (nome == null || nome.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            senha == null || senha.trim().isEmpty() ||
            telefone == null || telefone.trim().isEmpty()) 
        	{

            request.setAttribute("errorMessage", "Por favor, preencha todos os campos obrigatórios.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
            return;
        }

        System.out.println("Dados de Cadastro Recebidos:");
        System.out.println("Usuário: " + nome);
        System.out.println("E-mail: " + email);
        System.out.println("Senha: " + senha);
        System.out.println("Contato: " + telefone);

        boolean registroSucesso = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cadastro", "root", "V162795@");
                 PreparedStatement pstmt = conn.prepareStatement("INSERT INTO usuarios (nome, senha, email, telefone) VALUES (?, ?, ?, ?)")) {
                
                pstmt.setString(1, nome);
                pstmt.setString(2, senha);
                pstmt.setString(3, email);
                pstmt.setString(4, telefone);

                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    registroSucesso = true;
                }
            } 

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Erro ao cadastrar. Verifique a conexão com o banco de dados e os dados.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
            return;
        }

        if (registroSucesso) {
            HttpSession session = request.getSession();
            session.setAttribute("successMessage", "Cadastro realizado com sucesso! Faça seu login.");
            
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("errorMessage", "Falha ao registrar usuário. Tente novamente.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
        }
    }
}
