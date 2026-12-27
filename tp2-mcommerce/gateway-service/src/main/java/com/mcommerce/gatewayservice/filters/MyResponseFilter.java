package com.mcommerce.gatewayservice.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Equivalent of the TP's MyZuulReponseFilter ("post" filter).
 * Changes every response's HTTP status to 400.
 *
 * TP step: test it once (Postman shows "400 Bad Request" but the JSON still arrives),
 * then set ACTIVE to false, the equivalent of shouldFilter() returning false.
 */
@Component
public class MyResponseFilter implements GlobalFilter, Ordered {

    private static final boolean ACTIVE = false; // set to false after the test

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        if (!ACTIVE) {
            return chain.filter(exchange);
        }
        // "post" logic: runs just before the response is sent back to the client
        exchange.getResponse().beforeCommit(() -> {
            exchange.getResponse().setStatusCode(HttpStatus.BAD_REQUEST);
            log.info(" *** MyResponseFilter : CODE HTTP {} **** ", exchange.getResponse().getStatusCode());
            return Mono.empty();
        });
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
