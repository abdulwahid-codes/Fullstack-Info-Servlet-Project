import java.io.*;
import java.util.Enumeration;

import javax.servlet.*;
import javax.servlet.http.*;

public class FullStack extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
       String n1=req.getParameter("name");
       String pwd=req.getParameter("password") ;
       PrintWriter out=res.getWriter();
    Enumeration<String> params = req.getParameterNames();

       if("wahid~codes".equals(n1) && "wahid~codes".equals(pwd)){
        HttpSession session=req.getSession();
        session.setAttribute("user",n1);
        res.sendRedirect("FullStackWeb.html");
       }
       else{
           out.println("<html><body style='background-color:yellow;'>");
            out.println("<h1 style='text-align:center'>Invalid User</h1>");
            out.println("</body></html>");
       }
    }
}
