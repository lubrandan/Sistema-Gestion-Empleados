package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	static String bd = "repaso";
	static String login = "root";
	static String password = "admin";
	static String url= "jdbc:mysql://localhost:3306/repaso?allowPublicKeyRetrieval=true&useSSL=false&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=America/Argentina/Buenos_Aires";
	
	Connection conn =null;
	
	public Conexion(){
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url,login,password);
			
			if (conn!=null){
				System.out.println("Conexi�n a la base de datos "+bd+" OK");
			}
		} catch (SQLException e){
			System.out.println(e);
		} catch (ClassNotFoundException e){
			System.out.println(e);
		} catch (Exception e){
			System.out.println(e);
		}
	}
	
	public Connection getConnection(){
		return conn;
	}
	
	public void desconectar(){
		conn = null;
	}
}
