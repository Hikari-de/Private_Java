package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class OrderFileStore {
    private final Path path;

    public OrderFileStore(String fileName) {
        this.path = Path.of(fileName);
    }

    public void save(List<Order> orders) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Order order : orders) {
                writer.write(order.getId() + "|" + order.getCustomer().getId() + "|"
                        + order.getProduct().getId() + "|" + order.getQuantity());
                writer.newLine();
            }
        }
    }

    public List<String> readLines() throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }
}
