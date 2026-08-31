package com.wing.customerservice.webclient;


import com.wing.customerservice.exception.AccountServiceUnavailableException;
import com.wing.customerservice.exception.BusinessException;
import com.wing.customerservice.exception.ErrorCode;
import com.wing.customerservice.model.AccountDto;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientException;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class AccountClient {

    private final WebClient accountWebClient;

    public AccountDto getAccount(Long id) {
        try {
            return accountWebClient.get()
                    .uri("/api/v1/accounts/{id}", id)
                    .retrieve()
                    .onStatus(status -> status.value() == HttpStatus.NOT_FOUND.value(), response ->
                            Mono.error(new BusinessException(
                                    ErrorCode.CUSTOMER_NOT_FOUND, "customer not found with id: " + id)))
                    .onStatus(HttpStatusCode::is4xxClientError, response ->
                            Mono.error(new BusinessException(
                                    ErrorCode.CUSTOMER_NOT_FOUND, "Customer service rejected request for id: " + id)))
                    .onStatus(HttpStatusCode::is5xxServerError, response ->
                            Mono.error(new AccountServiceUnavailableException(
                                    "Account service returned a server error", null)))
                    .bodyToMono(AccountDto.class)
                    .block(Duration.ofSeconds(5));
        } catch (WebClientRequestException | IllegalStateException e) {
            throw new AccountServiceUnavailableException("Could not reach account service", e);
        }
    }
}