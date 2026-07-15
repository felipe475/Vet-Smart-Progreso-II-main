package data.management;

import java.io.Serializable;

public class Mascota implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String especie;
    private int edad;
    private String raza;
    private Cliente cliente;

    public Mascota() {
    }

    public Mascota(int id, String nombre, String especie,
                   int edad, String raza, Cliente cliente) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.raza = raza;
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        String datosCliente = cliente != null ? cliente.toString() : "Cliente: Sin asignar";
        return datosCliente +
                "\nID Mascota: " + id +
                "\nNombre Mascota: " + nombre +
                "\nEspecie: " + especie +
                "\nEdad: " + edad +
                "\nRaza: " + raza +
                "\n-----------------------------\n";
    }
}