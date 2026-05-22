/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp.mediaNaranja.clases;

import java.util.Date; // o es mejor import java.sql.Date???


/**
 *
 * @author kamil
 */
public class TarjetaCred {
    private String titular;
    private String numero;
    private Date fechaExpira;
    private String banco;
    private int codigoSeguridad;
    
    public TarjetaCred(){}

    public TarjetaCred(String titular, String numero, Date fechaExpira, String banco, int codigoSeguridad) {
        this.titular = titular;
        this.numero = numero;
        this.fechaExpira = fechaExpira;
        this.banco = banco;
        this.codigoSeguridad = codigoSeguridad;
    }
    
    public void validarTarjeta(){}
}
