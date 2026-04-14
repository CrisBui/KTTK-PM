package com.kttk.controller;

import com.kttk.dto.NhanVienDTO;
import com.kttk.dto.MauVanTayDTO;
import com.kttk.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<List<NhanVienDTO>> getAllEmployees() {
        List<NhanVienDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<NhanVienDTO> getEmployeeById(@PathVariable Long id) {
        NhanVienDTO employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<NhanVienDTO> createEmployee(@RequestBody NhanVienDTO dto) {
        NhanVienDTO employee = employeeService.createEmployee(dto);
        return ResponseEntity.status(201).body(employee);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<NhanVienDTO> updateEmployee(@PathVariable Long id, @RequestBody NhanVienDTO dto) {
        NhanVienDTO employee = employeeService.updateEmployee(id, dto);
        return ResponseEntity.ok(employee);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("{\"message\": \"Employee deleted successfully\"}");
    }
    
    @PostMapping("/{employeeId}/fingerprints")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> addFingerprint(@PathVariable Long employeeId, @RequestBody MauVanTayDTO dto) {
        employeeService.addFingerprint(employeeId, dto);
        return ResponseEntity.status(201).body("{\"message\": \"Fingerprint added successfully\"}");
    }
}
