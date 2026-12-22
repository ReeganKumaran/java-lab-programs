// Runs on Apache Tomcat 9, which uses the javax.servlet package.
// For Tomcat 10 or later, change javax.servlet to jakarta.servlet in the imports.
// The steps to compile and deploy are in the README.

// Import required java libraries
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

// Extend HttpServlet class
public class HelloWorld extends HttpServlet {
    private String message;

    @Override
    public void init() throws ServletException {
        // Do required initialization
        message = "Hello World";
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set response content type
        response.setContentType("text/html;charset=UTF-8");

        // Actual logic goes here.
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<head>");
        out.println("<meta charset=\"UTF-8\">");
        out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">");
        out.println("<title>" + message + "</title>");
        out.println("<style>");
        out.println("body { margin: 0; min-height: 100vh; display: grid; place-items: center;"
                + " font-family: system-ui, sans-serif; background: #f5f7fa; color: #1f2937; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<main><h1>" + message + "</h1></main>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    public void destroy() {
        // do nothing.
    }
}
