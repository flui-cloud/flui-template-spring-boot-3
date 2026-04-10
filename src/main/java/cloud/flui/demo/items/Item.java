package cloud.flui.demo.items;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Demo item")
public record Item(
    @Schema(example = "1") String id,
    @Schema(example = "Welcome to Flui") String name,
    @Schema(example = "Your first demo item") String description,
    @Schema(example = "2026-04-10T15:00:00Z") String createdAt
) {}
