package llanquihuetour;

import Modelo.Persona;
import Modelo.Empleado;
import Modelo.Direccion;

public class LlanquihueTour {


    public static void main(String[] args) {
        
        Direccion direccionCliente = new Direccion("Los Sauces", 189, "La Granja","Region Metropolitana");
        Direccion direccionEmpleado = new Direccion("Los Bosques", 123, "San Bernardo","Region Metropolitana");
        
        
        Persona cliente = new Persona("Yasna Parra", 170095245, 34 , 74589632, direccionCliente);
        
        Empleado mantenimiento = new Empleado("Dylan Pozo", 164537891, 43, 87542163, direccionEmpleado, "Mantenimiento", 650000,"10/02/2000");
   
    
        System.out.println("==Datos Cliente==");
        System.out.println(cliente);
        System.out.println();
        System.out.println();
        System.out.println("=Datos Empleados==");
        System.out.println(mantenimiento);
    
    
    
    }
    
}
