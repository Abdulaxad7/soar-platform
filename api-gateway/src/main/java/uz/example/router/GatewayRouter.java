package uz.example.router;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRouter {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route for auth-service
                .route("auth_route", r -> r.path("/api/v1/auth/**", "/api/v1/users/**", "/api/v1/customers/")
                        .uri("lb://auth-service"))

                // Route for order-service
                .route("order_route", r -> r.path("/api/v1/orders/**")
                        .uri("lb://order-service"))

                // Route for inventory-service
                .route("inventory_route", r -> r.path("/api/v1/products/**")
                        .uri("lb://inventory-service"))

                // Route for report-service
                .route("report_route", r -> r.path("/api/v1/reports/**")
                        .uri("lb://report-service"))

                .build();
    }

}
