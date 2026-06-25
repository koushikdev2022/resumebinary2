package rajeev.binary.teams.config;



import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import rajeev.binary.teams.admin.auth.dto.SuperAdminDto;
import rajeev.binary.teams.organization.dto.OrganizationDto;
import rajeev.binary.teams.user.dto.UserDto;


@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public Claims extractAllClaims(String token) {
        return Jwts
                .parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    public Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }


    // 2. Helper method to build the token
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .claims(claims)                   // Set extra claims
                .subject(subject)                 // Set the "sub" (username)
                .issuedAt(new Date(System.currentTimeMillis())) // "iat"
                .expiration(new Date(System.currentTimeMillis() + expiration)) // "exp"
                .signWith(getSignKey())           // Sign with your secret key
                .compact();
    }
    public String generateOrganizationToken(OrganizationDto organizationDto) {
        Map<String, Object> claims = new HashMap<>();
        // You can add roles or other info to claims here if needed
        claims.put("id", organizationDto.getId());
        claims.put("role", "OR");
        claims.put("email",organizationDto.getEmail());
        claims.put("name",organizationDto.getName());
        claims.put("phone",organizationDto.getMobile());
        claims.put("status",organizationDto.getStatusId());
        return createToken(claims, organizationDto.getEmail());
    }
    public String generateSuperAdminToken(SuperAdminDto superAdminDto) {
        Map<String, Object> claims = new HashMap<>();
        // You can add roles or other info to claims here if needed
        claims.put("id", superAdminDto.getId());
        claims.put("role", "SUPERADMIN");
        claims.put("email",superAdminDto.getEmail());
        claims.put("name",superAdminDto.getFullName());
        claims.put("phone",superAdminDto.getMobile());
        claims.put("status",superAdminDto.getStatusId());
        return createToken(claims, superAdminDto.getEmail());
    }
    public String generateUserToken(UserDto userDto) {
        Map<String, Object> claims = new HashMap<>();
        // You can add roles or other info to claims here if needed
        claims.put("id", userDto.getId());
        claims.put("role", "USER");
        claims.put("email",userDto.getEmail());
        claims.put("name",userDto.getFullName());
        claims.put("phone",userDto.getMobile());
        claims.put("status",userDto.getStatusId());
        return createToken(claims, userDto.getEmail());
    }




    private SecretKey getSignKey() {
        // Change from BASE64 decode to UTF-8 getBytes
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

}
