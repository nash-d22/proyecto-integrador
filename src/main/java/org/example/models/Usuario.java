package org.example.models;



public class Usuario {

    private String nombre, correo, contraseña, direccion, ciudad, departamento, estado, telefono, documento;
    private Integer id;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor con todos los parámetros
    public Usuario(String nombre, String correo, String contraseña, String direccion, String ciudad,
                   String departamento, String estado, String telefono, String documento, Integer id) {
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.departamento = departamento;
        this.estado = estado;
        this.telefono = telefono;
        this.documento = documento;
        this.id = id;
    }

    // Constructor simplificado para pruebas
    public Usuario(String nombre, String correo, Integer id) {
        this.nombre = nombre;
        this.correo = correo;
        this.id = id;
        this.contraseña = "****";
        this.direccion = "Calle Principal 123";
        this.ciudad = "Ciudad";
        this.departamento = "Departamento";
        this.estado = "Activo";
        this.telefono = "123-456-7890";
        this.documento = "DOC" + id;
    }

    @Override
    public String toString() {
        return String.format("ID: %-3d | Nombre: %-15s | Correo: %-20s | Tel: %-12s",
                id, nombre, correo, telefono);
    }

    // Versión detallada para mostrar si se necesita
    public String toStringDetallado() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", contraseña='" + contraseña + '\'' +
                ", direccion='" + direccion + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", departamento='" + departamento + '\'' +
                ", estado='" + estado + '\'' +
                ", telefono='" + telefono + '\'' +
                ", documento='" + documento + '\'' +
                ", id=" + id +
                '}';
    }

    // Getters y Setters (se mantienen igual)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContraseña() { return contraseña; }
    public void setContraseña(String contraseña) { this.contraseña = contraseña; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
}
