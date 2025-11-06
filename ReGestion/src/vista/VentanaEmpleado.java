package vista;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.System.Logger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Coordinador;
import modelo.Conexion;
import modelo.EmpleadoVO;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
import modelo.EmpleadoVO;
import javax.swing.ImageIcon;

public class VentanaEmpleado extends JFrame {

	private int accion;
	private JPanel contentPane;
	private Coordinador miCoordinador;
	private JTextField textDni;
	private JTextField textApyNom;
	private JButton btnGuardar;
	private JButton btnAgregar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnBuscar;
	private JButton btnCancelar;
	private JCheckBox chkDoc;
	private JTextField textLegajo;
	private JLabel lblNewLabel;
	
	

	public Coordinador getMiCoordinador() {
		return miCoordinador;
	}

	

	public void setMiCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}



	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaEmpleado frame = new VentanaEmpleado();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	


	/**
	 * De aca para abajo es todo Constructor
	 */
public VentanaEmpleado() {
		
		setTitle("Ventana Empleado");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 727, 458);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.SOUTH);
		
		btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardarEmpleado();
				
			}
		});
		panel.add(btnGuardar);
		
		btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				agregarEmpleado();
			}
		});
		panel.add(btnAgregar);
		
		btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				accion=2;
				habilita(false, true, true, true, true, false, false, false, false, true);
			}
		});
		panel.add(btnModificar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				eliminarEmpleado();
			}

			
		});
		panel.add(btnEliminar);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buscarEmpleado();
			}
		});
		panel.add(btnBuscar);
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpiar();
			}
		});
		panel.add(btnCancelar);
		
		JButton btnNewButton = new JButton("Reportes");
		btnNewButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	miCoordinador.reporteEmpleado();
		    	
		    }
		        
		});
		panel.add(btnNewButton);
		
		JPanel panel_1 = new JPanel();
		contentPane.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(null);
		
		JLabel lblDni = new JLabel("DNI:");
		lblDni.setBounds(67, 74, 99, 29);
		panel_1.add(lblDni);
		
		JLabel lblApyNom = new JLabel("Apellido y Nombre:");
		lblApyNom.setBounds(62, 131, 134, 29);
		panel_1.add(lblApyNom);
		
		chkDoc = new JCheckBox("Documentacion");
		chkDoc.setBounds(79, 303, 140, 23);
		panel_1.add(chkDoc);
		
		textDni = new JTextField();
		textDni.setBounds(254, 78, 96, 20);
		panel_1.add(textDni);
		textDni.setColumns(10);
		
		textApyNom = new JTextField();
		textApyNom.setBounds(254, 135, 96, 20);
		panel_1.add(textApyNom);
		textApyNom.setColumns(10);
		
		JLabel lblLegajo = new JLabel("Legajo");
		lblLegajo.setBounds(62, 201, 128, 14);
		panel_1.add(lblLegajo);
		
		textLegajo = new JTextField();
		textLegajo.setBounds(254, 198, 96, 20);
		panel_1.add(textLegajo);
		textLegajo.setColumns(10);
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setEnabled(false);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\lucia\\OneDrive\\Escritorio\\logo muni2.jpg"));
		lblNewLabel.setBounds(0, -14, 717, 415);
		panel_1.add(lblNewLabel);
		
		 habilita(true, true, true, true, false, true, false, false, false, true);
		// aca donde termina el constructor, escribimos los metodos.
	}
	
	protected void eliminarEmpleado() {
		int respuesta = JOptionPane.showConfirmDialog(null, "Está seguro de eliminar ese empleado?",
				"Confirmaci�n", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_NO_OPTION) {
			miCoordinador.eliminarEmpleado(Integer.valueOf(textDni.getText()));
			limpiar();
		}
		
		
	}



	protected void buscarEmpleado() {
		miCoordinador.mostrarVentanaEmpleadoBuscar();
		
	}

	protected void guardarEmpleado() {
		try {
			
			EmpleadoVO miEmpleadoVO=new EmpleadoVO();
			miEmpleadoVO.setdni(Integer.valueOf(textDni.getText()));
			miEmpleadoVO.setapynom(textApyNom.getText());
			miEmpleadoVO.setlegajo(Integer.valueOf(textLegajo.getText()));
			
			if (chkDoc.isSelected())
				miEmpleadoVO.setdoc((byte)1);
			else
				miEmpleadoVO.setdoc((byte)0);
			
			if (accion==1)
				miCoordinador.registraEmpleado(miEmpleadoVO);
			else 
				miCoordinador.modificaEmpleado(miEmpleadoVO);
			
			limpiar();
			
				
				
		}catch (Exception e) {
			JOptionPane.showMessageDialog(null," ERROR EN EL INGRESO DE DATOS");
			
			e.printStackTrace();
			
		}
		
	}



	protected void agregarEmpleado() {
		// metodo protegido.. lo podemos ejectura desde la misma clase o de otra
		  accion=1;
		  habilita(true, true, true, true, true, false, false, false, false, true);
		
		
		
	}

	public void habilita(boolean Dni, boolean ApyNom, boolean Legajo, boolean Doc, boolean Guardar, 
			boolean Agregar, boolean Modificar, boolean Eliminar, boolean Buscar, boolean Cancelar) {
		
		textDni.setEditable(Dni);
		textApyNom.setEditable(ApyNom);
		textLegajo.setEditable(Legajo);
		chkDoc.setEnabled(Doc);
		btnGuardar.setEnabled(Guardar);
		btnAgregar.setEnabled(Agregar);
		btnModificar.setEnabled(Modificar);
		btnEliminar.setEnabled(Eliminar);
		btnBuscar.setEnabled(Buscar);
		btnCancelar.setEnabled(Cancelar);
	}
	private void limpiar() {
		textDni.setText("");
		textApyNom.setText("");
		textLegajo.setText("");
        chkDoc.setSelected(false);
		habilita (true, false, false, false,false, true, false, false, true, true);
		
	
	}

	

	
	public void muestraEmpleado(EmpleadoVO miEmpleadoVO) {
		
		textDni.setText(String.valueOf(miEmpleadoVO.getdni()));
		textApyNom.setText(miEmpleadoVO.getapynom());
		textLegajo.setText(String.valueOf(miEmpleadoVO.getlegajo()));
		
		if (miEmpleadoVO.getdoc()==0)
			chkDoc.setSelected(false);
		else
			chkDoc.setSelected(true);
		
		habilita(false,false,false,false,false,false,true,true,true,true);
		
			
		}
}
