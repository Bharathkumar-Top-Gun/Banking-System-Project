package com.TopGun.transaction_service.Service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "account-service") // Eureka service name
public interface AccountClient {

    @GetMapping("/accounts/{id}")
    AccountDto getAccountById(@PathVariable("id") Long id);
}
