package org.example.modelos;

public class Vendedor {
    private Integer id;
    private String nombre;
    private String telefono;
    private  String correo;
    private  Double salarioMensual;
    private  Integer numeroVentasMes;

    public Vendedor() {
    }

    public Vendedor(Integer id, String nombre, String telefono, String correo, Double salarioMensual, Integer numeroVentasMes) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.salarioMensual = salarioMensual;
        this.numeroVentasMes = numeroVentasMes;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(Double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public Integer getNumeroVentasMes() {
        return numeroVentasMes;
    }

    public void setNumeroVentasMes(Integer numeroVentasMes) {
        this.numeroVentasMes = numeroVentasMes;
    }
}
