package HttpServletRequestDemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/myLogin")
public class Login extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

       String myEmail=(String) req.getParameter("name1");
       String myPassword=(String) req.getParameter("pass1");

       if (myEmail.equals("tushar@gmail.com")){

           resp.getWriter().println(" Success ");
       }

       else resp.getWriter().println(" Failed ");

    }
}
