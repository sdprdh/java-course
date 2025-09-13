package com.course.contact.controllers;

import com.course.contact.exceptions.NotFoundException;
import com.course.contact.exceptions.ValidationException;
import com.course.contact.models.Contact;
import com.course.contact.services.ContactService;
import com.course.contact.utils.InputUtil;

import java.util.LinkedList;

public class ContactController
{
    private final ContactService service;

    public ContactController()
    {
        this.service = new ContactService();
    }

    public void create()
    {
        String name = InputUtil.getInput("Enter contact name : ");
        String phone = InputUtil.getInput("Enter contact phone : ");
        String email = InputUtil.getInput("Enter contact email : ");

        try
        {
            Contact response = service.create(name, phone, email);
            System.out.println("Contact created successfully!");
            System.out.println(response);
        } catch (ValidationException e)
        {
            System.out.println("Validation error: " + e.getMessage());
        } catch (Exception e)
        {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    public void get()
    {
        String id = InputUtil.getInput("Enter contact id : ");

        try
        {
            Contact response = service.get(id);
            System.out.println("Contact : ");
            System.out.println(response);
        } catch (NotFoundException e)
        {
            System.out.println("Not found: " + e.getMessage());
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void getAll()
    {
        try
        {
            LinkedList<Contact> response = service.getAll();
            System.out.println("Contacts : ");
            response.forEach(System.out::println);
        } catch (NotFoundException e)
        {
            System.out.println("Not found: " + e.getMessage());
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void update()
    {
        String id = InputUtil.getInput("Enter contact id : ");
        String name = InputUtil.getInput("Enter contact name : ");
        String phone = InputUtil.getInput("Enter contact phone : ");
        String email = InputUtil.getInput("Enter contact email : ");

        try
        {
            Contact response = service.update(id, new Contact(name, phone, email));
            System.out.println("Contact updated successfully!");
            System.out.println(response);
        } catch (NotFoundException e)
        {
            System.out.println("Not found: " + e.getMessage());
        } catch (ValidationException e)
        {
            System.out.println("Validation error: " + e.getMessage());
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void delete()
    {
        String id = InputUtil.getInput("Enter contact id : ");

        try
        {
            Contact response = service.delete(id);
            System.out.println("Contact deleted successfully!");
            System.out.println(response);
        } catch (NotFoundException e)
        {
            System.out.println("Not found: " + e.getMessage());
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void search()
    {
        String identifier = InputUtil.getInput("Enter Name, Phone or Email : ");

        try
        {
            LinkedList<Contact> response = service.search(identifier);
            System.out.println("Contacts : ");
            response.forEach(System.out::println);
        } catch (NotFoundException e)
        {
            System.out.println("Not found: " + e.getMessage());
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void exportToCsv()
    {
        try
        {
            service.exportToCsv();
            System.out.println("Export contacts successfully!");
        } catch (NotFoundException e)
        {
            System.out.println("Not found: " + e.getMessage());
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
