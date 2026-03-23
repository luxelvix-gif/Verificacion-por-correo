package com.Pracatica.PracticaVerificacion.DAO;

import com.Pracatica.PracticaVerificacion.JPA.UsuarioJPA;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioRepositoryDAO extends JpaRepository<UsuarioJPA, Integer>{
    
    UsuarioJPA findByEmail(String Email);
    
}
