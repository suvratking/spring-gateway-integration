package com.javatechie.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SpringGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringGatewayApplication.class, args);
    }

    /*@Autowired
    private AuthClient authClient;

    @PostConstruct
    public void test(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJkZWVwYUBkZWVwYS5jb20iLCJpYXQiOjE3MzQ1NDYzODgsImV4cCI6MTczNDYzMjc4OH0.x6AvQ3CKzYW-uZ6dPNxg2MEDo2fp8TSLF-TX-GZFSlg";
        var tokenValid = authClient.isTokenValid(token);
        System.out.println("Token ============== " + tokenValid);
    }*/

}
