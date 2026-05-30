package com.example.javainfrademo;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ClientInfoController {
    @GetMapping("/client-info")
    public Map<String, String> clientInfo(HttpServletRequest request) {
        return Map.of(
                "clientIp", request.getRemoteAddr(),
                "serverPort", String.valueOf(request.getServerPort()),
                "protocol", request.getProtocol()
        );
    }
}
