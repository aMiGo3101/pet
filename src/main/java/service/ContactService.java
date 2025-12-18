package service;

import model.Contact;
import repository.ContactRepository;

import java.util.List;

public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public void addContact(String name, String phone, String email) {
        repository.save(new Contact(name, phone, email));
    }

    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    public List<Contact> searchByName(String name) {
        return repository.findByName(name);
    }
}
