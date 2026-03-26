package ufrn.br.projetotarefas.controller;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ufrn.br.projetotarefas.domain.Usuario;

import java.io.IOException;

@RestController
public class LoginController {
    @RequestMapping("/logout")
    public void processarLogout(HttpServletRequest request, HttpServletResponse response) {
        if ("POST".equalsIgnoreCase(request.getMethod())) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                // Destrói o objeto na memória RAM do servidor
                session.invalidate();
            }
            // Redireciona para o login
            response.setStatus(HttpServletResponse.SC_SEE_OTHER);
            response.setHeader("Location", "/login");
        }
    }


    @RequestMapping("/login")
    public void processarLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String metodo = request.getMethod();

        if ("GET".equalsIgnoreCase(metodo)) {
            exibirFormularioLogin(response);
        } else if ("POST".equalsIgnoreCase(metodo)) {
            String email = request.getParameter("email");
            String senha = request.getParameter("senha");

            if (autenticarNoBanco(email, senha)) {
                // 1. RECUPERAR OU CRIAR SESSÃO
                // O parâmetro 'true' cria uma sessão nova se ela não existir
                HttpSession session = request.getSession(true);

                // 2. PROTEÇÃO CONTRA SESSION FIXATION (Obrigatório em Eng. Segurança)
                // Troca o JSESSIONID logo após o login para evitar sequestro prévio
                request.changeSessionId();

                // 3. GRAVAR ESTADO NO SERVIDOR
                Usuario usuarioLogado = new Usuario(1L, "Administrador", email);
                session.setAttribute("usuarioLogado", usuarioLogado);

                // 4. PADRÃO PRG - Redirecionar para área protegida
                response.setStatus(HttpServletResponse.SC_SEE_OTHER);
                response.setHeader("Location", "/tarefas");
            } else {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
                response.setContentType("text/html");
                response.getWriter().println(
                        "<html>" +
                                "<body>" +
                                "<h3>Credenciais invalidas.</h3>" +
                                "<a href='/login'>Tentar novamente</a>" +
                                "</body>" +
                                "</html>");
            }
        }
    }

    // Simulação do Banco de Dados
    private boolean autenticarNoBanco(String email, String senha) {
        // Em um sistema real, a senha estaria com hash (Bcrypt) e a busca seria via Repository
        return "admin@ufrn.br".equals(email) && "senha123".equals(senha);
    }

    private void exibirFormularioLogin(HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().println("<html><body>");
        response.getWriter().println("<h2>Login do Sistema</h2>");
        response.getWriter().println("<form action='/login' method='POST'>");
        response.getWriter().println("E-mail: <input type='text' name='email'><br>");
        response.getWriter().println("Senha: <input type='password' name='senha'><br>");
        response.getWriter().println("<button type='submit'>Entrar</button>");
        response.getWriter().println("</form>");
        response.getWriter().println("</body></html>");
    }
}