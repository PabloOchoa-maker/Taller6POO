
package taller6poo;

import java.util.Scanner;
import java.io.Serializable;


public class PartidoPadel implements  Serializable{
    private Scanner tcl;
    private String[] pareja1;
    private String[] pareja2;
//    Realizo un arreglo de marcador primer indice guarda resultado de la pareja1 e indice 2 resultado pareja2
    private int[] marcador;
    
    public PartidoPadel() {
        System.out.println("===CARGANDO INFORMACION DEL PARTIDO===");
        this.tcl = new Scanner(System.in);
        this.pareja1 = new String[2];
        this.pareja2 = new String[2];
        this.marcador = new int[2];
    }

    public PartidoPadel(String nombrePareja1, String nombrePareja11, String nombrePareja2, String nombrePareja22, String marcPar1, String marcPar2) {
        this.pareja1 = new String[2];
        this.pareja2 = new String[2];
        this.marcador = new int[2];
        System.out.println("===GUARDANDO DATOS===");
        this.pareja1[0] = nombrePareja1;
        this.pareja1[1] = nombrePareja11;
        this.pareja2[0] = nombrePareja2;
        this.pareja2[1] = nombrePareja22;
        this.marcador[0] = Integer.parseInt(marcPar1.trim());
        this.marcador[1] = Integer.parseInt(marcPar2.trim());
    }
    
    public void cargarDatos(){
        System.out.println("===REGISTRANDO NOMBRES===");
        System.out.println("===PAREJA 1===");
        for (int i = 0; i < pareja1.length; i++) {
            System.out.println("Ingrese nommbre: ");
            pareja1[i] = tcl.next();
        }
        
        System.out.println("===PAREJA 2===");
        for (int i = 0; i < pareja2.length; i++) {
            System.out.println("Ingrese nommbre: ");
            pareja2[i] = tcl.next();
        }
        
        System.out.println("===REGISTRANDO RESULTADOS===");
        for (int i = 0; i < marcador.length; i++) {
            System.out.println("Registre puntaje de la pareja " + (i+1) + " : ");
            marcador[i] = tcl.nextInt();
        }
    }

    public String[] getPareja1() {
        return pareja1;
    }

    public String[] getPareja2() {
        return pareja2;
    }

    public int[] getMarcador() {
        return marcador;
    }
    
    
    
}
