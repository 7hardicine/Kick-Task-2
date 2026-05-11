package by.hardicine.task2.parser;

import by.hardicine.task2.entity.TextComponent;
import java.util.List;

public interface CustomParser {
  List<TextComponent> handleRequest(String source);
}