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
 * Servlet implementation class Viewstudents
 */
@WebServlet("/Viewstudents")
public class Viewstudents extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public Viewstudents() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
				
				
//				String query="select * from student";
				
				try {
					
					String query="select * from student";
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/student1","root","123456");
					
					PreparedStatement preparedstatement=connection.prepareStatement(query);
					
	
					ResultSet row=preparedstatement.executeQuery();
					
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
					while(row.next()) {
						out.println("<tr>");
						out.println("<td>"+row.getInt(1)+"</td>");
						out.println("<td>"+row.getString(2)+"</td>");
						out.println("<td>"+row.getInt(3)+"</td>");
						out.println("<td>"+row.getString(4)+"</td>");
					     out.println("<td>"+row.getString(5)+"</td>");
					     out.println("<td>"+row.getString(6)+"</td>");
						out.println("<td>"+row.getString(7)+"</td>");
					     out.println("<td>"+row.getString(8)+"</td>");
					}
					out.println("</table>");
					
				}
				catch(Exception e){

					e.printStackTrace();
				}
	}

}
