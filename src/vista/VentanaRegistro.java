package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import controlador.Coordinador;

public class VentanaRegistro  extends JDialog implements ActionListener {

	    private static final long serialVersionUID = 1L;
	    private Coordinador coordinador;

	    private JTextField txtNombre;
	    private JTextField txtDocumento;
	    private JTextField txtEdad;
	    private JLabel lblResultado;
	    private JButton btnRegistrar;
	    private JButton btnCalculos;
	    private JButton btnVerLista;

	    public VentanaRegistro(VentanaPrincipal ventanaPrincipal, boolean modal) {
	        super();
	        setTitle("Registrar Persona");
	        setSize(400, 300);
	        getContentPane().setLayout(null);
	        setLocationRelativeTo(null);
	        iniciarComponentes();
	    }

	    private void iniciarComponentes() {
	        JLabel lblTitulo = new JLabel("REGISTRAR PERSONA");
	        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
	        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 18));
	        lblTitulo.setBounds(0, 6, 394, 30);
	        getContentPane().add(lblTitulo);

	       
	        JLabel lblNombre = new JLabel("Nombre:");
	        lblNombre.setBounds(30, 50, 80, 25);
	        getContentPane().add(lblNombre);

	        txtNombre = new JTextField();
	        txtNombre.setBounds(120, 50, 240, 25);
	        getContentPane().add(txtNombre);

	        
	        JLabel lblDocumento = new JLabel("Documento:");
	        lblDocumento.setBounds(30, 85, 80, 25);
	        getContentPane().add(lblDocumento);

	        txtDocumento = new JTextField();
	        txtDocumento.setBounds(120, 85, 150, 25);
	        getContentPane().add(txtDocumento);

	     
	        JLabel lblEdad = new JLabel("Edad:");
	        lblEdad.setBounds(285, 85, 40, 25);
	        getContentPane().add(lblEdad);

	        txtEdad = new JTextField();
	        txtEdad.setBounds(330, 85, 50, 25);
	        getContentPane().add(txtEdad);

	        
	        btnRegistrar = new JButton("Registrar");
	        btnRegistrar.setBounds(120, 125, 240, 30);
	        btnRegistrar.addActionListener(this);
	        getContentPane().add(btnRegistrar);

	       
	        lblResultado = new JLabel("Complete los datos y presione Registrar.");
	        lblResultado.setBounds(30, 165, 340, 25);
	        getContentPane().add(lblResultado);

	      
	        btnCalculos = new JButton("Hacer Cálculos");
	        btnCalculos.setBounds(30, 200, 160, 30);
	        btnCalculos.addActionListener(this);
	        btnCalculos.setVisible(false);
	        getContentPane().add(btnCalculos);

	        btnVerLista = new JButton("Ver Lista");
	        btnVerLista.setBounds(200, 200, 160, 30);
	        btnVerLista.addActionListener(this);
	        btnVerLista.setVisible(false);
	        getContentPane().add(btnVerLista);
	    }

	    public void setCoordinador(Coordinador coordinador) {
	        this.coordinador = coordinador;
	    }

	    public void limpiarFormulario() {
	        txtNombre.setText("");
	        txtDocumento.setText("");
	        txtEdad.setText("");
	        txtNombre.setBackground(Color.WHITE);
	        txtDocumento.setBackground(Color.WHITE);
	        txtEdad.setBackground(Color.WHITE);
	        lblResultado.setForeground(Color.BLACK);
	        lblResultado.setText("Complete los datos y presione Registrar.");
	        btnCalculos.setVisible(false);
	        btnVerLista.setVisible(false);
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == btnRegistrar) {
	            validarYRegistrar();
	        } else if (e.getSource() == btnCalculos) {
	            coordinador.mostrarVentanaOperaciones();
	        } else if (e.getSource() == btnVerLista) {
	            coordinador.mostrarVentanaConsultarLista();
	        }
	    }

	    private void validarYRegistrar() {
	        boolean validaNombre    = coordinador.validarDatoTexto(txtNombre.getText());
	        boolean validaDocumento = coordinador.validarDatoTexto(txtDocumento.getText());
	        boolean validaEdad      = coordinador.validarNumero(txtEdad.getText());

	        marcarCampo(validaNombre,    txtNombre);
	        marcarCampo(validaDocumento, txtDocumento);
	        marcarCampo(validaEdad,      txtEdad);

	        if (validaNombre && validaDocumento && validaEdad) {
	            int edad = (int) Double.parseDouble(txtEdad.getText());
	            String resultado = coordinador.registrarPersona(
	                txtNombre.getText(),
	                txtDocumento.getText(),
	                edad
	            );

	            String saludo = coordinador.consultarDatos(txtNombre.getText());

	            if (resultado.equals("si")) {
	                lblResultado.setText(saludo + " — Registro exitoso ✔");
	                lblResultado.setForeground(new Color(0, 128, 0));
	            } else {
	                lblResultado.setText("El documento ya existe. No se registró.");
	                lblResultado.setForeground(Color.RED);
	            }
	            btnCalculos.setVisible(true);
	            btnVerLista.setVisible(true);
	        } else {
	            lblResultado.setText("Valide los datos ingresados (campos en rojo).");
	            lblResultado.setForeground(Color.RED);
	            btnCalculos.setVisible(false);
	            btnVerLista.setVisible(false);
	        }
	    }

	    private void marcarCampo(boolean valido, JTextField campo) {
	        campo.setBackground(valido ? Color.WHITE : new Color(255, 180, 180));
	    }
	}
