package com.course.contact.services;

import com.course.contact.exceptions.NotFoundException;
import com.course.contact.models.Contact;
import com.course.contact.repositories.ContactRepository;
import com.course.contact.utils.CsvUtil;
import com.course.contact.validations.ContactValidation;

import java.util.LinkedList;
import java.util.stream.Collectors;

public class ContactService
{
    private final ContactRepository repository;
    private final ContactValidation validation;
    private final CsvUtil<Contact> csv;

    public ContactService()
    {
        this.repository = new ContactRepository();
        this.validation = new ContactValidation();
        this.csv = new CsvUtil<>("contacts.csv");
    }

    public Contact create(String name, String phone, String email)
    {
        Contact contact = validation.validate(new Contact(name, phone, email));
        repository.create(contact);

        return contact;
    }

    public Contact get(String id)
    {
        Contact contact = repository.findById(id);

        if (contact == null)
        {
            throw new NotFoundException("Contact not found!");
        }

        return contact;
    }

    public LinkedList<Contact> getAll()
    {
        return repository.getContacts();
    }

    public Contact update(String id, Contact payload)
    {
        Contact contact = repository.findById(id);

        if (contact == null)
        {
            throw new NotFoundException("Contact not found!");
        }

        Contact updatedContact = validation.validate(payload);
        repository.update(contact.id, updatedContact);

        return contact;
    }


    public Contact delete(String id)
    {
        Contact contact = repository.findById(id);

        if (contact == null)
        {
            throw new NotFoundException("Contact not found!");
        }

        repository.delete(contact.id);

        return contact;
    }

    public LinkedList<Contact> search(String identifier)
    {
        LinkedList<Contact> response = repository.getContacts()
                .stream()
                .filter(c -> c.name.toLowerCase().contains(identifier.toLowerCase())
                        || c.email.toLowerCase().contains(identifier.toLowerCase())
                        || c.phone.contains(identifier)
                )
                .collect(Collectors.toCollection(LinkedList::new));

        if (response.isEmpty())
        {
            throw new NotFoundException("No contacts found!");
        }

        return response;

    }

    public void exportToCsv()
    {
        LinkedList<Contact> contacts = repository.getContacts();

        if (contacts.isEmpty())
        {
            throw new NotFoundException("No contacts to export!");
        }

        csv.export(contacts);
    }
}
