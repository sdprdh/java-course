package com.course.contact.config;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.LinkedList;

public class Database<T>
{
    private final Gson gson;
    private final String path;
    private final Class<T> clazz;

    public Database(String path, Class<T> clazz)
    {
        this.path = path;
        this.clazz = clazz;
        this.gson = new Gson();
    }

    public void save(LinkedList<T> collections)
    {
        try (FileWriter writer = new FileWriter(path))
        {
            gson.toJson(collections, writer);
        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<T> load()
    {
        try (FileReader reader = new FileReader(path))
        {
            Type list = TypeToken.getParameterized(LinkedList.class, clazz).getType();
            LinkedList<T> payload = gson.fromJson(reader, list);

            return payload != null
                    ? new LinkedList<>(payload)
                    : new LinkedList<>();
        } catch (IOException e)
        {
            return new LinkedList<>();
        }
    }
}
