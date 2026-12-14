import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/login")
public class login extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String role = request.getParameter("role");

        if (role == null || role.isEmpty()) {
            role = "agent";
        }

        String displayRole = role.substring(0,1).toUpperCase() + role.substring(1);

        String error = request.getParameter("error");

        out.print("<html>");
        out.print("<head>");
        out.print("<title>Login</title>");
        out.print("<link rel='stylesheet' href='logincss.css'>");
        out.print("</head>");
        out.print("<body>");

        out.print("<form class='login' action='login' method='post'>");

        out.print("<h2 class='title'>Secure Login - " + displayRole + "</h2>");
        if (error != null) {
            out.print("<p style='color:red'>Login Failed!</p>");
        }

        out.print("<input type='hidden' name='role' value='" + role + "'>");

        out.print("<input class='input' type='text' name='uname' placeholder='Username'>");
        out.print("<input class='input' type='password' name='pass' placeholder='Password'>");

        out.print("<input class='btn' type='submit' value='Login'>");

        out.print("</form>");
        out.print("</body>");
        out.print("</html>");
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String uname = request.getParameter("uname");
        String pass  = request.getParameter("pass");
        String role  = request.getParameter("role");

        if (role == null || role.isEmpty()) {
            role = "agent";
        } else {
            role = role.toLowerCase();
        }

        // Prevent null crash
        if (uname == null || pass == null || uname.isEmpty() || pass.isEmpty()) {
            response.sendRedirect("login?role=" + role + "&error=1");
            return;
        }

        boolean isValid = false;

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/agents?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "YOUR_MYSQL_PASSWORD"
            );

            String query = "SELECT * FROM agent_users WHERE username=? AND password=? AND role=?";

            ps = con.prepareStatement(query);
            ps.setString(1, uname);
            ps.setString(2, pass);
            ps.setString(3, role);

            rs = ps.executeQuery();

            if (rs.next()) {
                isValid = true;

                HttpSession session = request.getSession();

                session.setAttribute("username", rs.getString("username"));
                session.setAttribute("role", rs.getString("role"));
                session.setAttribute("agent_id", rs.getInt("id")); // IMPORTANT
            }

        } catch (Exception e) {
            e.printStackTrace(); 
        } finally {
            try { if (rs != null) rs.close(); } catch(Exception e){}
            try { if (ps != null) ps.close(); } catch(Exception e){}
            try { if (con != null) con.close(); } catch(Exception e){}
        }
        if (isValid) {

            if (role.equals("agent")) {
                response.sendRedirect("agent");
            } 
            else if (role.equals("head")) {
                response.sendRedirect("head");
            } 
            else {
                response.sendRedirect("admin");
            }
        }
        else {
            response.sendRedirect("login?role=" + role + "&error=1");
        }
    }
}