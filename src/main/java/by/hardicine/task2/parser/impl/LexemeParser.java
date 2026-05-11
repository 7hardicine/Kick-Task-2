package by.hardicine.task2.parser.impl;

import by.hardicine.task2.entity.TextComponent;
import by.hardicine.task2.entity.TextComposite;
import by.hardicine.task2.entity.TextElementName;
import by.hardicine.task2.parser.CustomParser;
import java.util.ArrayList;
import java.util.List;

public class LexemeParser implements CustomParser {
  private static final String SPACE_DELIMITER = " ";
  private final CustomParser nextHandler = new CharacterParser();

  @Override
  public List<TextComponent> handleRequest(String source) {
    List<TextComponent> result = new ArrayList<>();
    String[] words = source.split(SPACE_DELIMITER);

    for (String word : words) {
      if (!word.isBlank()) {
        TextComposite lexemeComposite = new TextComposite(TextElementName.LEXEME);
        List<TextComponent> characters = nextHandler.handleRequest(word);
        characters.forEach(lexemeComposite::addChild);
        result.add(lexemeComposite);
      }
    }
    return result;
  }
}