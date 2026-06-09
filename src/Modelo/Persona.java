package Modelo;

public class Persona {

    String nombre;
    private int rut;
    private int edad;
    private int telefono;
    private Direccion direccion;

    public Persona() {
    }

    public Persona(String nombre, int rut, int edad, int telefono, Direccion direccion) {
        this.nombre = nombre;
        this.rut = rut;
        this.edad = edad;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        this.rut = rut;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Datos Personales" + "\nNombre : " + nombre + "\nRut : " + rut + "\nEdad : " + edad + "\nNumero Telefono : +569" + telefono + "\nDireccion : " + direccion  ;
    }
    
    
    
}
