package org.ulp.ej3;

class Persona {
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

}

class Carrera {
    private String nombre;
    private String fecha;

    public Carrera(String nombre, String fecha) {
        this.nombre = nombre;
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }
}

class Apuesta {
    private double monto;
    private String fecha;
    private Persona persona;
    private Carrera carrera;

    public Apuesta(double monto, String fecha, Persona persona, Carrera carrera) {
        this.monto = monto;
        this.fecha = fecha;
        this.persona = persona;
        this.carrera = carrera;
    }

    public Persona getPersona() {
        return persona;
    }

    public Carrera getCarrera() {
        return carrera;
    }
}
