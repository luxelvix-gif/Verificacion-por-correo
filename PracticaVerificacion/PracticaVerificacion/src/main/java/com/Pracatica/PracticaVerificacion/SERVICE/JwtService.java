package com.Pracatica.PracticaVerificacion.SERVICE;

import io.jsonwebtoken.security.Keys;
import java.security.Key;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    
    private static final String SECRETE_KEY ="9b8e469dcae38ef6057b0e48ec064125534c7fe48b6649b7c63e558c1a92ccf8";
    
    private Key getSingKey(){
        return Keys.hmacShaKeyFor(SECRETE_KEY.getBytes());
    }
}
    