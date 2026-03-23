package com.Pracatica.PracticaVerificacion.DAO;

import com.Pracatica.PracticaVerificacion.JPA.Result;
import com.Pracatica.PracticaVerificacion.JPA.UsuarioJPA;


public interface IUsuarioJPA {
   
    Result AddUsuario(UsuarioJPA usuarioJPA);
    
}
