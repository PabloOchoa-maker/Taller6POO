
package taller6poo;

public class Taller6Poo {

    public static void main(String[] args) {
        String nombreArchivoTxt = "Partidos.txt";
        String nombreArchivoBin = "Partidos.dat";
        
        GestorPadelTexto gestorPadelTexto = new GestorPadelTexto(nombreArchivoTxt);
        gestorPadelTexto.establecerLista();
        GestorPadelBinario gestorPadelBinario = new GestorPadelBinario(nombreArchivoBin);
        
        PartidoPadel partido1 = new PartidoPadel();
        partido1.cargarDatos();
        
        gestorPadelTexto.insertarPartidoLista(partido1);
        gestorPadelTexto.persistirInfoPartidos();
        
        gestorPadelBinario.insertarPartidoLista(partido1);
        gestorPadelBinario.persistirInfoPartidos();
        
    }
    
}
