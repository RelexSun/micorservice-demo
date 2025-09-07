package com.kshrd;

import org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.filter.FilterFunctions;
import org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.*;

@Configuration
public class GatewayRouteConfig {
    @Bean
    public RouterFunction<ServerResponse> userRoutes() {
        return GatewayRouterFunctions.route("user-service")
                .GET("/users/**", HandlerFunctions.http())
                .POST("/users/**", HandlerFunctions.http())
                .PUT("/users/**", HandlerFunctions.http())
                .before(BeforeFilterFunctions.uri("http://localhost:9001"))
                .filter(FilterFunctions.prefixPath("/api/v1"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> productRoutes() {
        return GatewayRouterFunctions.route("product-service")
                .GET("/products/**", HandlerFunctions.http())
                .POST("/products/**", HandlerFunctions.http())
                .PUT("/products/**", HandlerFunctions.http())
                .before(BeforeFilterFunctions.uri("http://localhost:9002"))
                .filter(FilterFunctions.prefixPath("/api/v1"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> orderRoutes() {
        return GatewayRouterFunctions.route("order-service")
                .GET("/orders/**", HandlerFunctions.http())
                .POST("/orders/**", HandlerFunctions.http())
                .PUT("/orders/**", HandlerFunctions.http())
                .before(BeforeFilterFunctions.uri("http://localhost:9003"))
                .filter(FilterFunctions.prefixPath("/api/v1"))
                .build();
    }
}
