package serletchaining;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.catalina.servlets.WebdavServlet;
@WebServlet("/login")
public class login extends HttpServlet {
@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String email =request.getParameter("email");
	String password =request.getParameter("password");
	PrintWriter out=response.getWriter();
	try{
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 String  url="jdbc:mysql://localhost:3306/hr";
		 String user="root";
		
		 Connection connection =DriverManager.getConnection(url,user,"root");
		PreparedStatement preparestatement=connection.prepareStatement("SELECT* FROM hr_table WHERE email=?");
		 preparestatement.setString(1,email);
		 ResultSet rs= preparestatement.executeQuery();
		 if(rs.next()){
			 String Dbpassword=rs.getString("password");
			 if(Dbpassword.equals(password)){
//				 redirect to google server
//				 response.sendRedirect("https//www.google.com");
//				 redirect to home servlet
//				 response.sendRedirect("home");
//				 forward to home html
//					RequestDispatcher rd=request.getRequestDispatcher("home.html");
//					rd.forward(request,response);
//				 forward to home servlet
				RequestDispatcher rd=request.getRequestDispatcher("home.html");
				rd.forward(request,response);
			 }else{
				 RequestDispatcher rd=request.getRequestDispatcher("login.html");
				 out.println("<h1>login unscussesful worng password</h1>");
				 rd.include(request, response);
			  }	 
		 }
		 else {
			 RequestDispatcher rd=request.getRequestDispatcher("login.html");
			 out.println("<h1>login failed emailnot found</h1>");
			 rd.include(request, response);
		 } 
	 }catch(ClassNotFoundException e) {
		 e.printStackTrace(); 
	 }catch(SQLException e) {
		 e.printStackTrace();
	 }

}
}

