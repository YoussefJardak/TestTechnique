package id.my.app.compose.repository;

import id.my.app.compose.entity.Device;
import id.my.app.compose.entity.DeviceState;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
public interface DeviceRepository extends JpaRepository<Device, UUID> {

    List<Device> findByBrandIgnoreCase(String brand);

    List<Device> findByState(DeviceState state);
}
