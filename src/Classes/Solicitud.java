/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author erick
 */
public class Solicitud {

    //atributos
    private int folio;
    private String nombreUsuario;
    private String departamento;
    private String descripcion;
    private String tipoProblema;
    private String prioridad;
    private String fechaRegistro;
    private String estado; 
    private String solucion;   

    //constructor simple
    public Solicitud(){
        this.solucion="";
    }
    
    //constructor con parámetros
    public Solicitud(int folio, String nombreUsuario, String departamento, String descripcion, String tipoProblema, String prioridad, String fechaRegistro){
        this.folio = folio;
        this.nombreUsuario = nombreUsuario;
        this.departamento = departamento;
        this.descripcion = descripcion;
        this.tipoProblema = tipoProblema;
        this.prioridad = prioridad;
        this.fechaRegistro = fechaRegistro;
        this.estado = "Pendiente";
        this.solucion = "";
    }

    //getters y setters
    public int getFolio() {
        return folio;
    }

    public void setFolio(int folio) {
        this.folio = folio;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipoProblema() {
        return tipoProblema;
    }

    public void setTipoProblema(String tipoProblema) {
        this.tipoProblema = tipoProblema;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getSolucion() {
        return solucion;
    }

    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }

    //toString
    @Override
    public String toString() {
        return "Solicitud con folio\n" + "Folio: " + folio + ", Nombre de Usuario: " + nombreUsuario + ", Departamento: " + departamento + ", Descripcion: " + descripcion + ", Tipo de Problema: " + tipoProblema + ", Prioridad: " + prioridad + ", Fecha de Registro: " + fechaRegistro + ", estado=" + estado + ", Solucion: " + solucion;
    }
    
    
}
