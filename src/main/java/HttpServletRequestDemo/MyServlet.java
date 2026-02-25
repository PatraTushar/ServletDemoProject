package HttpServletRequestDemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;


// This annotation tells Tomcat: When client hits "/test2", execute this servlet
 @WebServlet("/test2")
public class MyServlet extends HttpServlet {

    // This method runs when client sends GET request
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Setting response content type (browser should treat response as HTML)
        resp.setContentType("text/html");


        //  This line reads data sent by client .It reads value of input field where name="username"
        String name = req.getParameter("username");

        // Getting writer object to send response back to browser
        PrintWriter out = resp.getWriter();

        // Sending HTML response to browser
        out.println("<h1>Hello " + name + " 🚀</h1>");


    }
}


//  What is Happening Internally (Simple Flow)
// 1: User opens request.html
// 2: User enters name → clicks submit
// 3: Browser sends request to /test
// 4: Tomcat sees /test2
// 5: Tomcat calls this servlet’s doGet() method
// 6:request.getParameter("username") reads value from URL
// 7: response.getWriter() sends response back
// 8: Browser displays the HTML



/*
======================  FULL REQUEST FLOW  ======================

1. You click "Run" in IntelliJ.
   → IntelliJ compiles Java code into .class files.
   → Creates WAR package.
   → Deploys project into Tomcat.

2. Tomcat starts and listens on port 8080.

3. You open browser and type:
   http://localhost:8080/ServeltDemo/request_demo.html

   → Browser sends HTTP request to Tomcat.
   → Tomcat checks inside webapp folder.
   → Finds request_demo.html.
   → Sends HTML file back to browser.

4. You fill form and click Submit.

   Form:
   <form action="test2" method="get">

   → Browser sends request:
     GET /ServeltDemo/test2?username=YourName

5. Tomcat sees:
   @WebServlet("/test2")

   → Matches URL with servlet.
   → Creates HttpServletRequest & HttpServletResponse.
   → Calls doGet() method.

6. Inside doGet():
   → request.getParameter("username") reads data from URL.
   → Response is written using PrintWriter.

7. Tomcat sends response back to browser.

8. Browser displays:
   Hello YourName 🚀

=================================================================
*/