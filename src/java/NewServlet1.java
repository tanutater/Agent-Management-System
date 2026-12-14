import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/head")
public class NewServlet1 extends HttpServlet {

    // ===================== GET =====================
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");

        out.println("<html><head>");
        out.println("<title>Head Dashboard</title>");
        out.println("<link rel='stylesheet' href='dashboard.css'>");
        out.println("</head><body>");
        
        out.println("<div class='container'>");
        out.println("<h2 class='title'>Head Dashboard</h2>");
        out.println("<form action='index.html' method='get'>");
        out.println("<input class='btn' type='submit' value='Back to Home'>");
        out.println("</form><br>");
        out.println("<form method='get' action='head'>");
        out.println("<input class='btn' type='submit' name='action' value='view'> ");
        out.println("<input class='btn' type='submit' name='action' value='add'> ");
        out.println("<input class='btn' type='submit' name='action' value='delete'> ");
        out.println("</form><br><br>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/agents?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "YOUR_MYSQL_PASSWORD"
            );

            if ("view".equals(action)) {

                String query = "SELECT code_name FROM agent_profiles";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    out.println("<form>");
                    out.println("<input class='input' type='text' value='" 
                                + rs.getString("code_name") + "' readonly>");
                    out.println("</form><br>");
                }
            }

            else if ("add".equals(action)) {

                out.println("<form method='post' action='head'>");

                out.println("<input class='input' type='text' name='username' placeholder='Username'><br><br>");
                out.println("<input class='input' type='password' name='password' placeholder='Password'><br><br>");
                out.println("<input class='input' type='text' name='code' placeholder='Code Name'><br><br>");

                out.println("<input class='btn' type='submit' name='action' value='Add Agent'>");

                out.println("</form>");
            }
            else if ("delete".equals(action)) {

                out.println("<form method='post' action='head'>");

                out.println("<input class='input' type='text' name='code' placeholder='Enter Code Name'><br><br>");

                out.println("<input class='btn' type='submit' name='action' value='Delete Agent'>");

                out.println("</form>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }

        out.println("</div>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/agents?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "YOUR_MYSQL_PASSWORD"
            );
            if ("Add Agent".equals(action)) {

                String username = request.getParameter("username").trim();
                String password = request.getParameter("password").trim();
                String code = request.getParameter("code").trim();
                String q1 = "INSERT INTO agent_users(username,password,role) VALUES(?,?, 'agent')";
                PreparedStatement ps1 = con.prepareStatement(q1, Statement.RETURN_GENERATED_KEYS);
                ps1.setString(1, username);
                ps1.setString(2, password);
                ps1.executeUpdate();
                ResultSet rs = ps1.getGeneratedKeys();
                int id = 0;
                if (rs.next()) id = rs.getInt(1);
                String q2 = "INSERT INTO agent_profiles(id, code_name, real_name, region, status) VALUES(?,?,?,?,?)";
                PreparedStatement ps2 = con.prepareStatement(q2);
                ps2.setInt(1, id);
                ps2.setString(2, code);
                ps2.setString(3, "Agent");
                ps2.setString(4, "India");
                ps2.setString(5, "active");
                ps2.executeUpdate();
            }
            else if ("Delete Agent".equals(action)) {

                String code = request.getParameter("code").trim();
                String q1 = "SELECT id FROM agent_profiles WHERE code_name=?";
                PreparedStatement ps1 = con.prepareStatement(q1);
                ps1.setString(1, code);
                ResultSet rs = ps1.executeQuery();

                int id = 0;
                if (rs.next()) id = rs.getInt("id");

                if (id != 0) {
                    String q2 = "DELETE FROM agent_missions WHERE assigned_agent_id=?";
                    PreparedStatement ps2 = con.prepareStatement(q2);
                    ps2.setInt(1, id);
                    ps2.executeUpdate();
                    String q3 = "DELETE FROM agent_profiles WHERE id=?";
                    PreparedStatement ps3 = con.prepareStatement(q3);
                    ps3.setInt(1, id);
                    ps3.executeUpdate();

                    String q4 = "DELETE FROM agent_users WHERE id=?";
                    PreparedStatement ps4 = con.prepareStatement(q4);
                    ps4.setInt(1, id);
                    ps4.executeUpdate();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("head?action=view");
    }
}