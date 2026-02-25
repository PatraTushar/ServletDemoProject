package httpSession;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginPage")
public class httpSession extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // STEP 1:
        // Get username from HTML form
        String name = request.getParameter("username");

        // STEP 2:
        // Create or get existing session
        HttpSession session = request.getSession();

        /*
           INTERNAL WORKING:
           - If no session exists → server creates new session
           - Generates unique session ID
           - Stores session object in server memory
           - Sends JSESSIONID cookie to browser
        */

        // STEP 3:
        // Store data inside session
        session.setAttribute("user", name);

        /*
           Now:
           Server memory:
           session object
              -> key: "user"
              -> value: name
        */

        // STEP 4:
        // Redirect to dashboard servlet
        response.sendRedirect("dashboard");
    }
}