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

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipoProblema() {
        return tipoProblema;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public String getEstado() {
        return estado;
    }

    public String getSolucion() {
        return solucion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }
}
