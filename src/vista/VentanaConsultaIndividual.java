package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import controlador.Coordinador;

public class VentanaConsultaIndividual extends JDialog implements ActionListener {

	    private static final long serialVersionUID = 1L;
	    private Coordinador coordinador;

	    private JTextField txtDocumento;
	    private JTextField txtNombre;
	    private JTextField txtEdad;
	    private JLabel lblEstado;
	    private JButton btnBuscar;
	    private JButton btnActualizar;
	    private JButton btnEliminar;

	    public VentanaConsultaIndividual(VentanaPrincipal ventanaPrincipal, boolean modal) {
	        super(ventanaPrincipal, modal);
	        setTitle("Consulta Individual");
	        setSize(400, 310);
	        getContentPane().setLayout(null);
	        setLocationRelativeTo(null);
	        iniciarComponentes();
	    }

	    private void setLocationRelativeTo(Object object) {
			// TODO Auto-generated method stub
			
		}

		

		private void iniciarComponentes() {
	        JLabel lblTitulo = new JLabel("CONSULTA / EDICIÓN DE PERSONA");
	        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
	        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 16));
	        lblTitulo.setBounds(0, 6, 394, 30);
	        getContentPane().add(lblTitulo);

	        
	        JLabel lblDoc = new JLabel("Documento:");
	        lblDoc.setBounds(30, 50, 85, 25);
	        getContentPane().add(lblDoc);

	        txtDocumento = new JTextField();
	        txtDocumento.setBounds(120, 50, 150, 25);
	        getContentPane().add(txtDocumento);

	        btnBuscar = new JButton("Buscar");
	        btnBuscar.setBounds(280, 50, 90, 25);
	        btnBuscar.addActionListener((ActionListener) this);
	        getContentPane().add(btnBuscar);

	       
	        JLabel lblNombre = new JLabel("Nombre:");
	        lblNombre.setBounds(30, 90, 85, 25);
	        getContentPane().add(lblNombre);

	        txtNombre = new JTextField();
	        txtNombre.setBounds(120, 90, 250, 25);
	        txtNombre.setEditable(false);
	        getContentPane().add(txtNombre);

	     
	        JLabel lblEdad = new JLabel("Edad:");
	        lblEdad.setBounds(30, 125, 85, 25);
	        getContentPane().add(lblEdad);

	        txtEdad = new JTextField();
	        txtEdad.setBounds(120, 125, 80, 25);
	        txtEdad.setEditable(false);
	        getContentPane().add(txtEdad);

	       
	        lblEstado = new JLabel("Ingrese un documento y presione Buscar.");
	        lblEstado.setBounds(30, 165, 340, 25);
	        getContentPane().add(lblEstado);

	     
	        btnActualizar = new JButton("Actualizar");
	        btnActualizar.setBounds(30, 205, 160, 35);
	        btnActualizar.setEnabled(false);
	        btnActualizar.addActionListener(this);
	        getContentPane().add(btnActualizar);

	        btnEliminar = new JButton("Eliminar");
	        btnEliminar.setBounds(210, 205, 160, 35);
	        btnEliminar.setEnabled(false);
	        btnEliminar.addActionListener(this);
	        getContentPane().add(btnEliminar);
	    }

	    public void setCoordinador(Coordinador coordinador) {
	        this.coordinador = coordinador;
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == btnBuscar) {
	            buscarPersona();
	        } else if (e.getSource() == btnActualizar) {
	            actualizarPersona();
	        } else if (e.getSource() == btnEliminar) {
	            buscarPersona();
	        }
	    }

	    private void buscarPersona() {
	        String doc = txtDocumento.getText().trim();
	        if (doc.isEmpty()) {
	            lblEstado.setText("Ingrese un número de documento.");
	            lblEstado.setForeground(Color.RED);
	            return;
	        }
	        String[] persona = coordinador.consultarPersona(doc);
	        if (persona != null) {
	            txtNombre.setText(persona[1]);
	            txtEdad.setText(persona[2]);
	            txtNombre.setEditable(true);
	            txtEdad.setEditable(true);
	            btnActualizar.setEnabled(true);
	            btnEliminar.setEnabled(true);
	            lblEstado.setText("Persona encontrada. Puede editar y actualizar.");
	            lblEstado.setForeground(new Color(0, 100, 0));
	        } else {
	            txtNombre.setText("");
	            txtEdad.setText("");
	            txtNombre.setEditable(false);
	            txtEdad.setEditable(false);
	            btnActualizar.setEnabled(false);
	            btnEliminar.setEnabled(false);
	            lblEstado.setText("No se encontró ninguna persona con ese documento.");
	            lblEstado.setForeground(Color.RED);
	        }
	    }

	    private void actualizarPersona() {
	        boolean validaNombre = coordinador.validarDatoTexto(txtNombre.getText());
	        boolean validaEdad   = coordinador.validarNumero(txtEdad.getText());

	        if (!validaNombre || !validaEdad) {
	            lblEstado.setText("Datos inválidos. Revise nombre y edad.");
	            lblEstado.setForeground(Color.RED);
	            return;
	        }

	        int edad = (int) Double.parseDouble(txtEdad.getText());
	        String resp = coordinador.actualizarPersona(
	            txtDocumento.getText().trim(),
	            txtNombre.getText(),
	            edad
	        );
	    }
}

	    
	     
