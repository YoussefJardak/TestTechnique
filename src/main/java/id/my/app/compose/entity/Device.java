
package id.my.app.compose.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

import java.util.UUID;
import java.time.Instant;

import id.my.app.compose.entity.DeviceState;  
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.persistence.PrePersist;
import java.time.LocalDateTime;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


@Entity
@Table(name = "devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Schema(description = "Device unique identifier", example = "c2b4e2c2-6a6a-4d3b-a6bb-0c5b27c4a9f1")
    private UUID id;

    @Column(nullable = false)
    @Schema(example = "iPhone 15 pro max")
    private String name;

    @Column(nullable = false)
    @Schema(example = "Apple")
    private String brand;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(example = "AVAILABLE")
    private DeviceState state;

    @Column(nullable = false, updatable = false)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Instant creationTime;

    @PrePersist
void onCreate() {
    this.creationTime = Instant.now();
}


     public Device(String name, String brand, DeviceState state) {
        this.name = name;
        this.brand = brand;
        this.state = state;
    }
}
