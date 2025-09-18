package com.kshrd;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.factory.rewrite.ModifyResponseBodyGatewayFilterFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class GatewayErrorConfig implements GlobalFilter, Ordered {


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            // Check response status and modify if needed
            System.out.println(exchange.getResponse());
            if (exchange.getResponse().getStatusCode() != null &&
                    exchange.getResponse().getStatusCode().isError()) {
                System.out.println(exchange.getResponse().getStatusCode());
                // Extract error details from downstream service response
                // (e.g., parse JSON error body)
                // Modify gateway's response (e.g., add custom headers,
                // change response body)
            }
        }));
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
