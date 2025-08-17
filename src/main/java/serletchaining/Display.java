package serletchaining;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/Display")
public class Display extends HttpServlet {
@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 PrintWriter out=response.getWriter();
		 out.println("<Html>");
		 out.println("<body>");
	     try{ 
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/hr";
			 String user="root";
			 Connection connection =DriverManager.getConnection(url,user,"root");
			 PreparedStatement preparestatement=connection.prepareStatement("SELECT* FROM hr_table ");
			 ResultSet rs= preparestatement.executeQuery();
			 while(rs.next()){
				 String id=rs.getString("id");
				 String name=rs.getString("name");
			
				 String email=rs.getString("email");
				 String password=rs.getString("password");
			 out.println("<p>id:"+id+"</p>");
			 out.println("<p>name:"+name+"</p>");
			 out.println("<p>email:"+email+"</p>");
			 out.println("<form  action='delete' method='post'>" );
			 out.println("<input type='hidden' name='id' value= '"+id+"'>");
			 out.println("<button>delete</button>");
			 out.println("</form>");
			 out.println("<form  action='editform' method='post'>" );
			 out.println("<input type='hidden' name='id' value= '"+id+"'>");
			 out.println("<button>edit</button>");
			 out.println("</form>");
			
			 }
			 connection.close();
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace(); 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
	     out.println("</body>");
		 out.println("</Html>");
		

	}

	}


