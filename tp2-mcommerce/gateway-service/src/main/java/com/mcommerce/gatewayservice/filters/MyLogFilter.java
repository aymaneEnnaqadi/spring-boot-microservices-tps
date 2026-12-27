package com.mcommerce.gatewayservice.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Equivalent of the TP's MyZuulLogFilter ("pre" filter).
 * Runs BEFORE the request is forwarded to the microservice.
 */
@Component
public class MyLogFilter implements GlobalFilter, Ordered {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("**** MyLogFilter : Requête interceptée ! L'URL est : {}", exchange.getRequest().getURI());
        return chain.filter(exchange); // continue to the next filter, then to the microservice
    }

    @Override
    public int getOrder() {
        return 1; // same role as filterOrder() in Zuul
    }
}
