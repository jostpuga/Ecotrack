
package com.mycompany.ecotrack1.persistencia;

import com.mycompany.ecotrack1.logica.User;
import java.util.List;


public class ControladoraPersistencia {

   
    
    UserJpaController usuJPA = new UserJpaController();
    
     public List<User> traerUsuarios() {
         
        return usuJPA.findUserEntities();   //selecciona todos los usuarios
    }
    
}
