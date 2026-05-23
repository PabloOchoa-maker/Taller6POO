
package taller6poo;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Formatter;
import java.io.File;
import java.util.Arrays;
import java.util.Scanner;


public class GestorPadelTexto{
    private String nombreArchivo;
    private String rutaArchivo;
    private Formatter salidaArchivo;
    private File f;
    private Scanner entrada;
    private ArrayList<PartidoPadel> lista;
    private ArrayList<String> lineaPersistir;

    public GestorPadelTexto(String n) {
        System.out.println("===CARGANDO TXT===");
        this.lista = new ArrayList<>();
        this.nombreArchivo = n;
        this.rutaArchivo = String.format("data/%s" , nombreArchivo);
        this.f = new File(rutaArchivo);
        if (f.exists()) {
            try {
                this.entrada = new Scanner(new File(rutaArchivo));
            } // fin de try
            catch (FileNotFoundException e) {
                System.err.println("Error al leer del archivo: " + e);
            } // fin de catch
        }
    }
    
    public void establecerLista() {
       System.out.println("=====LEYENDO ARCHIVO PARA ESTABLECER LISTA DE PARTIDOS======"); 
       if (f.exists()) {
            while (entrada.hasNext()) {
                String linea = entrada.nextLine();
                
                ArrayList<String> linea_partes = new ArrayList<>(Arrays.asList(linea.split(";")));
                PartidoPadel partido = new PartidoPadel(linea_partes.get(0),linea_partes.get(1), linea_partes.get(2), linea_partes.get(3), linea_partes.get(4), linea_partes.get(5));
                lista.add(partido);
            } // fin de while
       }
    }
    
    public void insertarPartidoLista(PartidoPadel p){
        System.out.println("====ANIADIENDO PARTIDO A LA LISTA====");
        lista.add(p);
    }
    
    @Override
    public String toString(){
        String cadena = "";
        for (int i = 0; i < lista.size(); i++) {
            cadena += String.format("%s;%s;%s;%s;%d;%d\n", lista.get(i).getPareja1()[0], lista.get(i).getPareja1()[1], lista.get(i).getPareja2()[0], lista.get(i).getPareja2()[1],
                     lista.get(i).getMarcador()[0], lista.get(i).getMarcador()[1]);
        }
        return cadena;
    }
    
    public void persistirInfoPartidos(){
        try {
            Formatter persistirArchivo = new Formatter(rutaArchivo);
            if (lista != null) {
                persistirArchivo.format("%s", toString());
            }
            persistirArchivo.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error al leer del archivo: " + e);

        } // fin de catch
    }
    
    public ArrayList<PartidoPadel> getLista() {
        return lista;
    }
    
}
