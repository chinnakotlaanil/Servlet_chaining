package serletchaining;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/Update")
public class Update extends HttpServlet {
@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	PrintWriter out=response.getWriter();
	String name =request.getParameter("name");
	String email =request.getParameter("email");
	String newpassword =request.getParameter("password");
	String id =request.getParameter("id");
	
	try{
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 String  url="jdbc:mysql://localhost:3306/hr";
		 String user="root";
		 
		Connection connection =DriverManager.getConnection(url,user,"root");
		PreparedStatement preparestatement=connection.prepareStatement("UPDATE hr_table SET name=?,email=?,password=? WHERE id=?");
		 preparestatement.setString(1,name);
		 preparestatement.setString(2,email);
		 preparestatement.setString(3,newpassword);
		 preparestatement.setString(4,id);
	     int value=	preparestatement.executeUpdate();
		if(value>0){
			response.sendRedirect("Display");
//	
		}else{
			out.println("<h1>no record found successful</h1>");
		}
		connection.close();
	 }catch(ClassNotFoundException e) {
		 e.printStackTrace(); 
	 }catch(SQLException e) {
		 e.printStackTrace();
	 }
}
}
