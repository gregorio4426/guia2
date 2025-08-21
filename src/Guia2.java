import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Guia2 {

    public static void main(String[] args) {

        String nombre;
        double horas;
        int opcion;

        Scanner Teclado = new Scanner(System.in);

        System.out.println("ingrese su nombre");
        nombre = Teclado.nextLine();

        System.out.println("Ingrese las horas trabajadas");
        horas = Teclado.nextInt();

        System.out.println("Ingrese 1 para Empleado tiempo completo \n Ingrese 2 para empleado por hora \n Ingrese 3 para empleado contratisa");
         opcion = Teclado.nextInt();
         switch (opcion){
             case 1:
                 EmpleadoTiempoCompleto empleado1 = new EmpleadoTiempoCompleto(5000, "Tomas");
                 break;
             case 2:
                 EmpleadoPorHora empleado2 = new EmpleadoPorHora(0, nombre, horas);
                 break;
             case 3:
                /// EmpleadoContratista empleado3 = new

         }


        /*EmpleadoPorHora empleado1   = new EmpleadoPorHora(0, "Tomas", 40);
        System.out.println();

        EmpleadoTiempoCompleto empleado2 = new EmpleadoTiempoCompleto(100,"Facundo");
        EmpleadoContratista empleado3 = new EmpleadoContratista(0, "Nicolas", 500, 40);



        System.out.println(empleado2.toString());
        empleado1.calcularSueldo();
        System.out.println(empleado1.toString());
        empleado3.calcularSueldo();
        System.out.println(empleado3.toString());*/
    }
}
