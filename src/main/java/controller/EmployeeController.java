package com.procesos.servicios.heteroevaluable3.controller;

import com.procesos.servicios.heteroevaluable3.dto.Employee;
import com.procesos.servicios.heteroevaluable3.service.EmployeeService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    //Servicio GET síncrono
    @GetMapping("/empleados/listar/sync")
    public ResponseEntity<List<Employee>> getEmployeesSync() {
        List<Employee> response = employeeService.getEmployeesSync();
        return ResponseEntity.ok(response);
    }

    //Servicio GET asíncrono
    @GetMapping("/empleados/listar/async")
    public ResponseEntity<String> getEmployeesAsync() {
        employeeService.getEmployeesAsync();
        return ResponseEntity.ok("OK");
    }
}
