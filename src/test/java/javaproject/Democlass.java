package javaproject;


import java.sql.*;

// java database connectivity theory 

/* 
 * 1. import --> java.sql
 * 2. load and register the driver -->com.mysql.jdbc.driver
 * 3. create connection --->connection
 * 4. create a statement ---> statement
 * 5. execute the query -->
 * 6. process the result -->
 * 7. close
 */





public class Democlass {

	public static void main(String[] args) throws ClassNotFoundException, SQLException  {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/sagar12";
		String uname="root";
		String pass="root";
	//	String query="select * from student";
		int rollno=5;
		String sname="home";
		String query="insert into student values("+rollno +",'"+ sname +"')";
		
		Class.forName("com.mysql.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,uname,pass);
		Statement st=con.createStatement();
		//ResultSet rs=st.executeQuery(query);
		
		int userdate=st.executeUpdate(query);
		System.out.println(userdate + "row/s affected");
		
	/*	String name="";
		
		while(rs.next()) {
		 name=rs.getInt(1)+ " " + rs.getString(2); 
		System.out.println(name);
		}
		*/
		
		st.close();
		con.close();
	

	}

}
