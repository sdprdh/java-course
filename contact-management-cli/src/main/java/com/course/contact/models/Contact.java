package com.course.contact.models;

import com.google.gson.GsonBuilder;

import java.util.UUID;

public class Contact
{
    public final String id;
    public String name;
    public String phone;
    public String email;

    public Contact(String name, String phone, String email)
    {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString()
    {
        return new GsonBuilder()
                .setPrettyPrinting()
                .create()
                .toJson(this);
    }
}
