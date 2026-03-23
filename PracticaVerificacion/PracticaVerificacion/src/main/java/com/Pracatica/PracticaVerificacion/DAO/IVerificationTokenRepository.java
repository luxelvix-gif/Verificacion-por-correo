package com.Pracatica.PracticaVerificacion.DAO;

import com.Pracatica.PracticaVerificacion.JPA.VerificationTokenJPA;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVerificationTokenRepository
        extends JpaRepository<VerificationTokenJPA, Integer> {

    VerificationTokenJPA findByToken(String token);
}
