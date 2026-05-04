package com.security.jwt;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

//import com.sun.crypto.provider.HmacSHA1;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    
    public final String secret = "Aadarsh@123Aadarsh@123Aadarsh@123Aadarsh@123Aadarsh@123Aadarsh@123";

	public SecretKey getKey() {
		// Secret is a plain-text string, not Base64. Use UTF-8 bytes for the HMAC key.
		byte[] key = secret.getBytes(StandardCharsets.UTF_8);
		return Keys.hmacShaKeyFor(key);
	}

	public String generateToken(String username) {
		// TODO Auto-generated method stub
		Map<String,Object> claims=new HashMap<String, Object>();
		return Jwts.builder()
				.claims(claims)
				.subject(username)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+60*30*1000))
				.signWith(getKey(),SignatureAlgorithm.HS256)
				.compact();
	}

    
	public boolean isNotExpiredToken(String token) {
		Claims claim = extractAllClaims(token);
		Date expiration = claim.getExpiration();
		if (expiration == null) {
			return false;
		}
		return expiration.after(new Date());
	}
    
	public boolean validateToken(String token, UserDetails user) {
		String userName = extractUsername(token);
		return (userName.equals(user.getUsername()) && isNotExpiredToken(token));
	}
    
    
	public String extractUsername(String token) {
		// TODO Auto-generated method stub
		Claims claim=extractAllClaims(token);
		return claim.getSubject();
	}
    
	public Claims extractAllClaims(String token) {
		return Jwts.parser()
//				.setSigningKey(getKey())
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}

}
