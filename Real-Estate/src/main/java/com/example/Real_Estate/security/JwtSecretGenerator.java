package com.example.Real_Estate.security;


import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.SignatureAlgorithm;
import javax.crypto.SecretKey;

public class JwtSecretGenerator {
    public static void main(String[] args) {
        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256); // Generates a secure 256-bit key
        String base64Url = Encoders.BASE64URL.encode(key.getEncoded()); // URL-safe encoding
        System.out.println("YOUR_JWT_SECRET=" + base64Url);
    }
}


