package student;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 * Servlet implementation class deletestudent
 */
@WebServlet("/deletestudent")
public class deletestudent extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public deletestudent() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		int sid=Integer.parseInt(request.getParameter("sid"));
//		String sname=request.getParameter("sname");
		
		String query="delete from student where id=?";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/student1","root","123456");
			
			PreparedStatement preparedstatement=connection.prepareStatement(query);
			
//			preparedstatement.setString(1, sname);
			preparedstatement.setInt(1, sid);
			
			
			
			int row=preparedstatement.executeUpdate();
			System.out.println(row + " one row deleted..................."
					+ "");
			
			
			//-------------------------------------------------
			
			if(row > 0) {
			    response.getWriter().println(
			    		
			    		 "<html>" +
			    				    "<body style=\"background-image:url('https://images.unsplash.com/photo-1454165804606-c3d57bc86b40');" +
			    				    "background-size:cover;" +
			    				    "background-position:center;" +
			    				    "display:flex;" +
			    				    "justify-content:center;" +
			    				    "align-items:center;" +
			    				    "height:100vh;" +
			    				    "margin:0;\">" +

			    				    "<div style='background:rgba(0,0,0,0.6); padding:30px; border-radius:10px; text-align:center;'>" +
			    				    "<h2 style='color:white;'>Delete successfully! 🥲🥲</h2>" +
			    				    "<br>" +
			    				    "<a href='Index.html'>" +
			    				    "<button style='padding:10px 20px; font-size:16px;'>Go Back</button>" +
			    				    "</a>" +
			    				    "</div>" +

			    				    "</body>" +
			    				    "</html>"
			    			);
			    
			} else {
			    response.getWriter().println(
			    		 "<html>" +
			    				    "<body style=\"background-image:url('https://images.unsplash.com/photo-1454165804606-c3d57bc86b40');" +
			    				    "background-size:cover;" +
			    				    "background-position:center;" +
			    				    "display:flex;" +
			    				    "justify-content:center;" +
			    				    "align-items:center;" +
			    				    "height:100vh;" +
			    				    "margin:0;\">" +

			    				    "<div style='background:rgba(0,0,0,0.6); padding:30px; border-radius:10px; text-align:center;'>" +
			    				    "<h2 style='color:white;'>deletion Failed! 🥲🥲</h2>" +
			    				    "<br>" +
			    				    "<a href='Index.html'>" +
			    				    "<button style='padding:10px 20px; font-size:16px;'>Go Back</button>" +
			    				    "</a>" +
			    				    "</div>" +

			    				    "</body>" +
			    				    "</html>"
			    );
			}
			//-------------------------------------------------
			
			
			
			
			
			
			
			
			
		}
		catch(Exception e){

			e.printStackTrace();
		}
	}

}
