package repository;

import model.Contact;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class TxtContactRepository implements ContactRepository {

    private final Path filePath;

    public TxtContactRepository(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    @Override
    public void save(Contact contact) {
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        )) {
            writer.write(
                    contact.getName() + ";" +
                            contact.getPhone() + ";" +
                            contact.getEmail()
            );
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Recording error в TXT", e);
        }
    }

    @Override
    public List<Contact> findAll() {
        List<Contact> contacts = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return contacts;
        }

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");

                if (parts.length == 3) {
                    contacts.add(new Contact(
                            parts[0],
                            parts[1],
                            parts[2]
                    ));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Reading error TXT", e);
        }

        return contacts;
    }

    @Override
    public List<Contact> findByName(String name) {
        List<Contact> result = new ArrayList<>();

        for (Contact contact : findAll()) {
            if (contact.getName().equalsIgnoreCase(name)) {
                result.add(contact);
            }
        }
        return result;
    }
}
