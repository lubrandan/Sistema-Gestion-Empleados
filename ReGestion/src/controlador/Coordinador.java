package controlador;

import modelo.EmpleadoDAO;
import modelo.EmpleadoVO;
import modelo.Reporte;
import modelo.EmpleadoDAO;
import modelo.EmpleadoVO;
import vista.VentanaEmpleado;
import vista.VentanaEmpleadoBuscar;
import vista.VentanaLicencia;
import vista.VentanaLicenciaBuscar;
import vista.VentanaPrincipal;

public class Coordinador {
   private VentanaPrincipal miVentanaPrincipal;
   private VentanaEmpleado miVentanaEmpleado;
   private VentanaEmpleadoBuscar miVentanaEmpleadoBuscar;
   private VentanaLicencia miVentanaLicencia;
   private VentanaLicenciaBuscar miVentanaLicenciaBuscar;
   private Reporte miReporte;
   
   
   
public Reporte getMiReporte() {
	return miReporte;
}
public void setMiReporte(Reporte miReporte) {
	this.miReporte = miReporte;
}
public VentanaPrincipal getMiVentanaPrincipal() {
	return miVentanaPrincipal;
}
public void setMiVentanaPrincipal(VentanaPrincipal miVentanaPrincipal) {
	this.miVentanaPrincipal = miVentanaPrincipal;
}
public VentanaEmpleado getMiVentanaEmpleado() {
	return miVentanaEmpleado;
}
public void setMiVentanaEmpleado(VentanaEmpleado miVentanaEmpleado) {
	this.miVentanaEmpleado = miVentanaEmpleado;
}
public VentanaEmpleadoBuscar getMiVentanaEmpleadoBuscar() {
	return miVentanaEmpleadoBuscar;
}
public void setMiVentanaEmpleadoBuscar(VentanaEmpleadoBuscar miVentanaEmpleadoBuscar) {
	this.miVentanaEmpleadoBuscar = miVentanaEmpleadoBuscar;
}
public VentanaLicencia getMiVentanaLicencia() {
	return miVentanaLicencia;
}
public void setMiVentanaLicencia(VentanaLicencia miVentanaLicencia) {
	this.miVentanaLicencia = miVentanaLicencia;
}
public VentanaLicenciaBuscar getMiVentanaLicenciaBuscar() {
	return miVentanaLicenciaBuscar;
}
public void setMiVentanaLicenciaBuscar(VentanaLicenciaBuscar miVentanaLicenciaBuscar) {
	this.miVentanaLicenciaBuscar = miVentanaLicenciaBuscar;
}

public void mostrarVentanEmpleado() {
	// TODO Auto-generated method stub
	miVentanaEmpleado.setVisible(true);
}
public void mostrarVentanaLicencia() {
	miVentanaLicencia.setVisible(true);
	// TODO Auto-generated method stub
	
}
public void registraEmpleado(EmpleadoVO miEmpleadoVO) {
	//metodo que esta en el coordinador, empleadovo es el objeto que va a guardar todos los datos de la pantalla
	EmpleadoDAO miEmpleadoDAO=new EmpleadoDAO();
	miEmpleadoDAO.registrarEmpleado(miEmpleadoVO);
	
}
public void mostrarVentanaEmpleadoBuscar() {
	miVentanaEmpleadoBuscar.setVisible(true);
	//porque la hace visible el coordinador? porque el coordinador tiene los objetos ventana
	miVentanaEmpleadoBuscar.mostrarDatosConTableModel();
	
	
}
public void pasarDatosEmpleado(EmpleadoVO miEmpleadoVO) {
	miVentanaEmpleado.muestraEmpleado(miEmpleadoVO);
	
	

	
}
public void modificaEmpleado(EmpleadoVO miEmpleadoVO) {
	EmpleadoDAO miEmpleadoDAO = new EmpleadoDAO();
	miEmpleadoDAO.modificarEmpleado(miEmpleadoVO);
}
public void eliminarEmpleado(int dni) {
	EmpleadoDAO miEmpleadoDAO = new EmpleadoDAO();
	miEmpleadoDAO.eliminarEmpleado(dni);
}
public void reporteEmpleado() {
	miReporte.reporteEmpleado();
	
}


}
   
