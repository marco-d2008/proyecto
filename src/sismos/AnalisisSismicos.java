package sismos;

public class AnalisisSismicos {

	 public static int maximo(int[] datos) {
      // TODO Auto-generated method stub
		
		

		   
		   		        int max = datos[0];
		        for (int d : datos) if (d > max) max = d;
		        return max;
		    }

		   
		    public static int minimo(int[] datos) {
		        int min = datos[0];
		        for (int d : datos) if (d < min) min = d;
		        return min;
		    }

		    
		    public static double promedio(int[] datos) {
		        int suma = 0;
		        for (int d : datos) suma += d;
		        return (double) suma / datos.length;
		    }

		    
		    public static int repeticionesConsecutivas(int[] datos) {
		        int maxRep = 0, actual = 1;
		        for (int i = 1; i < datos.length; i++) {
		            if (datos[i] == datos[i - 1]) {
		                actual++;
		                if (actual > maxRep) maxRep = actual;
		            } else {
		                actual = 1;
		            }
		        }
		        return maxRep;
		    }

		   
		    public static boolean esDescendente(int[] datos) {
		        for (int i = 1; i < datos.length; i++) {
		            if (datos[i] > datos[i - 1]) return false;
		        }
		        return true;
		    }

		    
		    public static void main(String[] args) {
		        int[] datos = {5, 3, -2, 7, 8, -1, 4, 4, 4};

		        System.out.println("Máximo valor sísmico: " + maximo(datos));
		        System.out.println("Mínimo valor sísmico: " + minimo(datos));
		        System.out.println("Promedio general: " + promedio(datos));
		        System.out.println("Mayor repetición consecutiva: " + repeticionesConsecutivas(datos));
		        System.out.println("Secuencia descendente: " + esDescendente(datos));
		    }
		}