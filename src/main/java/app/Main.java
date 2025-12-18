package app;

import repository.ContactRepository;
import repository.TxtContactRepository;
import service.ContactService;

public class Main {

    public static void main(String[] args) {

        ContactRepository repository =
                new TxtContactRepository("contacts.txt");

        ContactService service = new ContactService(repository);

        service.addContact("Ivan", "+380991112233", "ivan@gmail.com");
        service.addContact("Oksana", "+380501234567", "oksana@gmail.com");
        service.addContact("Andrii", "+380671234890", "andrii@gmail.com");
        service.addContact("Maria", "+380931112244", "maria@gmail.com");
        service.addContact("Dmytro", "+380951234567", "dmytro@gmail.com");
        service.addContact("Olena", "+380681998877", "olena@gmail.com");
        service.addContact("Serhii", "+380731234111", "serhii@gmail.com");
        service.addContact("Natalia", "+380662221133", "natalia@gmail.com");
        service.addContact("Bohdan", "+380982345678", "bohdan@gmail.com");
        service.addContact("Yuliia", "+380631112299", "yuliia@gmail.com");
        service.addContact("Maksym", "+380991009090", "maksym@gmail.com");
        service.addContact("Iryna", "+380501010101", "iryna@gmail.com");
        service.addContact("Artem", "+380671010202", "artem@gmail.com");
        service.addContact("Kateryna", "+380931010303", "kateryna@gmail.com");
        service.addContact("Roman", "+380951010404", "roman@gmail.com");


        System.out.println("All contacts:");
        service.getAllContacts().forEach(System.out::println);

        System.out.println("\nSearch for Ivan:");
        service.searchByName("Ivan").forEach(System.out::println);
    }
}
