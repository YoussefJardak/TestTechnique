package id.my.app.compose;

import id.my.app.compose.entity.Device;
import id.my.app.compose.entity.DeviceState;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.context.annotation.Profile;
import id.my.app.compose.repository.DeviceRepository;



// @Profile("!test")
// @Component
// public class DeviceInitializer implements CommandLineRunner {

//     @Override
//     public void run(String... args) throws Exception {
//         RestTemplate restTemplate = new RestTemplate();
//         String url = "http://localhost:8080/devices";

//         Device d1 = new Device("iPhone 15", "Apple", DeviceState.AVAILABLE);
//         Device d2 = new Device("Galaxy S24", "Samsung", DeviceState.IN_USE);
//         Device d3 = new Device("Pixel 9", "Google", DeviceState.INACTIVE);

//         restTemplate.postForObject(url, d1, Device.class);
//         restTemplate.postForObject(url, d2, Device.class);
//         restTemplate.postForObject(url, d3, Device.class);

//         System.out.println("3 devices created successfully!");
//     }
// }

@Component
@Profile("!test")
public class DeviceInitializer implements CommandLineRunner {

    private final DeviceRepository repository;

    public DeviceInitializer(DeviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        repository.save(new Device("Samsung", "Galaxy S23", DeviceState.AVAILABLE));
        repository.save(new Device("Apple", "iPhone 15", DeviceState.AVAILABLE));
        repository.save(new Device("Xiaomi", "13 Pro", DeviceState.IN_USE));
    }
}

