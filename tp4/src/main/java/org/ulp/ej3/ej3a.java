package org.ulp.ej3;

import java.util.List;

class Contacto {
    private String nombre;
    private String telefono;

    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }
}

class Grupo {
    private String nombre;
    private List<Contacto> contactos;

    public Grupo(String nombre, List<Contacto> contactos) {
        this.nombre = nombre;
        this.contactos = contactos;
    }

    public void addContacto (Contacto contacto) {
        contactos.add(contacto);
    }
}