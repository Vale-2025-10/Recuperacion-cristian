package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controlador.Coordinador;

public class VentanaConsultarLista extends JDialog implements ActionListener {

	    private static final long serialVersionUID = 1L;
	    private JPanel contentPane;
	    private Coordinador miCoordinador;
	    private JTextArea txtAreaResultado;
	    private JButton btnRefrescar;

	    public VentanaConsultarLista(VentanaPrincipal ventanaPrincipal, boolean modal) {
	        super();
	        setTitle("Lista de Personas");
	        setBounds(100, 100, 460, 360);
	        contentPane = new JPanel();
	        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	        setContentPane(contentPane);
	        contentPane.setLayout(null);
	        setLocationRelativeTo(null);
	        iniciarComponentes();
	    }

	    private void iniciarComponentes() {
	        JLabel lblTitulo = new JLabel("LISTA DE PERSONAS REGISTRADAS");
	        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
	        lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 16));
	        lblTitulo.setBounds(10, 6, 430, 30);
	        contentPane.add(lblTitulo);

	        txtAreaResultado = new JTextArea();
	        txtAreaResultado.setEditable(false);
	        txtAreaResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));

	        JScrollPane scrollPane = new JScrollPane(txtAreaResultado);
	        scrollPane.setBounds(10, 45, 430, 240);
	        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
	        contentPane.add(scrollPane);

	        btnRefrescar = new JButton("↺  Refrescar lista");
	        btnRefrescar.setBounds(10, 298, 430, 30);
	        btnRefrescar.addActionListener(this);
	        contentPane.add(btnRefrescar);
	    }

	 
	    public void cargarLista() {
	        ArrayList<String[]> lista = miCoordinador.consultarListaPersonas();
	        StringBuilder sb = new StringBuilder();

	        if (lista.isEmpty()) {
	            sb.append("  No hay personas registradas aún.");
	        } else {
	            sb.append(String.format("  %-15s %-20s %s%n", "DOCUMENTO", "NOMBRE", "EDAD"));
	            sb.append("  " + "-".repeat(45) + "\n");
	            for (String[] p : lista) {
	                sb.append(String.format("  %-15s %-20s %s%n", p[0], p[1], p[2]));
	            }
	            sb.append("\n  Total registros: ").append(lista.size());
	        }
	        txtAreaResultado.setText(sb.toString());
	        txtAreaResultado.setCaretPosition(0);
	    }

	    public void setCoordinador(Coordinador miCoordinador) {
	        this.miCoordinador = miCoordinador;
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == btnRefrescar) {
	            cargarLista();
	        }
	    }

		public void consultarListaPersonas() {
			// TODO Auto-generated method stub
			
		}
	

	}


