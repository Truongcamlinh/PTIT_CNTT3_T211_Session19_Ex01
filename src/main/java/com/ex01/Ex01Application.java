package com.ex01;

import io.jsonwebtoken.Claims;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class Ex01Application {
    public static void main(String[] args) {
        TokenService tokenService = new TokenService();

        String token = tokenService.generateAccessToken("khanh_an");

        Claims claims = tokenService.getClaims(token);

        Date issuedAt = claims.getIssuedAt();
        Date expiration = claims.getExpiration();

        long durationMs = expiration.getTime() - issuedAt.getTime();
        long durationMinutes = TimeUnit.MILLISECONDS.toMinutes(durationMs);

        System.out.println("Token: " + token);
        System.out.println("Thời điểm tạo token: " + issuedAt);
        System.out.println("Thời điểm hết hạn token: " + expiration);
        System.out.println("Thời gian sống của token: " + durationMinutes + " phút");
        System.out.println("Token hợp lệ: " + tokenService.validateToken(token));
    }
}
