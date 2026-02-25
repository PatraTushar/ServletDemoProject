

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")   // STEP 3: This matches action="login" in HTML
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // STEP 1:
        // Tomcat receives the POST request from browser
        // It creates:
        // 1. HttpServletRequest object
        // 2. HttpServletResponse object
        // Then calls doPost()

        // STEP 2:
        // Get the value entered in the form
        String name = request.getParameter("username");

        // STEP 3:
        // Store data inside request object
        // So we can send it to next resource
        request.setAttribute("user", name);

        // STEP 4:
        // Create RequestDispatcher object
        // "welcome.jsp" is the next resource
        RequestDispatcher rd = request.getRequestDispatcher("requestDispatcher.jsp");

        // STEP 5:
        // Forward the SAME request & response
        // Control goes to welcome.jsp
        // URL will NOT change in browser
        rd.forward(request, response);

        // IMPORTANT:
        // After forward(), nothing should be written here
        // Because control already moved to JSP
    }
}