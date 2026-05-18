package com.example.demo.controller;

import com.example.demo.dto.EquipmentCreateRequestDto;
import com.example.demo.dto.EquipmentResponseDto;
import com.example.demo.service.EquipmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    // 1. Получить все
    @GetMapping("/all")
    public List<EquipmentResponseDto> getAll() {
        return equipmentService.getAllEquipment();
    }

    // 2. Получить по ID
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(equipmentService.getEquipmentById(id));
    }

    // 3. Только доступные
    @GetMapping("/available")
    public List<EquipmentResponseDto> getAvailable() {
        return equipmentService.getAvailableEquipment();
    }

    // 4. По категории
    @GetMapping("/category/{category}")
    public List<EquipmentResponseDto> getByCategory(@PathVariable String category) {
        return equipmentService.getByCategory(category);
    }

    // 5. Поиск по имени
    @GetMapping("/search")
    public List<EquipmentResponseDto> search(@RequestParam String name) {
        return equipmentService.searchByName(name);
    }

    // POST: Создать новое (для тестов)
    @PostMapping
    public ResponseEntity<EquipmentResponseDto> create(@Valid @RequestBody EquipmentCreateRequestDto dto) {
        return ResponseEntity.status(201).body(equipmentService.createEquipment(dto));
    }
}