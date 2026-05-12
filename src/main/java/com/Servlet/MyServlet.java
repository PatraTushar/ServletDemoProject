package com.Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class MyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println(" I am  in doGet() Method ");
    }
}


/*
==================== SERVLET EXECUTION FLOW ====================

1. User enters URL in browser:
   http://localhost:8080/ServletDemo/abc

2. Request goes to Apache Tomcat server.

3. Tomcat checks deployed application (ServletDemo).

4. Tomcat reads web.xml file.

5. In web.xml it finds mapping:
   /abc → com.Servlet.MyServlet

6. Tomcat identifies the servlet class.

7. Tomcat creates object of MyServlet (if not already created).

8. Tomcat creates:
   - HttpServletRequest
   - HttpServletResponse

9. Tomcat calls service() method internally.

10. service() checks request type (GET/POST).

11. Since it is GET request → doGet() is called.

12. Your doGet() method executes.

13. System.out.println() prints in Tomcat console.

14. If response is written using resp.getWriter(),
    output is sent back to browser.

15. Browser displays the response.

==============================================================
*/