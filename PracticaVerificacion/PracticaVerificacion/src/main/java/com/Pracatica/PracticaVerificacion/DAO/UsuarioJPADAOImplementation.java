package com.Pracatica.PracticaVerificacion.DAO;

import com.Pracatica.PracticaVerificacion.JPA.Result;
import com.Pracatica.PracticaVerificacion.JPA.RolJPA;
import com.Pracatica.PracticaVerificacion.JPA.UsuarioJPA;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioJPADAOImplementation implements IUsuarioJPA {

    @Autowired
    public EntityManager entityManager;

    @Override
    @Transactional
    public Result AddUsuario(UsuarioJPA usuarioJPA) {
        Result result = new Result();
        try {
            usuarioJPA.setIsVerified(0);
            RolJPA rol = new RolJPA();
            rol.setIdRol(2);
            usuarioJPA.setRolJPA(rol);
            entityManager.persist(usuarioJPA);
            entityManager.flush();
            result.correct = true;
            result.Object = usuarioJPA;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

}
