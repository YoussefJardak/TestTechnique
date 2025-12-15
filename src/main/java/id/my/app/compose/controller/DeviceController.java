package id.my.app.compose.controller;

import id.my.app.compose.entity.Device;
import id.my.app.compose.entity.DeviceState;
import id.my.app.compose.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/devices")
@Tag(name = "Devices API", description = "Manage devices")
public class DeviceController {

    private final DeviceService service;

    public DeviceController(DeviceService service) {
        this.service = service;
    }

    @Operation(
        summary = "Create a new device",
        responses = {
            @ApiResponse(responseCode = "201", description = "Device created",
                content = @Content(schema = @Schema(implementation = Device.class)))
        }
    )
    @PostMapping
    public ResponseEntity<Device> create(@RequestBody @Valid Device device) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(device));
    }

    @Operation(summary = "Get device by ID")
    @GetMapping("/{id}")
    public Device get(@PathVariable UUID id) {
        return service.getById(id);
    }

    @Operation(summary = "Get all devices")
    @GetMapping
    public List<Device> getAll(@RequestParam(required = false) String brand,
                               @RequestParam(required = false) DeviceState state) {
        if (brand != null) return service.getByBrand(brand);
        if (state != null) return service.getByState(state);
        return service.getAll();
    }

    @Operation(summary = "Update device (full)")
    @PutMapping("/{id}")
    public Device update(@PathVariable UUID id, @RequestBody Device device) {
        return service.update(id, device);
    }

    @Operation(summary = "Update device (partial)")
    @PatchMapping("/{id}")
    public Device partialUpdate(@PathVariable UUID id, @RequestBody Device device) {
        Device existing = service.getById(id);
        if (device.getName() != null) existing.setName(device.getName());
        if (device.getBrand() != null) existing.setBrand(device.getBrand());
        if (device.getState() != null) existing.setState(device.getState());
        return service.update(id, existing);
    }

    @Operation(summary = "Delete a device")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
