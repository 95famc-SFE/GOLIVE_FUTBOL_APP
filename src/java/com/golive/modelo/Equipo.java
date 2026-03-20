package com.golive.modelo;

public class Equipo {
    private int id_equipo;
    private String nombre;
    private String entrenador;
    private String logo_url;
    private int FK_id_torneo;
    private int FK_id_usuario_manager;

    // Constructor vacío (Obligatorio para Java Web)
    public Equipo() {}

    // Getters y Setters (Escríbelos para practicar o usa Alt+Insert)
    public int getId_equipo() { return id_equipo; }
    public void setId_equipo(int id_equipo) { this.id_equipo = id_equipo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEntrenador() { return entrenador; }
    public void setEntrenador(String entrenador) { this.entrenador = entrenador; }

    public String getLogo_url() { return logo_url; }
    public void setLogo_url(String logo_url) { this.logo_url = logo_url; }

    public int getFK_id_torneo() { return FK_id_torneo; }
    public void setFK_id_torneo(int FK_id_torneo) { this.FK_id_torneo = FK_id_torneo; }

    public int getFK_id_usuario_manager() { return FK_id_usuario_manager; }
    public void setFK_id_usuario_manager(int FK_id_usuario_manager) { this.FK_id_usuario_manager = FK_id_usuario_manager; }
}