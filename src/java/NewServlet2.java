import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/admin")
public class NewServlet2 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head>");
        out.println("<title>Admin Dashboard</title>");
        out.println("<link rel='stylesheet' href='dashboard.css'>");
        out.println("</head><body>");
        out.println("<div class='container'>");
        out.println("<h2 class='title'>Admin Dashboard</h2>");
        out.println("<form action='index.html' method='get'>");
        out.println("<input class='btn' type='submit' value='Back to Home'>");
        out.println("</form><br>");
        out.println("<p>Enter the agent code name to retrieve confidential profile details</p><br>");
        out.println("<form method='post' action='admin'>");
        out.println("<input class='input' type='text' name='code' placeholder='Enter Code Name'><br><br>");
        out.println("<input class='btn' type='submit' value='View Details'>");
        out.println("</form>");
        out.println("</div>");
        out.println("</body></html>");
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String code = request.getParameter("code");

        out.println("<html><head>");
        out.println("<title>Admin Dashboard</title>");
        out.println("<link rel='stylesheet' href='dashboard.css'>");
        out.println("</head><body>");

        out.println("<div class='container'>");

        out.println("<h2 class='title'>Admin Dashboard</h2>");
        out.println("<form action='index.html' method='get'>");
        out.println("<input class='btn' type='submit' value='Back to Home'>");
        out.println("</form><br>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/agents?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "YOUR_MYSQL_PASSWORD"
            );
            String query = "SELECT real_name, region, status FROM agent_profiles WHERE code_name=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, code);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<form>");
                out.println("<input class='input' type='text' value='Real Name: " + rs.getString("real_name") + "' readonly><br><br>");
                out.println("<input class='input' type='text' value='Region: " + rs.getString("region") + "' readonly><br><br>");
                out.println("<input class='input' type='text' value='Status: " + rs.getString("status") + "' readonly>");
                out.println("</form>");

            } else {
                out.println("<p style='color:red;'>Invalid Code Name</p>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }

        out.println("</div>");
        out.println("</body></html>");
    }
}