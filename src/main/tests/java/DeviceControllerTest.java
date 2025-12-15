package id.my.app.compose.tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import id.my.app.compose.entity.Device;
import id.my.app.compose.entity.DeviceState;
import id.my.app.compose.repository.DeviceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
public class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DeviceRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    private Device device1;

    @BeforeEach
    public void setup() {
        repository.deleteAll();
        device1 = new Device("iPhone 15", "Apple", DeviceState.AVAILABLE);
        device1 = repository.save(device1);
    } 

    @Test
    public void testCreateDevice() throws Exception {
        Device device = new Device("Galaxy S24", "Samsung", DeviceState.IN_USE);

        mockMvc.perform(post("/devices")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(device)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Galaxy S24"))
                .andExpect(jsonPath("$.brand").value("Samsung"))
                .andExpect(jsonPath("$.state").value("IN_USE"));
    }

    @Test
    public void testGetDeviceById() throws Exception {
        mockMvc.perform(get("/devices/" + device1.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("iPhone 15"))
                .andExpect(jsonPath("$.brand").value("Apple"));
    }

    @Test
    public void testGetAllDevices() throws Exception {
        Device device2 = new Device("Pixel 9", "Google", DeviceState.INACTIVE);
        repository.save(device2);

        mockMvc.perform(get("/devices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    public void testGetDevicesByBrand() throws Exception {
        mockMvc.perform(get("/devices?brand=Apple"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].brand").value("Apple"));
    }

    @Test
    public void testGetDevicesByState() throws Exception {
        mockMvc.perform(get("/devices?state=AVAILABLE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].state").value("AVAILABLE"));
    }

    @Test
    public void testFullUpdateDevice() throws Exception {
        device1.setName("iPhone 15 Pro");
        device1.setBrand("Apple");
        device1.setState(DeviceState.IN_USE);

        mockMvc.perform(put("/devices/" + device1.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(device1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("iPhone 15 Pro"))
                .andExpect(jsonPath("$.state").value("IN_USE"));
    }

    @Test
    public void testPartialUpdateDevice() throws Exception {
        String patchJson = "{\"state\":\"INACTIVE\"}";

        mockMvc.perform(patch("/devices/" + device1.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(patchJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.state").value("INACTIVE"));
    }

    @Test
    public void testDeleteDevice() throws Exception {
        mockMvc.perform(delete("/devices/" + device1.getId()))
                .andExpect(status().isNoContent());
    }

    @Test
    public void testCannotDeleteInUseDevice() throws Exception {
        device1.setState(DeviceState.IN_USE);
        repository.save(device1);

        mockMvc.perform(delete("/devices/" + device1.getId()))
                .andExpect(status().isInternalServerError());
    }

