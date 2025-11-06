package controlador;

import modelo.Reporte;
import vista.VentanaEmpleado;
import vista.VentanaEmpleadoBuscar;
import vista.VentanaLicencia;
import vista.VentanaLicenciaBuscar;
import vista.VentanaPrincipal;

public class Principal {

	Coordinador miCoordinador;
	VentanaPrincipal miVentanaPrincipal;
	VentanaEmpleado miVentanaEmpleado;
	VentanaEmpleadoBuscar miVentanaEmpleadoBuscar;
	VentanaLicencia miVentanaLicencia;
	VentanaLicenciaBuscar miVentanaLicenciaBuscar;
	Reporte miReporte;
	
	
	public static void main(String[] args) {
		Principal miPrincipal = new Principal();
		miPrincipal.iniciar();
	}

	private void iniciar() {
		//se instancian las clases
		miCoordinador = new Coordinador();
		miVentanaPrincipal = new VentanaPrincipal();
		miVentanaEmpleado = new VentanaEmpleado();
		miVentanaEmpleadoBuscar = new VentanaEmpleadoBuscar();
		miVentanaLicencia = new VentanaLicencia();
		miVentanaLicenciaBuscar =  new VentanaLicenciaBuscar();
		miReporte = new Reporte();

				
		//se establecen relaciones entre clases
		miVentanaPrincipal.setMiCoordinador(miCoordinador);
		miVentanaEmpleado.setMiCoordinador(miCoordinador);
		miVentanaEmpleadoBuscar.setMiCoordinador(miCoordinador);
		miVentanaLicencia.setMiCoordinador(miCoordinador);
		miVentanaLicenciaBuscar.setMiCoordinador(miCoordinador);
		miReporte.setMiCoordinador(miCoordinador);
		
		//se establecen las relaciones con la clase coordinador
		miCoordinador.setMiVentanaPrincipal(miVentanaPrincipal);
		miCoordinador.setMiVentanaEmpleado(miVentanaEmpleado);
		miCoordinador.setMiVentanaEmpleadoBuscar(miVentanaEmpleadoBuscar);
		miCoordinador.setMiVentanaLicencia(miVentanaLicencia);
		miCoordinador.setMiVentanaLicenciaBuscar(miVentanaLicenciaBuscar);
		miCoordinador.setMiReporte(miReporte);
		
		miVentanaPrincipal.setVisible(true);
		
		
		
	}

}
