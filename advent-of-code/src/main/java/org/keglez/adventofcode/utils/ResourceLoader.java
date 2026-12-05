package org.keglez.adventofcode.utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import java.io.*;
import java.util.*;


public class ResourceLoader {

    public static List<String> loadCsv(String path) throws IOException {
        try (InputStream input = ResourceLoader.class.getResourceAsStream("/" + path)) {

            if (input == null) throw new FileNotFoundException("Resource not found: " + path);

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8)))
            {
                return reader.lines().toList();
            }
        }
    }
}