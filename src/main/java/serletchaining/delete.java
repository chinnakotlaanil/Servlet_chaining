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
@WebServlet("/delete")
public class delete extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  String Id =request.getParameter("id");
			int id=Integer.parseInt(Id);
			PrintWriter out=response.getWriter();
			try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/hr";
			 String user="root";
			 Connection connection =DriverManager.getConnection(url,user,"root");
			 PreparedStatement preparestatement=connection.prepareStatement("DELETE FROM hr_table WHERE id=?");
			  preparestatement.setInt(1,id);
			int ss= preparestatement.executeUpdate();
			if(ss>0) {
		   RequestDispatcher rd=request.getRequestDispatcher("Display");
		   rd.include(request, response);
			}else {
			 out.println("<h1>deleted succesfully</h1>");
			}
			 }catch(ClassNotFoundException e) {
				 e.printStackTrace(); 
			 }catch(SQLException e) {
				 e.printStackTrace();
			 }
		}
 
}
