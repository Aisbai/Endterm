package com.transport.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "buses")
public class Bus {
    @Id
    private String id;
    
    @NotBlank(message = "Bus number is required")
    @Size(min = 3, max = 10, message = "Bus number must be between 3 and 10 characters")
    private String busNumber;
    
    @NotBlank(message = "License plate is required")
    private String licensePlate;
    
    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    @Max(value = 100, message = "Capacity cannot exceed 100")
    private Integer capacity;
    
    @NotBlank(message = "Model is required")
    private String model;
    
    private String driverName;
    
    @NotNull(message = "Active status is required")
    private Boolean isActive;
}