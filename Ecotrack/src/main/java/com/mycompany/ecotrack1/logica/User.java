
package com.mycompany.ecotrack1.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.io.Serializable;

@Entity //conecta la clase con la persistencia

public class User implements Serializable {
    
    @Id //conecta el id con la persistencia
    @GeneratedValue(strategy=GenerationType.AUTO)  //Genera un ID automatico para el usuario a crear. 
    private int id;
    private String nombreUsuario;
    private String contraseña;

    public User() { //constructor vacio
    }
    public User(int id, String nombreUsuario, String contraseña) { //constructor con atributos
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
    }
// get y set para cada atributo.
    public int getId() { 
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    
    
}
