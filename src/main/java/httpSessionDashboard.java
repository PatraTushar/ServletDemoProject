

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/dashboard")
public class httpSessionDashboard extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // STEP 1:
        // Get existing session (DO NOT create new one)
        HttpSession session = request.getSession(false);

        /*
           getSession(false) means:
           - If session exists → return it
           - If not → return null
           - Do NOT create new session
        */

        if (session != null) {

            // STEP 2:
            // Get stored username
            String user = (String) session.getAttribute("user");

            // STEP 3:
            // Display username
            out.println("Welcome, " + user);

        } else {

            out.println("No session found. Please login first.");
        }
    }
}




// 🔥 COMPLETE INTERNAL FLOW (VERY IMPORTANT)
//
//1️⃣ Browser opens httpSession.html
//2️⃣ User enters name
//3️⃣ Form submits → /login
//4️⃣ httpSession.java runs
//5️⃣ request.getSession() called
//6️⃣ Server creates session object
//7️⃣ Server generates JSESSIONID
//8️⃣ JSESSIONID sent to browser as cookie
//9️⃣ Name stored in session
//🔟 Redirect to /dashboard
//1️⃣1️⃣ Browser sends JSESSIONID back
//1️⃣2️⃣ Server finds same session
//1️⃣3️⃣ Username retrieved
//1️⃣4️⃣ Response printed