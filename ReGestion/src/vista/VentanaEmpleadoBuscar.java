package vista;


import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.Coordinador;
import modelo.EmpleadoDAO;
import modelo.EmpleadoVO;
import modelo.EmpleadoDAO;
import modelo.EmpleadoVO;

import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaEmpleadoBuscar extends JFrame {

	private JPanel contentPane;
	private Coordinador miCoordinador;
	private JTable tabla;
	JScrollPane scrollPane;
	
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
					VentanaEmpleadoBuscar frame = new VentanaEmpleadoBuscar();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaEmpleadoBuscar() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 999, 521);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.SOUTH);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		panel.add(btnVolver);
		
		scrollPane = new JScrollPane();
		contentPane.add(scrollPane, BorderLayout.CENTER);
	}


	public void mostrarDatosConTableModel() {
	    DefaultTableModel modelo=new DefaultTableModel();
	    tabla=new JTable();
	    tabla.addMouseListener(new MouseAdapter() {
	    	@Override
	    	public void mouseClicked(MouseEvent e) {
	    		miCoordinador.pasarDatosEmpleado(pasarDatos(e));
	    	}});
	    
	    tabla.setModel(modelo);
	    modelo.addColumn("dni");
	    modelo.addColumn("apellido y nombre");
	    modelo.addColumn("Legajo");
	    modelo.addColumn("documentacion");
	    
	    EmpleadoDAO miEmpleadoDAO= new EmpleadoDAO();
	    miEmpleadoDAO.buscarEmpleado(modelo);
	    scrollPane.setViewportView(tabla);
	    
	}

	protected EmpleadoVO pasarDatos(MouseEvent e) {
		EmpleadoVO miEmpleadoVO= new EmpleadoVO();
		int row= tabla.rowAtPoint(e.getPoint());
		miEmpleadoVO.setdni(Integer.valueOf(tabla.getValueAt(row,0).toString())); //
		miEmpleadoVO.setapynom(tabla.getValueAt(row,1).toString());
		miEmpleadoVO.setlegajo(Integer.valueOf(tabla.getValueAt(row, 2).toString()));
	//	String estado= tabla.getValueAt(row,3).toString();
		int estado = Integer.valueOf((tabla.getValueAt(row, 3).toString()));
		if (estado==0) {
			miEmpleadoVO.setdoc((byte)0);
		}
		else {
			miEmpleadoVO.setdoc((byte)1);
			
		}
		return miEmpleadoVO;
	}

}
