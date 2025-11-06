package modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class EmpleadoDAO {

	public void registrarEmpleado( EmpleadoVO miEmpleadoVO) {
		// lo primero que hacemos es la conexion
		try {
			Conexion conex= new Conexion();
			//cuando no le tengo que pasar ningun parametro es Statement
			Statement estatuto=conex.getConnection().createStatement();
			estatuto.executeUpdate("insert into empleado values('"+miEmpleadoVO.getdni()+"','"+ miEmpleadoVO.getapynom()
			+"','"+ miEmpleadoVO.getlegajo()+"','"+ miEmpleadoVO.getdoc()+"')");
			
		JOptionPane.showMessageDialog(null," Se Registro","Informacion",JOptionPane.INFORMATION_MESSAGE);
		estatuto.close();
		conex.desconectar();
		}
		catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "no se registro", "error", JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
			
		
			
		}
		
	}

	public void buscarEmpleado(DefaultTableModel modelo) {
		try {
			Conexion conex=new Conexion();
			Statement estatuto=conex.getConnection().createStatement();
			ResultSet res=estatuto.executeQuery("Select * from empleado order by apynom");
		while (res.next()) {
			Object fila[]= new Object [4];
		for (int i=0; i<4; i++)
			fila[i]= res.getObject(i+1);
		modelo.addRow(fila);
		}
		res.close();
		estatuto.close();
		conex.desconectar();
		}
			catch (SQLException e) {
				e.printStackTrace();
		}
			
		
	}
	
	public void eliminarEmpleado(Integer dni) {
		try {
			Conexion conex = new Conexion();
			Statement estatuto=conex.getConnection().createStatement();
			estatuto.executeUpdate("DELETE FROM empleado WHERE dni='"+dni+"'");
			JOptionPane.showMessageDialog(null, "Se eliminó");
			estatuto.close();
			conex.desconectar();
	} catch (SQLException e) {
		JOptionPane.showMessageDialog(null, "No se eliminó");
	}
	}

	public void modificarEmpleado(EmpleadoVO miEmpleadoVO) {
		try {
			Conexion conex=new Conexion();
			String consulta="UPDATE empleado SET dni=?, apynom=?, legajo=?, doc=? where dni=?";
			PreparedStatement estatuto=conex.getConnection().prepareStatement(consulta);
			estatuto.setInt(1, miEmpleadoVO.getdni());
			estatuto.setString(2, miEmpleadoVO.getapynom());
			estatuto.setInt(3, miEmpleadoVO.getlegajo());
			estatuto.setByte(4, miEmpleadoVO.getdoc());
			estatuto.setInt(5, miEmpleadoVO.getdni());
			estatuto.executeUpdate();
			
			JOptionPane.showMessageDialog(null, "Se ha modificado correctamente","Confirmaci�n",
					JOptionPane.INFORMATION_MESSAGE);
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null,"Error al modificar","Error",JOptionPane.ERROR_MESSAGE);
		}
		
	}
}
