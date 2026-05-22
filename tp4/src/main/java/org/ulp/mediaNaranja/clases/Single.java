/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp.mediaNaranja.clases;

import org.ulp.mediaNaranja.enums.ECivil;

import java.util.List;
import java.util.Scanner;

/**
 * @author kamil
 */
public class Single {
    private String dni;
    private String nombreCompleto;
    private String direccion;
    private String localidad;
    private String email;
    private ECivil estadoCivil;
    private int edad;
    private String sexo;
    private boolean hijos;
    private String crush;
    private String usuario;
    private String password;
    private boolean activoBusqueda;
    private boolean matched;
    private Profile profile;
    private Prefer prefer;
    private TarjetaCred tarjetaCread;
    private List<StoryMatch> storyMatches;
    private List<Payment> pagos;

    public Single() {
    }

    public Single(String dni, String nombreCompleto, String direccion, String localidad, String email, ECivil estadoCivil, int edad, String sexo, boolean hijos, String crush, String usuario, String password) {
        this.dni = dni;
        this.nombreCompleto = nombreCompleto;
        this.direccion = direccion;
        this.localidad = localidad;
        this.email = email;
        this.estadoCivil = estadoCivil;
        this.edad = edad;
        this.sexo = sexo;
        this.hijos = hijos;
        this.crush = crush;
        this.usuario = usuario;
        this.password = password;
    }
    
    
    //METODOS
    public void registrarse() {}
    
    public void iniciarSesion(){}
    
    public void updateProfile(Profile profile) {
        this.profile = profile;
    }

    public void updatePrefer(Prefer prefer) {
        this.prefer = prefer;
    }

    public void agregarStoryMatch(StoryMatch storyMatch) {
        storyMatches.add(storyMatch);
    }

    public void agregarPago(Payment payment) {
        pagos.add(payment);
    }

    public void darseDeBaja() {
        this.activoBusqueda = false;
    }

    public void modificarDatos() {}

    public void abrirVideoChat() {}

}


