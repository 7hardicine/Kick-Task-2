package by.hardicine.task2.parser.impl;

import by.hardicine.task2.entity.TextComponent;
import by.hardicine.task2.entity.TextComposite;
import by.hardicine.task2.entity.TextElementName;
import by.hardicine.task2.parser.CustomParser;
import java.util.ArrayList;
import java.util.List;

public class ParagraphParser implements CustomParser {
  private static final String PARAGRAPH_REGEX = "(?m)(?=^\\s{4})";
  private final CustomParser nextHandler = new SentenceParser();

  @Override
  public List<TextComponent> handleRequest(String source) {
    List<TextComponent> result = new ArrayList<>();
    String[] paragraphs = source.split(PARAGRAPH_REGEX);

    for (String p : paragraphs) {
      if (!p.isBlank()) {
        TextComposite paragraphComposite = new TextComposite(TextElementName.PARAGRAPH);
        List<TextComponent> sentences = nextHandler.handleRequest(p);
        sentences.forEach(paragraphComposite::addChild);
        result.add(paragraphComposite);
      }
    }
    return result;
  }
}