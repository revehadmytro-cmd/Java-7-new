package com.example.repository;

import com.example.exception.DataSerializationException;
import com.example.model.Student;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class StudentRepository {

    private final ObjectMapper jsonMapper = new ObjectMapper();
    private final ObjectMapper yamlMapper = new YAMLMapper();

    public void saveAsJson(List<Student> students, File file) throws DataSerializationException {
        try {
            file.getParentFile().mkdirs();
            jsonMapper.writerWithDefaultPrettyPrinter().writeValue(file, students);
        } catch (IOException e) {
            throw new DataSerializationException("Error saving JSON", e);
        }
    }

    public void saveAsYaml(List<Student> students, File file) throws DataSerializationException {
        try {
            file.getParentFile().mkdirs();
            yamlMapper.writerWithDefaultPrettyPrinter().writeValue(file, students);
        } catch (IOException e) {
            throw new DataSerializationException("Error saving YAML", e);
        }
    }

    public List<Student> loadFromJson(File file) throws DataSerializationException {
        try {
            return jsonMapper.readValue(file,
                jsonMapper.getTypeFactory().constructCollectionType(List.class, Student.class));
        } catch (IOException e) {
            throw new DataSerializationException("Error loading JSON", e);
        }
    }

    public List<Student> loadFromYaml(File file) throws DataSerializationException {
        try {
            return yamlMapper.readValue(file,
                yamlMapper.getTypeFactory().constructCollectionType(List.class, Student.class));
        } catch (IOException e) {
            throw new DataSerializationException("Error loading YAML", e);
        }
    }
}