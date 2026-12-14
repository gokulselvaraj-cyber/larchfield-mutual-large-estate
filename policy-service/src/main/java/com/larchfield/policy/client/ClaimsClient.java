package com.larchfield.policy.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "claims-gateway", url = "${larchfield.claims.gateway-url}")
public interface ClaimsClient {
    @GetMapping("/claims/by-customer/{id}")
    List<Object> listClaims(@PathVariable("id") String customerId);
}
