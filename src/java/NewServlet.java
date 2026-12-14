import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/agent")
public class NewServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("agent_id") == null) {
            response.sendRedirect("login");
            return;
        }

        int agentId = (int) session.getAttribute("agent_id");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/agents?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "YOUR_MYSQL_PASSWORD"
            );

            String query = "SELECT id, title, description, status FROM agent_missions WHERE assigned_agent_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, agentId);

            ResultSet rs = ps.executeQuery();
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Agent Dashboard</title>");
            out.println("<link rel='stylesheet' href='dashboard.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='container'>");

            out.println("<h2 class='title'>Your Missions</h2>");
            out.println("<form action='index.html' method='get'>");
            out.println("<input class='btn' type='submit' value='Back to Home'>");
            out.println("</form><br>");

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>Title</th>");
            out.println("<th>Description</th>");
            out.println("<th>Status</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                int missionId = rs.getInt("id");
                String status = rs.getString("status");

                out.println("<tr>");

                out.println("<td>" + rs.getString("title") + "</td>");
                out.println("<td>" + rs.getString("description") + "</td>");

                if ("completed".equals(status)) {
                    out.println("<td class='completed'>Completed</td>");
                    out.println("<td>---</td>");
                } else {
                    out.println("<td class='pending'>Pending</td>");

                    out.println("<td>");
                    out.println("<form method='post' action='agent'>");
                    out.println("<input type='hidden' name='mission_id' value='" + missionId + "'>");
                    out.println("<input class='btn' type='submit' value='Mark Completed'>");
                    out.println("</form>");
                    out.println("</td>");
                }

                out.println("</tr>");
            }

            if (!hasData) {
                out.println("<tr><td colspan='4'>No missions assigned</td></tr>");
            }

            out.println("</table>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String missionId = request.getParameter("mission_id");

        if (missionId != null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/agents?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "YOUR_MYSQL_PASSWORD"
                );

                String update = "UPDATE agent_missions SET status='completed' WHERE id=?";
                PreparedStatement ps = con.prepareStatement(update);
                ps.setInt(1, Integer.parseInt(missionId));

                ps.executeUpdate();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        response.sendRedirect("agent");
    }
}