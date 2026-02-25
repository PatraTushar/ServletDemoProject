import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/start")   // This maps URL "/start" to this servlet
public class RedirectDemo extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        // STEP 1:
        // Browser has sent request like:
        // GET /ServeltDemo/start?username=Tushar
        // Tomcat created req and resp objects
        // Now this method is executing

        // STEP 2:
        // Read the value sent from HTML form
        String name = req.getParameter("username");
        // Internally:
        // Tomcat reads query string (?username=Tushar)
        // Extracts value and gives it to us

        // STEP 3:
        // Print the value in server console (NOT browser)
        System.out.println("User entered: " + name);

        // STEP 4:
        // Tell browser to go to another URL
        resp.sendRedirect("second");

        // What sendRedirect() does internally:
        // 1. Sets HTTP Status Code = 302 (Temporary Redirect)
        // 2. Adds HTTP Header: Location: second
        // 3. Sends this response back to browser
        // 4. Current request ends here
    }
}