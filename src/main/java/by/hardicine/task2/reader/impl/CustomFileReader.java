package by.hardicine.task2.reader.impl;

import by.hardicine.task2.exception.textException;
import by.hardicine.task2.reader.CustomReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CustomFileReader implements CustomReader {
  private static CustomFileReader instance;

  private CustomFileReader() {}

  public static CustomFileReader getInstance() {
    if (instance == null) {
      instance = new CustomFileReader();
    }
    return instance;
  }

  @Override
  public String readDataFromFile(String filePath) throws textException {
    StringBuilder contentBuilder = new StringBuilder();

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
      String line;
      while ((line = reader.readLine()) != null) {
        if (line.contains("    ")) {
          contentBuilder.append("\n").append(line).append(" ");
        } else {
          contentBuilder.append(line).append(" ");
        }
      }
    } catch (IOException ex) {
      throw new textException("Error reading data from file: " + filePath, ex);
    }

    return contentBuilder.toString();
  }
}