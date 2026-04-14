package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controlador.Coordinador;

public class VentanaPrincipal  extends JFrame implements ActionListener {

	    private static final long serialVersionUID = 1L;
	    private JPanel contentPane;
	    private Coordinador miCoordinador;
	    private JButton btnRegistrar;
	    private JButton btnConsultarPersona;
	    private JButton btnConsultarLista;

	    public VentanaPrincipal() {
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setBounds(100, 100, 453, 327);
	        setTitle("Sistema Gestión Usuarios - MVC");
	        contentPane = new JPanel();
	        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	        setContentPane(contentPane);
	        contentPane.setLayout(null);
	        setLocationRelativeTo(null);
	        iniciarComponentes();
	    }

	    private void iniciarComponentes() {
	        JLabel lblTitulo = new JLabel("SISTEMA GESTIÓN USUARIOS");
	        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
	        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 20));
	        lblTitulo.setBounds(33, 6, 388, 30);
	        contentPane.add(lblTitulo);

	        JTextArea txtDescripcion = new JTextArea();
	        txtDescripcion.setText(
	            "Esta aplicación demuestra el patrón MVC simplificado.\n" +
	            "Se utiliza un ArrayList en la clase Procesos para\n" +
	            "almacenar las personas (sin DTO, DAO ni ConexionBD).\n\n" +
	            "Ingrese a las diferentes opciones y pruebe el funcionamiento."
	        );
	        txtDescripcion.setEditable(false);
	        txtDescripcion.setBackground(contentPane.getBackground());
	        txtDescripcion.setBounds(21, 48, 410, 120);
	        contentPane.add(txtDescripcion);

	        btnRegistrar = new JButton("Registrar Persona");
	        btnRegistrar.setBounds(16, 185, 415, 35);
	        btnRegistrar.addActionListener(this);
	        contentPane.add(btnRegistrar);

	        btnConsultarPersona = new JButton("Consultar / Editar Persona");
	        btnConsultarPersona.setBounds(16, 225, 415, 35);
	        btnConsultarPersona.addActionListener(this);
	        contentPane.add(btnConsultarPersona);

	        btnConsultarLista = new JButton("Ver Lista de Personas");
	        btnConsultarLista.setBounds(16, 265, 415, 35);
	        btnConsultarLista.addActionListener(this);
	        contentPane.add(btnConsultarLista);
	    }

	    public void setCoordinador(Coordinador miCoordinador) {
	        this.miCoordinador = miCoordinador;
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == btnRegistrar) {
	            miCoordinador.mostrarVentanaRegistro();
	        } else if (e.getSource() == btnConsultarPersona) {
	            miCoordinador.mostrarVentanaConsultaIndividual();
	        } else if (e.getSource() == btnConsultarLista) {
	            miCoordinador.mostrarVentanaConsultarLista();
	        }
	    }
	}


	


