package Modelo;
        
public class Empleado extends Persona{
    
    private String cargo;
    private int sueldo;
    private String fechaIngreso;
   
    public Empleado() {
    }

    public Empleado( String nombre, int rut, int edad, int telefono, Direccion direccion, String cargo, int sueldo, String fechaIngreso) {
        super(nombre, rut, edad, telefono, direccion);
        this.cargo = cargo;
        this.sueldo = sueldo;
        this.fechaIngreso = fechaIngreso;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCargo : " + cargo + "\nSueldo : " + sueldo + "\nFechaIngreso=" + fechaIngreso  ;
    }
}

    
    
    

