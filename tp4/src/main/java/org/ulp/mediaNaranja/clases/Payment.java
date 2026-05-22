/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp.mediaNaranja.clases;

import java.util.Date;

/**
 *
 * @author kamil
 */
public class Payment {
    private Date fecha;
    private double monto;
    private String concepto;
    private Single single;
    private TarjetaCred tarjetaCred;
    
    public Payment(){}

    public Payment(Date fecha, double monto, String concepto, Single single, TarjetaCred tarjetaCred) {
        this.fecha = fecha;
        this.monto = monto;
        this.concepto = concepto;
        this.single = single;
        this.tarjetaCred = tarjetaCred;
    }

    public void generarCobro() {}

    public void registrarPago() {}
}
