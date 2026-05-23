
package taller6poo;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class GestorPadelBinario {
    private String nombreArchivo;
    private String rutaArchivo;
    private File f;
    private DataInputStream entrada;
    private ArrayList<PartidoPadel> lista;

    public GestorPadelBinario(String n) {
        System.out.println("===CARGANDO PARTIDOS BINARIO====");
        this.lista = new ArrayList<>();
        this.nombreArchivo = n;
        this.rutaArchivo = String.format("data/%s", nombreArchivo);
        this.f = new File(rutaArchivo);
        if (f.exists()) {
            try {
                this.entrada = new DataInputStream(new FileInputStream(rutaArchivo));
            } // fin de try
            catch (FileNotFoundException e) {
                System.err.println("Error al leer del archivo: " + e);
            } // fin de catch
        }
    }

    public void establecerLista() {
        System.out.println("=====LEYENDO ARCHIVO BINARIO PARA ESTABLECER LISTA DE PARTIDOS======");
        if (f.exists()) {
            try {
                while (true) {
                    String nombrePareja1 = entrada.readUTF();
                    String nombrePareja11 = entrada.readUTF();
                    String nombrePareja2 = entrada.readUTF();
                    String nombrePareja22 = entrada.readUTF();
                    int marcPar1 = entrada.readInt();
                    int marcPar2 = entrada.readInt();

                    PartidoPadel partido = new PartidoPadel(nombrePareja1, nombrePareja11, nombrePareja2, nombrePareja22,
                            String.valueOf(marcPar1), String.valueOf(marcPar2));
                    lista.add(partido);
                } // fin de while
            } catch (EOFException e) {
                // Fin del archivo alcanzado
            } catch (IOException e) {
                System.err.println("Error al leer del archivo: " + e);
            } finally {
                try {
                    entrada.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el archivo: " + e);
                }
            }
        }
    }

    public void insertarPartidoLista(PartidoPadel p) {
        System.out.println("====ANIADIENDO PARTIDO A LA LISTA====");
        lista.add(p);
    }

    @Override
    public String toString() {
        String cadena = "";
        for (int i = 0; i < lista.size(); i++) {
            cadena += String.format("%s;%s;%s;%s;%d;%d\n", lista.get(i).getPareja1()[0], lista.get(i).getPareja1()[1],
                    lista.get(i).getPareja2()[0], lista.get(i).getPareja2()[1],
                    lista.get(i).getMarcador()[0], lista.get(i).getMarcador()[1]);
        }
        return cadena;
    }

    public void persistirInfoPartidos() {
        try {
            DataOutputStream persistirArchivo = new DataOutputStream(new FileOutputStream(rutaArchivo));
            if (lista != null) {
                for (int i = 0; i < lista.size(); i++) {
                    PartidoPadel p = lista.get(i);
                    persistirArchivo.writeUTF(p.getPareja1()[0]);
                    persistirArchivo.writeUTF(p.getPareja1()[1]);
                    persistirArchivo.writeUTF(p.getPareja2()[0]);
                    persistirArchivo.writeUTF(p.getPareja2()[1]);
                    persistirArchivo.writeInt(p.getMarcador()[0]);
                    persistirArchivo.writeInt(p.getMarcador()[1]);
                }
            }
            persistirArchivo.close();
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e);
        } // fin de catch
    }

    public ArrayList<PartidoPadel> getLista() {
        return lista;
    }

}
