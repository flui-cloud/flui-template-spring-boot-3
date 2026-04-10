package cloud.flui.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@Tag(name = "Health")
@RestController
@RequestMapping("/api")
public class HealthController {

    private final long startTime = System.currentTimeMillis();

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    @Operation(summary = "Health check")
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "ok",
            "appName", appName,
            "version", appVersion,
            "uptime", (System.currentTimeMillis() - startTime) / 1000,
            "timestamp", Instant.now().toString()
        );
    }
}
