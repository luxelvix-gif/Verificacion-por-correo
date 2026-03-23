package com.Pracatica.PracticaVerificacion.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "verificationtoken")
public class VerificationTokenJPA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtoken")
    private int idToken;

    @OneToOne
    @JoinColumn(name = "idusuario")
    private UsuarioJPA usuarioJPA;

    @Column(name = "token")
    private String token;

    @Column(name = "expirydate")
    private LocalDateTime expiryDate;

    public VerificationTokenJPA() {
    }

    public VerificationTokenJPA(String token, UsuarioJPA usuarioJPA) {
        this.token = token;
        this.usuarioJPA = usuarioJPA;
        this.expiryDate = LocalDateTime.now().plusMinutes(5);
    }

    public int getIdToken() {
        return idToken;
    }

    public String getToken() {
        return token;
    }

    public UsuarioJPA getUsuarioJPA() {
        return usuarioJPA;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDateTime expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setIdToken(int idToken) {
        this.idToken = idToken;
    }

    public void setUsuarioJPA(UsuarioJPA usuarioJPA) {
        this.usuarioJPA = usuarioJPA;
    }

    public void setToken(String token) {
        this.token = token;
    }
    
    
}
