package modelo;

import java.sql.Connection;

import controlador.Coordinador;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

public class Reporte {

	private JasperReport report;
	private JasperPrint reportFilled;
	private JasperViewer viewer;
	private Coordinador miCoordinador;
	private String rutaReporte= "C:\\";
	
	public void reporteEmpleado ()
	{
		Conexion coonex = new Conexion ();
		Connection con;
		con=coonex.getConnection();
		
		try {
			report=(JasperReport)JRLoader.loadObjectFromFile(rutaReporte+"ReporteEmpleado.jasper");
			reportFilled=JasperFillManager.fillReport(report, null, con);
			showViewer();
			
		}catch(JRException e) {
			e.printStackTrace();
		}
		
	}

	private void showViewer() {
		// TODO Auto-generated method stub
	
		viewer=new JasperViewer(reportFilled, false);
		viewer.setVisible(true);
		
	}

	public Coordinador getMiCoordinador() {
		return miCoordinador;
	}

	public void setMiCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}
} 
