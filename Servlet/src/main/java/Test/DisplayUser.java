package Test;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/dis")
public class DisplayUser implements Servlet{

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String uname=req.getParameter("uname");
		String pwd=req.getParameter("pwd");
		System.out.println(uname);
		System.out.println(pwd);
		 PrintWriter pw = res.getWriter();

		    pw.println("<h1>User Name : " + uname + "</h1>");
		    pw.println("<h1>Password : " + pwd + "</h1>");
		  try {
			  Class.forName(DbInfo.driver);
				Connection con=DriverManager.getConnection(DbInfo.url,DbInfo.uname,DbInfo.password);
				PreparedStatement ps=con.prepareStatement("insert into user values(?,?)");
				ps.setString(1, uname);
				ps.setString(2, pwd);
				int k = ps.executeUpdate();
				if(k>0) {
					pw.print("Data Inserted");
				}
				else pw.print("Data Not Inserted");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
