package com.course.contact.repositories;

import com.course.contact.config.Database;
import com.course.contact.models.Contact;

import java.util.LinkedList;
import java.util.Objects;

public class ContactRepository

{
    private final Database<Contact> db;
    private final LinkedList<Contact> contacts;

    public ContactRepository()
    {
        this.db = new Database<>("src/main/resources/contacts.json", Contact.class);
        this.contacts = db.load();
    }

    public void create(Contact contact)
    {
        contacts.add(contact);
        db.save(contacts);
    }

    public LinkedList<Contact> getContacts()
    {
        return contacts;
    }

    public void update(String id, Contact payload)
    {
        Contact contact = findById(id);

        contact.name = payload.name;
        contact.phone = payload.phone;
        contact.email = payload.email;

        db.save(contacts);
    }

    public void delete(String id)
    {
        Contact contact = findById(id);
        contacts.remove(contact);

        db.save(contacts);
    }

    public Contact findById(String id)
    {
        return contacts.stream()
                .filter(c -> Objects.equals(c.id, id))
                .findFirst()
                .orElse(null);
    }
}
