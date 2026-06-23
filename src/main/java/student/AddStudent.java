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
 * Servlet implementation class AddStudent
 */
@WebServlet("/AddStudent")
public class AddStudent extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public AddStudent() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	
			public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
				int sid=Integer.parseInt(request.getParameter("sid"));
				String sname=request.getParameter("sname");
				int sage=Integer.parseInt(request.getParameter("sage"));
				String sfathername=request.getParameter("sfathername");
				String smothername=request.getParameter("smothername");
				String semail=request.getParameter("semail");
				String coursedetails=request.getParameter("coursedetails");
				String address=request.getParameter("address");

				
				
				String query="insert into student values(?,?,?,?,?,?,?,?) ";
				
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/student1","root","123456");
					
					PreparedStatement preparedstatement=connection.prepareStatement(query);
					
					preparedstatement.setInt(1, sid);
					preparedstatement.setString(2, sname);
					preparedstatement.setInt(3, sage);
					preparedstatement.setString(4,sfathername );
					preparedstatement.setString(5, smothername);
					preparedstatement.setString(6, semail);
					preparedstatement.setString(7, coursedetails);
					preparedstatement.setString(8, address);
					
					
					int row=preparedstatement.executeUpdate();
					System.out.println(row + " inserted..............");
					
					
					
					//-------------------------------
					
					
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
					    				    "<h2 style='color:white;'>Inserted successfully! 🥲🥲</h2>" +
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
					    				    "<h2 style='color:white;'>Insertion Failed! 🥲🥲</h2>" +
					    				    "<br>" +
					    				    "<a href='Index.html'>" +
					    				    "<button style='padding:10px 20px; font-size:16px;'>Go Back</button>" +
					    				    "</a>" +
					    				    "</div>" +

					    				    "</body>" +
					    				    "</html>"
					    );
					}
					//-------------------------------
				}
				catch(Exception e){
//					e.printStackTrace();/
					e.printStackTrace();
				}
				
				
			}

		

	}


