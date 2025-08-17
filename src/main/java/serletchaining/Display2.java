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
@WebServlet("/Display2")
public class Display2 extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String ID =request.getParameter("id");
		int d=Integer.parseInt(ID);
		 PrintWriter out=response.getWriter();
	     try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/hr";
			 String user="root";
			 
			 Connection connection =DriverManager.getConnection(url,user,"root");
			PreparedStatement preparestatement=connection.prepareStatement("SELECT * FROM hr_table WHERE id=?");
			preparestatement.setInt(1,d);
			 ResultSet rs= preparestatement.executeQuery();
			 while(rs.next()){
				 out.println("<p>name:" +rs.getString("name")+",email:"+rs.getString("email")+"</p>");
			 }
			 connection.close();
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace(); 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }

	}

	}


