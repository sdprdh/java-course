package com.course.contact.validations;

import com.course.contact.exceptions.ValidationException;
import com.course.contact.models.Contact;

import java.util.regex.Pattern;

public class ContactValidation
{
    private boolean name(String name)
    {
        return Pattern.matches("^[A-Za-z ]{3,20}$", name);
    }

    private boolean phone(String phone)
    {
        return Pattern.matches("^[0-9]{10,13}$", phone);
    }

    private boolean email(String email)
    {
        return Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email);
    }

    public Contact validate(Contact contact)
    {
        if (contact.name.isEmpty() || !name(contact.name))
        {
            throw new ValidationException("Name must be between 3 and 20 characters!");
        }

        if (contact.phone.isEmpty() || !phone(contact.phone))
        {
            throw new ValidationException("Phone number must be between 10 and 13 digits!");
        }

        if (contact.email.isEmpty() || !email(contact.email))
        {
            throw new ValidationException("Email must be valid!");
        }

        return contact;
    }
}
