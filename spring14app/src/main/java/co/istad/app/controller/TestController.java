package co.istad.app.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestController {

    @Value("${my-api.key}")
    private String apiKey;

    @Value("${my-api.vendor}")
    private String apiVendor;

    @Value("${server.port}")
    private Integer port;

    @GetMapping("/test")
    public Map<String, Object> test() {
        return Map.of(
                "message", "Successfully",
                "apiKey", apiKey,
                "port", port,
                "apiVendor", apiVendor
        );
    }

}
