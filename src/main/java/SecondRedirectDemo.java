import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/second")   // This maps URL "/second" to this servlet
public class SecondRedirectDemo extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        // STEP 1:
        // Browser received 302 from first servlet
        // Browser automatically sent NEW request:
        // GET /ServeltDemo/second
        // Tomcat created NEW req and resp objects
        // Now this method is executing

        // STEP 2:
        // Get writer object to send response to browser
        PrintWriter out = resp.getWriter();

        // STEP 3:
        // Write HTML content into response body
        out.println("<h1>This is Second Servlet Page</h1>");

        // Tomcat sends:
        // HTTP 200 OK
        // Content-Type: text/html
        // Body: <h1>This is Second Servlet Page</h1>

        // Browser receives it and displays it
    }
}