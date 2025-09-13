package com.course.contact.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class CsvUtil<T>
{
    private final String path;

    public CsvUtil(String path)
    {
        this.path = path;
    }

    public void export(LinkedList<T> collections)
    {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path)))
        {
            Field[] fields = collections.getFirst().getClass().getDeclaredFields();
            String header = String.join(",",
                    Arrays.stream(fields).map(Field::getName).toList()
            );

            writer.println(header);

            for (T collection : collections)
            {
                List<String> values = new ArrayList<>();

                for (Field field : fields)
                {
                    field.setAccessible(true);
                    values.add(String.valueOf(field.get(collection)));
                }

                writer.println(String.join(",", values));
            }
        } catch (IOException | IllegalAccessException e)
        {
            throw new RuntimeException("Failed to export: " + e.getMessage());
        }
    }
}
