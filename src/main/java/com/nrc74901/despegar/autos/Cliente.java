package com.nrc74901.despegar.autos;

public class Cliente {
    private final int id;
    private final String correo;
    private final String nombres;
    private final String apellidos;
    private final String tipoDocumento;
    private final String dni;

    public Cliente(int id, String correo, String nombres, String apellidos, String tipoDocumento, String dni) {
        this.id = id;
        this.correo = correo;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.tipoDocumento = tipoDocumento;
        this.dni = dni;
    }

    public int getId() {
        return id;
    }

    public String getCorreo() {
        return correo;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public String getDni() {
        return dni;
    }
}
