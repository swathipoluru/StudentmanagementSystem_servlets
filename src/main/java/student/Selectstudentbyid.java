package student;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class Selectstudentbyid
 */
@WebServlet("/Selectstudentbyid")
public class Selectstudentbyid extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public Selectstudentbyid() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String sidStr = request.getParameter("sid"); // get student ID from form

       

        try {
            int sid = Integer.parseInt(sidStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/Student1", "root", "123456" );

            String query = "SELECT * FROM student WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, sid);

            ResultSet rs = ps.executeQuery();
            out.println("<table  border='1' style='border-collapse: collapse; width: 100%; text-align: center;'>\r\n"
					+"        <thead>\r\n"
					+"             <tr>\r\n"
					+"                 <th>student id</th>\r\n"
					+"                  <th>Name</th>\r\n"
					+"                   <th>age</th>\r\n"
					+"                    <th>father</th>\r\n"
					+"                     <th>Mother</th>\r\n"
					+"                      <th>Email</th>\r\n"
					+"                       <th>Course</th>\r\n"
					+"                       <th>Address</th>\r\n"
					+"                        </tr>\r\n"
					+"                   </thead>"
					);

            if(rs.next()) {
               
                out.println("<tr>");
                out.println("<td>"+rs.getInt(1)+"</td>");
                out.println("<td>"+rs.getString(2)+"</td>");
                out.println("<td>"+rs.getInt(3)+"</td>");
                out.println("<td>"+rs.getString(4)+"</td>");
                out.println("<td>"+rs.getString(5)+"</td>");
                out.println("<td>"+rs.getString(6)+"</td>");
                out.println("<td>"+rs.getString(7)+"</td>");
                out.println("<td>"+rs.getString(8)+"</td>");
                out.println("</tr></table>");
            } else {
                out.println("<p style='color:red;'>No student found with ID: "+sid+"</p>");
            }

            con.close();
        
        } catch(Exception e) {
            out.println("<p style='color:red;'>Error: "+e.getMessage()+"</p>");
        }

	}

}
