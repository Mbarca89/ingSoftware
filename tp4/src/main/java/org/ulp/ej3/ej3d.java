package org.ulp.ej3;

import java.util.List;

class Mascota {
    private String raza;
    private String tipo;
    private Duenio duenio;

    public Mascota(String raza, String tipo, Duenio duenio) {
        this.raza = raza;
        this.tipo = tipo;
        this.duenio = duenio;
    }
}
class Duenio {
    private String nombre;
    private List<Mascota> mascotas;

    public Duenio(String nombre, List<Mascota> mascotas) {
        this.nombre = nombre;
        this.mascotas = mascotas;
    }

    public void addMascota(Mascota mascota) {
        mascotas.add(mascota);
    }

    public List<Mascota> getMascotas() {
        return mascotas;
    }
}


