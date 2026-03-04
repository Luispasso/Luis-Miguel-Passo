import java.util.Scanner;
public class metodos {
    
      public datos[][] llenarMatriz(datos[][] m){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
             
                datos o = new datos();
                System.out.println("INGRESE LOS DATOS DEL SIGUIENTE ESTUDIANTE");
                System.out.println("Ingrese el nombre");
                o.setNombre(sc.next());
                System.out.println("Ingrese el apellido");
                o.setApellido(sc.next());
                System.out.println("Ingrese el carnet");
                o.setCarnet(sc.nextDouble());
                System.out.println("Ingrese el semestre");
                o.setSemestre(sc.nextDouble());
                System.out.println("Ingrese la calificacion del promedio");
                o.setPromedio(sc.nextDouble());

                m[i][j] = o;

            }
        }
        return m;
    }

    public void clasificacion(datos[][] m){
        datos [][] A = new datos[2][2];
        datos [][] B = new datos[2][2];
        datos [][] C = new datos[2][2]; 

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {

                if (m[i][j].getPromedio() >= 4) {
                    A[i][j] = m[i][j];
                } else if (m[i][j].getPromedio() >= 3) {
                    B[i][j] = m[i][j];
                } else
                    C[i][j] = m[i][j];
                } 
            }
            
            
        System.out.println("ESTUDIANTES CON PROMEDIO MAYOR O IGUAL A 4");
        System.out.println();
        imprimirMatriz(A);
        System.out.println("ESTUDIANTES CON PROMEDIO MAYOR O IGUAL A 3 Y MENOR QUE 4");
        System.out.println();
        imprimirMatriz(B);
        System.out.println("ESTUDIANTES CON PROMEDIO MENOR A 3");
        System.out.println();
        imprimirMatriz(C);
        }

    

    public static void imprimirMatriz(datos[][] m){
        System.out.printf("%-15s %-15s %-15s %-15s %-15s", "NOMBRE", "APELLIDO", "CARNET", "SEMESTRE", "PROMEDIO");
        System.out.println();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                
                if (m[i][j] != null) {
                    System.out.printf("%-15s %-15s %-15s %-15s %-15s", m[i][j].getNombre(), m[i][j].getApellido(), m[i][j].getCarnet(), m[i][j].getSemestre(), m[i][j].getPromedio());
                    System.out.println();
                }                
            }           
        }
        System.out.println();
        System.out.println();
    }
}
