package by.hardicine.task2.parser.impl;

import by.hardicine.task2.entity.TextComponent;
import by.hardicine.task2.entity.TextComposite;
import by.hardicine.task2.entity.TextElementName;
import by.hardicine.task2.parser.CustomParser;
import java.util.ArrayList;
import java.util.List;

public class TextParser implements CustomParser {
  private final CustomParser nextHandler = new ParagraphParser();

  @Override
  public List<TextComponent> handleRequest(String source) {
    List<TextComponent> result = new ArrayList<>();
    TextComposite document = new TextComposite(TextElementName.TEXT);

    List<TextComponent> paragraphs = nextHandler.handleRequest(source);
    paragraphs.forEach(document::addChild);

    result.add(document);
    return result;
  }
}