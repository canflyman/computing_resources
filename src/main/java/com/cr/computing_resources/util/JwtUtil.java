package com.cr.computing_resources.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.cr.computing_resources.common.LoginUser;

import java.util.Date;

public class JwtUtil {

    private static final String SECRET = "computing_resources_secret_key_2026";
    private static final long EXPIRE = 1000 * 60 * 60 * 24; // 24小时
    private static final String ISSUER = "computing_resources";
    private static final Algorithm ALGORITHM = Algorithm.HMAC256(SECRET);

    public static String generateToken(Integer userId, String role) {
        Date now = new Date();
        Date expire = new Date(now.getTime() + EXPIRE);
        return JWT.create()
                .withIssuer(ISSUER)
                .withClaim("userId", userId)
                .withClaim("role", role)
                .withIssuedAt(now)
                .withExpiresAt(expire)
                .sign(ALGORITHM);
    }

    public static LoginUser parseToken(String token) {
        JWTVerifier verifier = JWT.require(ALGORITHM).withIssuer(ISSUER).build();
        DecodedJWT decoded = verifier.verify(token);
        Integer userId = decoded.getClaim("userId").asInt();
        String role = decoded.getClaim("role").asString();
        return new LoginUser(userId, role);
    }
}
