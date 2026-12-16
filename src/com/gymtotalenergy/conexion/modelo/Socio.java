package com.gymtotalenergy.conexion.modelo;

public class Socio {

    private int idSocio;
    private String documento;
    private String nombreCompleto;
    private String correo;
    private String telefono;
    private String tipoMembresia;
    private String estado;

    public Socio() {
    }

    public Socio(String documento, String nombreCompleto, String correo, String telefono, String tipoMembresia, String estado) {
        this.documento = documento;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.telefono = telefono;
        this.tipoMembresia = tipoMembresia;
        this.estado = estado;
    }

    public int getIdSocio() { return idSocio; }
    public void setIdSocio(int idSocio) { this.idSocio = idSocio; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getTipoMembresia() { return tipoMembresia; }
    public void setTipoMembresia(String tipoMembresia) { this.tipoMembresia = tipoMembresia; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
