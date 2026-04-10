package cloud.flui.demo.items;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Tag(name = "Items")
@RestController
@RequestMapping("/api/items")
public class ItemsController {

    private final ItemService service;

    public ItemsController(ItemService service) {
        this.service = service;
    }

    @Operation(summary = "List items")
    @GetMapping
    public Map<String, List<Item>> list() {
        return Map.of("items", service.list());
    }

    @Operation(summary = "Create item")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Item create(@Valid @RequestBody CreateItemRequest request) {
        return service.create(request.name(), request.description());
    }

    @Operation(summary = "Get item by ID")
    @GetMapping("/{id}")
    public Item get(@PathVariable String id) {
        return service.get(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    @Operation(summary = "Delete item by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Boolean>> delete(@PathVariable String id) {
        if (!service.delete(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found");
        }
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
