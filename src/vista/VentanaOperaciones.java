package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import controlador.Coordinador;

public class VentanaOperaciones extends JDialog implements ActionListener {

	    private static final long serialVersionUID = 1L;
	    private Coordinador coordinador;

	    private JTextField txtNum1;
	    private JTextField txtNum2;
	    private JRadioButton rbtnSuma;
	    private JRadioButton rbtnResta;
	    private JRadioButton rbtnMultiplicacion;
	    private JRadioButton rbtnDivision;
	    private JTextArea datosArea;
	    private JButton btnCalcular;

	    public VentanaOperaciones(VentanaRegistro ventanaRegistro, boolean modal) {
	        super();
	        setTitle("Operaciones Matemáticas");
	        setSize(410, 290);
	        setLocationRelativeTo(null);
	        getContentPane().setLayout(null);
	        iniciarComponentes();
	    }

	    private void iniciarComponentes() {
	        JLabel lblTitulo = new JLabel("OPERACIONES MATEMÁTICAS");
	        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 18));
	        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
	        lblTitulo.setBounds(0, 6, 404, 30);
	        getContentPane().add(lblTitulo);

	        
	        JLabel lblNum1 = new JLabel("Número 1:");
	        lblNum1.setBounds(30, 55, 80, 25);
	        getContentPane().add(lblNum1);

	        txtNum1 = new JTextField();
	        txtNum1.setBounds(115, 55, 100, 25);
	        getContentPane().add(txtNum1);

	       
	        JLabel lblNum2 = new JLabel("Número 2:");
	        lblNum2.setBounds(230, 55, 80, 25);
	        getContentPane().add(lblNum2);

	        txtNum2 = new JTextField();
	        txtNum2.setBounds(310, 55, 75, 25);
	        getContentPane().add(txtNum2);

	       
	        rbtnSuma           = new JRadioButton("+  Suma");
	        rbtnResta          = new JRadioButton("−  Resta");
	        rbtnMultiplicacion = new JRadioButton("×  Multiplicación");
	        rbtnDivision       = new JRadioButton("÷  División");

	        rbtnSuma.setBounds(30,  95, 120, 25);
	        rbtnResta.setBounds(155, 95, 120, 25);
	        rbtnMultiplicacion.setBounds(30, 125, 160, 25);
	        rbtnDivision.setBounds(200, 125, 120, 25);

	        getContentPane().add(rbtnSuma);
	        getContentPane().add(rbtnResta);
	        getContentPane().add(rbtnMultiplicacion);
	        getContentPane().add(rbtnDivision);

	        ButtonGroup grupo = new ButtonGroup();
	        grupo.add(rbtnSuma);
	        grupo.add(rbtnResta);
	        grupo.add(rbtnMultiplicacion);
	        grupo.add(rbtnDivision);

	   
	        btnCalcular = new JButton("Calcular");
	        btnCalcular.setBounds(155, 162, 100, 30);
	        btnCalcular.addActionListener(this);
	        getContentPane().add(btnCalcular);

	       
	        datosArea = new JTextArea();
	        datosArea.setEditable(false);
	        datosArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
	        datosArea.setBounds(30, 200, 350, 45);
	        getContentPane().add(datosArea);
	    }

	    public void setCoordinador(Coordinador coordinador) {
	        this.coordinador = coordinador;
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == btnCalcular) {
	            calcular();
	        }
	    }

	    private void calcular() {
	        boolean validaNum1 = coordinador.validarNumero(txtNum1.getText());
	        boolean validaNum2 = coordinador.validarNumero(txtNum2.getText());

	        marcarCampo(validaNum1, txtNum1);
	        marcarCampo(validaNum2, txtNum2);

	        if (!validaNum1 || !validaNum2) {
	            datosArea.setText("  ⚠ Ingrese números válidos (≥ 0).");
	            return;
	        }

	        String operacion = obtenerOperacion();
	        if (operacion.isEmpty()) {
	            datosArea.setText("  ⚠ Seleccione una operación.");
	            return;
	        }

	        String resultado = coordinador.calcularOperacion(operacion, txtNum1.getText(), txtNum2.getText());
	        datosArea.setText("  Resultado: " + resultado);
	    }

	    private String obtenerOperacion() {
	        if (rbtnSuma.isSelected())           return "suma";
	        if (rbtnResta.isSelected())          return "resta";
	        if (rbtnMultiplicacion.isSelected()) return "multiplicacion";
	        if (rbtnDivision.isSelected())       return "division";
	        return "";
	    }

	    private void marcarCampo(boolean valido, JTextField campo) {
	        campo.setBackground(valido ? Color.WHITE : new Color(255, 180, 180));
	    }
	}
