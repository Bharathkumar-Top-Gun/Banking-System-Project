package com.TopGun.transaction_service.Service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "account-service")
public interface AccountServiceClient {

    @PutMapping("/accounts/{accountId}/update-balance")
    Account updateBalance(@PathVariable Long accountId, @RequestParam Double amount);
}
