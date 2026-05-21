package com.procesos.servicios.heteroevaluable3.service;

import com.procesos.servicios.heteroevaluable3.dto.Employee;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.concurrent.CompletableFuture;
import org.springframework.core.ParameterizedTypeReference;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final RestClient restClient;

    //Llamada síncrona
    public List<Employee> getEmployeesSync() {

        return restClient.get()
                .uri("/empleados/listar")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    //Llamada asíncrona
    @Async
    public CompletableFuture<Void> getEmployeesAsync() {

        try {
            String response = restClient.get()
                    .uri("/empleados/listar")
                    .retrieve()
                    .body(String.class);

            log.info("Respuesta async:");
            log.info(response);

        } catch (Exception e) {
            log.error("Error en llamada async", e);
        }
        return CompletableFuture.completedFuture(null);
    }
}