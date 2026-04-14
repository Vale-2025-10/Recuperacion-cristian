package controlador;

import java.util.ArrayList;

import modelo.Procesos;
import vista.VentanaConsultaIndividual;
import vista.VentanaConsultarLista;
import vista.VentanaOperaciones;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;

public class Relaciones {
	
	public class Procesos {

	    private Coordinador coordinador;

	    public void setCoordinador(Coordinador coordinador) {
	        this.coordinador = coordinador;
	    }

	    private ArrayList<String[]> listaPersonas = new ArrayList<>();

	    public String obtenerDatos(String nombre) {
	        return "Bienvenido " + nombre.toUpperCase();
	    }

	    public String obtenerMensajeEjemplo() {
	        return "Este es un mensaje de ejemplo";
	    }


	    public String calcularOperaciones(String seleccion, String numero1, String numero2) {
	        double num1 = Double.parseDouble(numero1);
	        double num2 = Double.parseDouble(numero2);
	        String resp = "";
	        switch (seleccion) {
	            case "suma":
	                resp = num1 + " + " + num2 + " = " + (num1 + num2);
	                break;
	            case "resta":
	                resp = num1 + " - " + num2 + " = " + (num1 - num2);
	                break;
	            case "multiplicacion":
	                resp = num1 + " * " + num2 + " = " + (num1 * num2);
	                break;
	            case "division":
	                if (num2 == 0) {
	                    resp = "No se puede dividir por 0";
	                } else {
	                    resp = num1 + " / " + num2 + " = " + (num1 / num2);
	                }
	                break;
	            default:
	                resp = "Debe seleccionar una operación";
	                break;
	        }
	        return resp;
	    }


	    
	    public boolean validarNombre(String valor) {
	        try {
	            Integer.parseInt(valor.trim());
	            return false;
	        } catch (Exception e) {
	            return !valor.trim().isEmpty();
	        }
	    }


	    public boolean validarNumero(String valor) {
	        try {
	            double num = Double.parseDouble(valor);
	            return num >= 0;
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public String registrarPersona(String nombre, String documento, int edad) {
	        if (buscarIndice(documento) == -1) {
	            listaPersonas.add(new String[]{documento, nombre, String.valueOf(edad)});
	            return "si";
	        }
	        return "no";
	    }

	  
	    public String[] consultarPersona(String documento) {
	        int indice = buscarIndice(documento);
	        if (indice != -1) {
	            return listaPersonas.get(indice);
	        }
	        return null;
	    }

	  
	    public String actualizarPersona(String documento, String nuevoNombre, int nuevaEdad) {
	        int indice = buscarIndice(documento);
	        if (indice != -1) {
	            listaPersonas.get(indice)[1] = nuevoNombre;
	            listaPersonas.get(indice)[2] = String.valueOf(nuevaEdad);
	            return "ok";
	        }
	        return "error";
	    }

	    public String eliminarPersona(String documento) {
	        int indice = buscarIndice(documento);
	        if (indice != -1) {
	            listaPersonas.remove(indice);
	            return "ok";
	        }
	        return "error";
	    }

	
	    public ArrayList<String[]> consultarListaPersonas() {
	        return listaPersonas;
	    }

	   
	  
	    private int buscarIndice(String documento) {
	        for (int i = 0; i < listaPersonas.size(); i++) {
	            if (listaPersonas.get(i)[0].equals(documento)) {
	                return i;
	            }
	        }
	        return -1;
	    }
	}
}

