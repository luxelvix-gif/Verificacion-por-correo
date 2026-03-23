package com.Pracatica.PracticaVerificacion.RESTCONTROLLER;

import com.Pracatica.PracticaVerificacion.DAO.VerificationTokenJPADAOImplementation;
import com.Pracatica.PracticaVerificacion.DTO.LoginRequest;
import com.Pracatica.PracticaVerificacion.DTO.ReenvioCorreo;
import com.Pracatica.PracticaVerificacion.JPA.Result;
import com.Pracatica.PracticaVerificacion.JPA.UsuarioJPA;
import com.Pracatica.PracticaVerificacion.JPA.VerificationTokenJPA;
import com.Pracatica.PracticaVerificacion.SERVICE.EmailService;
import com.Pracatica.PracticaVerificacion.SERVICE.UsuarioService;
import java.util.UUID;
import oracle.jdbc.driver.Representation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UsuarioRestcontroller {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private VerificationTokenJPADAOImplementation verificationTokenJPADAOImplementation;
    @Autowired
    private EmailService emailService;

    @PostMapping("/add")
    public ResponseEntity<Result> addUsuario(@RequestBody UsuarioJPA usuarioJPA) {
        Result result = new Result();
        try {
            result = usuarioService.agregarUsuario(usuarioJPA);
            if (result.correct) {
                UsuarioJPA nuevo = (UsuarioJPA) result.Object;
                String token = UUID.randomUUID().toString();
                VerificationTokenJPA verificationToken = new VerificationTokenJPA(
                        token,
                        nuevo);
                verificationTokenJPADAOImplementation.add(verificationToken);
                emailService.enviarCorreoVerificacion(usuarioJPA.getEmail(), token);

                result.status = 201;
            } else {
                result.status = 400;
            }
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            result.status = 500;
        }
        return ResponseEntity.status(result.status).body(result);
    }

    @GetMapping("/verify")
    public ResponseEntity<Result> verificar(@RequestParam String token) {
        Result result = usuarioService.verificarUsuario(token);
        return ResponseEntity.status(result.status).body(result);
    }

    @PostMapping("/login")
    public ResponseEntity<Result> login(@RequestBody LoginRequest loginRequest) {
        Result result = usuarioService.login(loginRequest);
        return ResponseEntity.status(result.status).body(result);
    }

    @PostMapping("/reenviar-verificacion")
    public ResponseEntity<Result> reenviarCorreo(@RequestBody ReenvioCorreo reenvioCorreo) {
        Result result = usuarioService.reenviarCorreo(reenvioCorreo.getEmail());
        if (result.status == 200) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }
}
