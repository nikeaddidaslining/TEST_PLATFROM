package com.testplatform.controller;

import com.testplatform.dto.AuthTokenResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * 获取 Bearer Token，供内网造数接口鉴权使用。
 * 配置内网鉴权地址后，本接口会请求该地址并将返回的 token 转给前端。
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RestTemplate restTemplate = new RestTemplate();

    /** 内网鉴权接口地址，未配置时返回演示 token */
    @Value("${app.auth.token-url:}")
    private String tokenUrl;

    /**
     * 获取 Bearer Token。
     * 若配置了 app.auth.token-url，则请求该地址（可传 body）；否则返回演示 token。
     */
    @PostMapping("/token")
    public ResponseEntity<AuthTokenResponse> getToken(@RequestBody(required = false) Map<String, Object> body) {
        AuthTokenResponse result = new AuthTokenResponse();
        if (tokenUrl != null && !tokenUrl.isBlank()) {
            try {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body != null ? body : Map.of(), headers);
                ResponseEntity<Map> resp = restTemplate.exchange(tokenUrl, HttpMethod.POST, entity, Map.class);
                Map<String, Object> respBody = resp.getBody();
                if (respBody != null) {
                    String token = firstNonNull(
                            (String) respBody.get("token"),
                            (String) respBody.get("access_token"),
                            (String) respBody.get("accessToken"),
                            respBody.get("data") != null ? respBody.get("data").toString() : null);
                    if (token != null && !token.isBlank()) {
                        result.setToken(token);
                        return ResponseEntity.ok(result);
                    }
                }
            } catch (Exception e) {
                result.setToken("");
                return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(result);
            }
        }
        // 未配置 token-url 时返回演示 token，便于本地调试
        result.setToken("DEMO-BEARER-TOKEN-PLEASE-CONFIGURE-TOKEN-URL");
        return ResponseEntity.ok(result);
    }

    private static String firstNonNull(String... values) {
        for (String v : values) {
            if (v != null && !v.isBlank()) return v;
        }
        return null;
    }
}
