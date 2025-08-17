package serletchaining;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/Signup")
public class Signup extends HttpServlet{
@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String name=request.getParameter("name");
//	System.out.println(name);
	String email =request.getParameter("email");
	String password =request.getParameter("password");

	PrintWriter out=response.getWriter();
	try{
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 String  url="jdbc:mysql://localhost:3306/hr";
		 String user="root";
		 Connection connection =DriverManager.getConnection(url,user,"root");
		PreparedStatement preparestatement=connection.prepareStatement("INSERT INTO hr_table (name,email,password) VALUE(?,?,?)");
		 preparestatement.setString(1,name);
		 preparestatement.setString(2,email);
		 preparestatement.setString(3,password);
		 int aa=preparestatement.executeUpdate();
		 if(aa==1) {
			 RequestDispatcher rd=request.getRequestDispatcher("login.html");
			 out.println("<h1>registration successful</h1>");
			 rd.forward(request, response);
		 }
		
		
		
		connection.close();
	 }catch(ClassNotFoundException e) {
		 e.printStackTrace(); 
	 }catch(SQLException e) {
		 e.printStackTrace();
	 }

}
}

