package com.example.demo.service;

import com.example.demo.dto.EquipmentCreateRequestDto;
import com.example.demo.dto.EquipmentResponseDto;
import com.example.demo.entity.Equipment;
import com.example.demo.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentService {

    @Autowired
    private EquipmentRepository equipmentRepository;

    // 1. Получить все оборудование
    public List<EquipmentResponseDto> getAllEquipment() {
        return equipmentRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // 2. Получить по ID
    public EquipmentResponseDto getEquipmentById(Long id) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Оборудование не найдено"));
        return convertToDto(equipment);
    }

    // 3. Получить доступное оборудование
    public List<EquipmentResponseDto> getAvailableEquipment() {
        return equipmentRepository.findByIsAvailableTrue().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // 4. Поиск по категории
    public List<EquipmentResponseDto> getByCategory(String category) {
        return equipmentRepository.findByCategory(category).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // 5. Поиск по названию (частичное совпадение)
    public List<EquipmentResponseDto> searchByName(String keyword) {
        return equipmentRepository.findByNameContainingIgnoreCase(keyword).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Создание нового оборудования
    public EquipmentResponseDto createEquipment(EquipmentCreateRequestDto dto) {
        Equipment equipment = new Equipment();
        equipment.setName(dto.getName());
        equipment.setCategory(dto.getCategory());
        equipment.setPricePerDay(dto.getPricePerDay());
        equipment.setDescription(dto.getDescription());
        equipment.setAvailable(true); // По умолчанию доступно

        Equipment saved = equipmentRepository.save(equipment);
        return convertToDto(saved);
    }

    // Приватный метод для конвертации Entity -> DTO
    private EquipmentResponseDto convertToDto(Equipment equipment) {
        return new EquipmentResponseDto(
                equipment.getId(),
                equipment.getName(),
                equipment.getCategory(),
                equipment.getPricePerDay(),
                equipment.isAvailable(),
                equipment.getDescription()
        );
    }
}