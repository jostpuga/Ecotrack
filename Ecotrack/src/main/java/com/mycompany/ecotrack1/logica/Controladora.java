
package com.mycompany.ecotrack1.logica;

import com.mycompany.ecotrack1.persistencia.ControladoraPersistencia;
import java.util.List;


public class Controladora {
    
    ControladoraPersistencia controlPersis = new ControladoraPersistencia(); //conecta la logica con la persistencia. 

   public String validarUser(String user, char[] passwordChars) {

    String password = new String(passwordChars);
    List<User> listaUsuarios = controlPersis.traerUsuarios();
   //Ciclo que permite 
    for (User usu : listaUsuarios) {

        if (usu.getNombreUsuario().equals(user)) {

            if (usu.getContraseña().equals(password)) {
                return "Usuario y contraseña correctos. Bienvenido a Ecotrack!";
            } else {
                return "Contraseña incorrecta";
            }
        }
    }

    return "Usuario no encontrado";
}
    
}
