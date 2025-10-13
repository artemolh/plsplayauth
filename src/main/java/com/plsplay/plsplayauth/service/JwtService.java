package com.plsplay.plsplayauth.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

	@Value("${app.jwt.secret}")
	String secret;
	@Value("${app.jwt.issuer}")
	String issuer;
	@Value("${app.jwt.access-ttl}")
	String accessTtl;
	@Value("${app.jwt.refresh-ttl}")
	String refreshTtl;

    public String generateAccessToken(Long userId, String userUuid, String mobilePhone, String role) {
        return buildToken(userUuid, parseDurationToSeconds(accessTtl), Map.of(
                "user_id", userId,
                "user_uuid", userUuid,
                "mobile_phone", mobilePhone,
                "role", role,
                "type", "access"
        ));
    }

    public String generateRefreshToken(Long userId, String userUuid) {
        return buildToken(userUuid, parseDurationToSeconds(refreshTtl), Map.of(
                "user_id", userId,
                "user_uuid", userUuid,
                "type", "refresh"
        ));
    }

	public Claims parseAndValidate(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(secret.getBytes())
				.requireIssuer(issuer)
				.build()
				.parseClaimsJws(token)
				.getBody();
	}

	private String buildToken(String subject, long ttlSeconds, Map<String, Object> claims) {
		Instant now = Instant.now();
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(subject)
				.setIssuer(issuer)
				.setIssuedAt(Date.from(now))
				.setExpiration(Date.from(now.plus(ttlSeconds, ChronoUnit.SECONDS)))
				.signWith(Keys.hmacShaKeyFor(secret.getBytes()), SignatureAlgorithm.HS256)
				.compact();
	}

	private static long parseDurationToSeconds(String isoDuration) {
		// Expect ISO-8601 durations (e.g. PT3H, P7D)
		return java.time.Duration.parse(isoDuration).getSeconds();
	}
}



