import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

class AlgoritmosBusqueda{
	
	 int pasadasBinaria = 0; 
	 int comparacionesBinaria = 0;
	
	 int pasadasHash = 0;
	 int comparacionesHash = 0;
	
	 int machetazos=0;
	
	public int binarySearch(int[]array, int dataFind) {
		
		
		comparacionesBinaria = 0;
		
		int inicio=0;
		int tamFinal=array.length-1;
		int middle;
		
		
		while(inicio<=tamFinal) {
			
			middle=(inicio+tamFinal)/2;
			machetazos++;
			comparacionesBinaria++;
			if(array[middle]==dataFind) {
				return middle;
			}else if(array[middle]> dataFind) {
				tamFinal=middle-1;
			}else {
				inicio=middle+1;
			}
			
		}
		return -1;
		
	}
	
	public int getMachete() {
		return machetazos;
	}
	
	
	 public int hashfunctionSearch(int[] array, int dataFind){
		 
		 pasadasHash = 0;
		 comparacionesHash = 0;
			
	      int tamaño= array.length;

	      int capacidad=tamaño*2+1;
	      int[] tablaHash=new int[capacidad];
	      int[] posiciones=new int[capacidad];

	      for (int i = 0; i < capacidad; i++) {
	           tablaHash[i]=-1;
	       }


	       for (int i = 0; i < tamaño; i++) {
	           int posicion=array[i]%capacidad; //Funcion Hash


	            while (tablaHash[posicion] != -1) {
	                if (tablaHash[posicion] == array[i]) {
	                    break;
	                }

	                //Sondeo Lineal
	                posicion=(posicion +1)%capacidad; //Funcione Hash
	            }
	            if (tablaHash[posicion] == -1) {
	                tablaHash[posicion]=array[i];
	                posiciones[posicion]=i;
	            }
	        }
	            int posicion=dataFind%capacidad; //Funcion hash
	            int inicio= posicion;

	            while (tablaHash[posicion] !=-1) {
	            	pasadasHash++;
	            	comparacionesHash++;
	                if (tablaHash[posicion]==dataFind) {
	                    return posiciones[posicion];
	                }
	                posicion=(posicion +1)%capacidad; //Funcion hash

	                if (posicion == inicio) {
	                    break;
	                }
	            }
	             return -1;
	        }
	    }
	
	

public class AlgoritmosDeBusqueda {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		AlgoritmosBusqueda ab=new AlgoritmosBusqueda();
		
		int[]numeroPilato=new int[100];
		
		for(int i=0; i<100; i++) {
			numeroPilato[i]=r.nextInt(100);
		}
		
		int[] nmw=numeroPilato.clone();
		Arrays.sort(numeroPilato); 
		
		System.out.println("Prueba Algoritmos de Busqueda ///////////////////////////");
		System.out.println("1) Busqueda Binaria");
		System.out.println("2) Busqueda con funciones Hash");
		System.out.println("Elige una opcion: ");
		int opcion=sc.nextInt();
		
		if(opcion==1) {
	
		System.out.println("------------- Busqueda Binaria ---------------");
		System.out.println();
		long tInicio, tFin;
		tInicio=System.nanoTime();
		int pos=ab.binarySearch(numeroPilato, 11);
		tFin=System.nanoTime();
		
		System.out.println("DATO ENCONTRADO EN LA POSICION: "+pos);
		System.out.println("Cantidad de partidas al arreglo: "+ ab.getMachete());
		System.out.println("Comparaciones: "+ab.comparacionesBinaria);
		System.out.println("Tiempo de ejecucuion: "+(tFin-tInicio));
		
		}else if(opcion==2) {
     
        System.out.println("\n-------- BUSQUEDA POR FUNCIONES HASH ---------");
        System.out.println();
        long tinicioHash=System.nanoTime();
        int posHash= ab.hashfunctionSearch(nmw, 55);
        long tfinHash=System.nanoTime();
        System.out.println("Numero encontrado en la posicion: "+posHash);
        System.out.println("Colisiones: "+ab.pasadasHash);
        System.out.println("Comparaciones: "+ab.comparacionesHash);
        System.out.println("Tiempo de ejcucion del algoritmo: "+(tfinHash-tinicioHash));
		
		}else {
			System.out.println("Esa opcion no existe!");
		}
		
	}

}
