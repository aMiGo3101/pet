package repository;

import model.Contact;
import java.util.List;

public interface ContactRepository {

    void save(Contact contact);

    List<Contact> findAll();

    List<Contact> findByName(String name);
}
