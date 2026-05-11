package by.hardicine.task2.parser.impl;

import by.hardicine.task2.entity.TextComponent;
import by.hardicine.task2.entity.TextComposite;
import by.hardicine.task2.entity.TextElementName;
import by.hardicine.task2.parser.CustomParser;
import java.util.ArrayList;
import java.util.List;

public class SentenceParser implements CustomParser {
  private static final String SENTENCE_REGEX = "(?<=[.!?])\\s* ";
  private final CustomParser nextHandler = new LexemeParser();

  @Override
  public List<TextComponent> handleRequest(String source) {
    List<TextComponent> result = new ArrayList<>();
    String[] sentences = source.split(SENTENCE_REGEX);

    for (String s : sentences) {
      if (!s.isBlank()) {
        TextComposite sentenceComposite = new TextComposite(TextElementName.SENTENCE);
        List<TextComponent> lexemes = nextHandler.handleRequest(s);
        lexemes.forEach(sentenceComposite::addChild);
        result.add(sentenceComposite);
      }
    }
    return result;
  }
}