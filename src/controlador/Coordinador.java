package controlador;

import java.util.ArrayList;

import modelo.Procesos;
import vista.VentanaConsultaIndividual;
import vista.VentanaConsultarLista;
import vista.VentanaOperaciones;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;

public class Coordinador {
	private VentanaPrincipal ventanaPrincipal;
	private VentanaRegistro ventanaRegistro;
	private VentanaOperaciones ventanaOperaciones;
	private Procesos procesos;
	private VentanaConsultaIndividual ventanaConsultaIndividual;
	private VentanaConsultarLista ventanaConsultarLista;

	public void setVentanaRegistro(VentanaRegistro ventanaRegistro) {
		this.ventanaRegistro = ventanaRegistro;
		}

		public void setVentanaConsultaIndividual(VentanaConsultaIndividual ventanaConsultaIndividual) {

		this.ventanaConsultaIndividual=ventanaConsultaIndividual;
		}

		public void setVentanaOperaciones(VentanaOperaciones ventanaOperaciones) {
		this.ventanaOperaciones=ventanaOperaciones;
		}
		public void setProcesos(Procesos procesos) {
		this.procesos = procesos;
		}

		public void setVentanaPrincipal(VentanaPrincipal ventanaPrincipal) {
		this.ventanaPrincipal = ventanaPrincipal;
		}

		public void setVentanaConsultarLista(VentanaConsultarLista ventanaConsultarLista) {
		this.ventanaConsultarLista=ventanaConsultarLista;
		}
		
		
		public void mostrarVentanaPrincipal() {
			ventanaPrincipal.setVisible(true);
		}
		public void mostrarVentanaOperaciones() {
			ventanaOperaciones.setVisible(true);
		}
		public void mostrarVentanaRegistro() {
			ventanaRegistro.limpiarFormulario();
			ventanaRegistro.setVisible(true);
		}

		public void mostrarVentanaConsultaIndividual() {
			ventanaConsultaIndividual.setVisible(true);
		}

		public void mostrarVentanaConsultarLista() {
			ventanaConsultarLista.consultarListaPersonas();
			ventanaConsultarLista.setVisible(true);
		}
		public String obtenerMensajeConsulta() {
			return procesos.obtenerMensajeEjemplo();
		}
		
		public String consultarDatos(String nombre) {
			String datos = procesos.obtenerDatos(nombre);
			return datos;
		}
		public String calcularOperacion(String seleccion, String num1, String num2) {
			return procesos.calcularOperaciones(seleccion,num1,num2);
		}

		public boolean validarDatoTexto(String valor) {
			return procesos.validarNombre(valor);
		}
		public boolean validarNumero(String valor) {
			return procesos.validarNumero(valor);
			}

		public ArrayList<String[]> consultarListaPersonas() {
			// TODO Auto-generated method stub
			return null;
		}

		public String[] consultarPersona(String doc) {
			// TODO Auto-generated method stub
			return null;
		}

		public String actualizarPersona(String trim, String text, int edad) {
			// TODO Auto-generated method stub
			return null;
		}

		public String registrarPersona(String text, String text2, int edad) {
			// TODO Auto-generated method stub
			return null;
		}

}
