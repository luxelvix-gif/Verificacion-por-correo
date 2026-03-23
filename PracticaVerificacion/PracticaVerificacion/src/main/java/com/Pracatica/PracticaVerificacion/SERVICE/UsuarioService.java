package com.Pracatica.PracticaVerificacion.SERVICE;

import com.Pracatica.PracticaVerificacion.DAO.IUsuarioJPA;
import com.Pracatica.PracticaVerificacion.DAO.IUsuarioRepositoryDAO;
import com.Pracatica.PracticaVerificacion.DAO.IVerificationTokenRepository;
import com.Pracatica.PracticaVerificacion.DAO.VerificationTokenJPADAOImplementation;
import com.Pracatica.PracticaVerificacion.DTO.LoginRequest;
import com.Pracatica.PracticaVerificacion.JPA.Result;
import com.Pracatica.PracticaVerificacion.JPA.UsuarioJPA;
import com.Pracatica.PracticaVerificacion.JPA.VerificationTokenJPA;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private IUsuarioJPA iUsuarioJPA;

    @Autowired
    private IVerificationTokenRepository iVerificationTokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private IUsuarioRepositoryDAO iUsuarioRepositoryDAO;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private VerificationTokenJPADAOImplementation verificationTokenJPADAOImplementation;

    public Result agregarUsuario(UsuarioJPA usuarioJPA) {
        String passwordEncriptado = passwordEncoder.encode(usuarioJPA.getPassword());
        usuarioJPA.setPassword(passwordEncriptado);
        return iUsuarioJPA.AddUsuario(usuarioJPA);
    }

    @Transactional
    public Result verificarUsuario(String token) {
        Result result = new Result();
        VerificationTokenJPA verificationTokenJPA = iVerificationTokenRepository.findByToken(token);
        if (verificationTokenJPA == null) {
            result.correct = false;
            result.errorMessage = "Token invalido";
            result.status = 400;
            return result;
        }

        if (verificationTokenJPA.getExpiryDate().isBefore(LocalDateTime.now())) {
            result.correct = false;
            result.errorMessage = "Token expirado";
            result.status = 400;
            iVerificationTokenRepository.delete(verificationTokenJPA);
            return result;
        }
        UsuarioJPA usuarioJPA = verificationTokenJPA.getUsuarioJPA();
        usuarioJPA.setIsVerified(1);
        iVerificationTokenRepository.delete(verificationTokenJPA);

        result.correct = true;
        result.status = 200;
        return result;
    }

    public Result login(LoginRequest loginRequest) {
        Result result = new Result();
        try {
            UsuarioJPA usuarioJPA = iUsuarioRepositoryDAO.findByEmail(loginRequest.getEmail());
            if (usuarioJPA == null) {
                result.correct = false;
                result.errorMessage = "Usuario no encontrado";
                result.status = 404;
                return result;
            }
            if (usuarioJPA.getIsVerified() == 0) {
                result.correct = false;
                result.errorMessage = "La cuneta no ha sido verificada";
                result.status = 403;
                return result;
            }

            boolean passwordValido = passwordEncoder.matches(loginRequest.getPassword(), usuarioJPA.getPassword());
            if (!passwordValido) {
                result.correct = false;
                result.errorMessage = "Contraseña incorrecta";
                result.status = 401;
                return result;
            }
            result.correct = true;
            result.Object = usuarioJPA;
            result.status = 200;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }

        return result;
    }
    
    public Result reenviarCorreo(String email){
        Result result = new Result();
        try {
            UsuarioJPA usuarioJPA = iUsuarioRepositoryDAO.findByEmail(email);
            if (usuarioJPA == null) {
                result.correct = false;
                result.errorMessage = "El correo no existe";
                result.status =404;
                return result;
           }
            if (usuarioJPA.getIsVerified()==1) {
                result.correct = false;
                result.errorMessage = "El usuario ya esta verificado";
                result.status = 403;
                return result;
            }
            String token = UUID.randomUUID().toString();
            VerificationTokenJPA verificationTokenJPA = new VerificationTokenJPA(token, usuarioJPA);
            verificationTokenJPADAOImplementation.add(verificationTokenJPA);
            iUsuarioRepositoryDAO.save(usuarioJPA);
            emailService.enviarCorreoVerificacion(usuarioJPA.getEmail(), token);
            result.correct = true;
            result.status = 200;
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
}
