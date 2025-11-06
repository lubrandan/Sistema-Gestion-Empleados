package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Coordinador;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class VentanaLicencia extends JFrame {

	private JPanel contentPane;
	private JTextField txtLic;
	private JTextField txtCod;
	


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaLicencia frame = new VentanaLicencia();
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
	public VentanaLicencia() {
		setTitle("ABM Licencia");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 538, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
		JPanel panelSur = new JPanel();
		contentPane.add(panelSur, BorderLayout.SOUTH);
		
		JButton btnGuardar = new JButton("Guardar");
		panelSur.add(btnGuardar);
		
		JButton btnAgregar = new JButton("Agregar");
		panelSur.add(btnAgregar);
		
		JButton btnModificar = new JButton("Modificar");
		panelSur.add(btnModificar);
		
		JButton btnEliminar = new JButton("Eliminar");
		panelSur.add(btnEliminar);
		
		JButton btnBuscar = new JButton("Buscar");
		panelSur.add(btnBuscar);
		
		JButton btnCancelar = new JButton("Cancelar");
		panelSur.add(btnCancelar);
		
		JPanel panelCentro = new JPanel();
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(null);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(39, 50, 71, 14);
		panelCentro.add(lblNombre);
		
		txtLic = new JTextField();
		txtLic.setBounds(120, 47, 168, 20);
		panelCentro.add(txtLic);
		txtLic.setColumns(10);
		
		JLabel lblCodigo = new JLabel("Codigo");
		lblCodigo.setBounds(39, 108, 46, 14);
		panelCentro.add(lblCodigo);
		
		txtCod = new JTextField();
		txtCod.setBounds(120, 105, 86, 20);
		panelCentro.add(txtCod);
		txtCod.setColumns(10);
	}
	public void setMiCoordinador(Coordinador miCoordinador) {
		// TODO Auto-generated method stub
		
}
}
