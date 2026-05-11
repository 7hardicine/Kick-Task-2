package by.hardicine.task2.parser.impl;

import by.hardicine.task2.entity.Letter;
import by.hardicine.task2.entity.Punctuation;
import by.hardicine.task2.entity.TextComponent;
import by.hardicine.task2.parser.CustomParser;
import java.util.ArrayList;
import java.util.List;

public class CharacterParser implements CustomParser {
  private static final String PUNCTUATION_REGEX = "\\p{Punct}";

  @Override
  public List<TextComponent> handleRequest(String source) {
    List<TextComponent> result = new ArrayList<>();
    String[] chars = source.split("");

    for (String ch : chars) {
      if (ch.matches(PUNCTUATION_REGEX)) {
        result.add(new Punctuation(ch));
      } else {
        result.add(new Letter(ch));
      }
    }
    return result;
  }
}