package cloud.flui.demo.items;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateItemRequest(
    @NotBlank @Size(min = 1, max = 100)
    @Schema(minLength = 1, maxLength = 100) String name,

    @NotBlank @Size(min = 1, max = 500)
    @Schema(minLength = 1, maxLength = 500) String description
) {}
