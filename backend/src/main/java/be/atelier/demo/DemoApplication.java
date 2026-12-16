// backend/src/main/java/be/atelier/demo/DemoApplication.java
package be.atelier.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@SpringBootApplication
@RestController
public class DemoApplication {
  @Value("${APP_ENV:local}") String env;
  @Value("${APP_VERSION:dev}") String version;

  @GetMapping("/api/hello")
  public Map<String, String> hello() {
    return Map.of("message", "Bonjour Infrabel", "env", env, "version", version);
  }

  public static void main(String[] args) { SpringApplication.run(DemoApplication.class, args); }
}