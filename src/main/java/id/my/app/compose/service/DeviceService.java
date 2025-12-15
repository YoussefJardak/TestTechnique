package id.my.app.compose.service;

import id.my.app.compose.entity.Device;
import id.my.app.compose.entity.DeviceState;
import id.my.app.compose.repository.DeviceRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional
public class DeviceService {

    private final DeviceRepository repository;

    public DeviceService(DeviceRepository repository) {
        this.repository = repository;
    }

    public Device create(Device device) {
        device.setCreationTime(Instant.now());
        return repository.save(device);
    }

    public Device update(UUID id, Device updated) {
        Device existing = getById(id);

        if (existing.getState() == DeviceState.IN_USE) {
            if (!Objects.equals(existing.getName(), updated.getName()))
                throw new IllegalStateException("Name cannot be updated while device is in use");
            if (!Objects.equals(existing.getBrand(), updated.getBrand()))
                throw new IllegalStateException("Brand cannot be updated while device is in use");
        }

        existing.setName(updated.getName());
        existing.setBrand(updated.getBrand());
        existing.setState(updated.getState());

        return existing;
    }

    public Device getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Device not found"));
    }

    public List<Device> getAll() {
        return repository.findAll();
    }

    public List<Device> getByBrand(String brand) {
        return repository.findByBrandIgnoreCase(brand);
    }

    public List<Device> getByState(DeviceState state) {
        return repository.findByState(state);
    }

    public void delete(UUID id) {
        Device device = getById(id);
        if (device.getState() == DeviceState.IN_USE) {
            throw new IllegalStateException("In-use devices cannot be deleted");
        }
        repository.delete(device);
    }
}
