/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp;

/**
 *
 * @author kamil
 */

enum Level{
    Bajo,
    Medio,
    Alto
}

public class Profile {
    private double estatura;
    private double peso;
    private String ojos;
    private String pelo;
    private Level nivelCultural;
    private Level carinioso;
    private Level companerismo;
    private Level alegre;
    private Level extrovertido;
    private String aficiones;
        private Single single;

    public Profile() {}

    public Profile(double estatura, double peso, String ojos, String pelo, Level nivelCultural, Level carinioso, Level companerismo, Level alegre, Level extrovertido, String aficiones) {
        this.estatura = estatura;
        this.peso = peso;
        this.ojos = ojos;
        this.pelo = pelo;
        this.nivelCultural = nivelCultural;
        this.carinioso = carinioso;
        this.companerismo = companerismo;
        this.alegre = alegre;
        this.extrovertido = extrovertido;
        this.aficiones = aficiones;
    }
}
