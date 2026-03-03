package net.achbani.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("patient-route", r -> r.path("/api/patients/**")
                        .uri("lb://patient-service"))
                .route("medical-route", r -> r.path("/api/medical-records/**")

                        .uri("lb://MEDICAL-RECORD-SERVICE"))
                .route("appointment-route", r -> r.path("/api/appointments/**")

                        .uri("lb://APPOINTMENT-SERVICE"))
                .build();
    }
}
