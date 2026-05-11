package by.hardicine.task2.reader;

import by.hardicine.task2.exception.textException;

public interface CustomReader {
  String readDataFromFile(String filePath) throws textException;
}