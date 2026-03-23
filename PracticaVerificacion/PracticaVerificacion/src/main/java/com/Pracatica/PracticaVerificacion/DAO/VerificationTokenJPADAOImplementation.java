package com.Pracatica.PracticaVerificacion.DAO;

import com.Pracatica.PracticaVerificacion.JPA.VerificationTokenJPA;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class VerificationTokenJPADAOImplementation {
    
    @Autowired
    private EntityManager entityManager;
    
    @Transactional
    public void add(VerificationTokenJPA token) {
        entityManager.persist(token);
    }
    
}
