package cloud.flui.demo.items;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class ItemService {

    private final Map<String, Item> items = new LinkedHashMap<>();

    public ItemService() {
        String now = Instant.now().toString();
        items.put("1", new Item("1", "Welcome to Flui",
            "Your first demo item — feel free to delete it.", now));
        items.put("2", new Item("2", "Try the API",
            "Visit /docs to explore the OpenAPI documentation.", now));
    }

    public List<Item> list() {
        List<Item> sorted = new ArrayList<>(items.values());
        sorted.sort((a, b) -> b.createdAt().compareTo(a.createdAt()));
        return sorted;
    }

    public Optional<Item> get(String id) {
        return Optional.ofNullable(items.get(id));
    }

    public Item create(String name, String description) {
        String id = String.valueOf(System.currentTimeMillis());
        Item item = new Item(id, name, description, Instant.now().toString());
        items.put(id, item);
        return item;
    }

    public boolean delete(String id) {
        return items.remove(id) != null;
    }
}
