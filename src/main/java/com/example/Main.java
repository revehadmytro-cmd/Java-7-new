package com.example;

import com.example.exception.DataSerializationException;
import com.example.model.Student;
import com.example.repository.StudentRepository;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Properties cfg = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
            cfg.load(fis);
        } catch (IOException e) {
            System.err.println("Cannot read config.properties: " + e.getMessage());
            return;
        }

        String jsonPath = cfg.getProperty("json.path", "data/students.json");
        String yamlPath = cfg.getProperty("yaml.path", "data/students.yml");

        StudentRepository repo = new StudentRepository();

        Student student = new Student(
                "Дмитро",
                "Ревега",
                "ЧНУ",
                "Матфак",
                "+380950197503",
                "311 Б"
        );

        List<Student> students = Collections.singletonList(student);

        try {
            repo.saveAsJson(students, new File(jsonPath));
            repo.saveAsYaml(students, new File(yamlPath));

            List<Student> loadedFromJson = repo.loadFromJson(new File(jsonPath));
            List<Student> loadedFromYaml = repo.loadFromYaml(new File(yamlPath));

            System.out.println("Original: " + students);
            System.out.println("From JSON: " + loadedFromJson);
            System.out.println("From YAML: " + loadedFromYaml);

        } catch (DataSerializationException e) {
            System.err.println("Serialization error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}