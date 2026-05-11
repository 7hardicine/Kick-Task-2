package by.hardicine.task2.services;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TextService {

  public int findMaxSentencesWithSameWords(List<String> textLines) {
    Map<String, Integer> frequencyMap = new HashMap<>();

    for (String line : textLines) {
      Set<String> uniqueWords = Arrays.stream(line.toLowerCase().split("\\P{L}+"))
              .filter(word -> !word.isBlank())
              .collect(Collectors.toSet());

      uniqueWords.forEach(word -> frequencyMap.merge(word, 1, Integer::sum));
    }

    return frequencyMap.values().stream()
            .max(Integer::compareTo)
            .orElse(0);
  }

  public List<String> sortSentencesByCharCount(List<String> textLines, char symbol) {
    char targetSymbol = Character.toLowerCase(symbol);

    return textLines.stream()
            .sorted(Comparator.comparingLong(line ->
                    line.toLowerCase().chars().filter(ch -> ch == targetSymbol).count()
            ))
            .collect(Collectors.toList());
  }

  public List<String> swapFirstAndLastLexemes(List<String> textLines) {
    List<String> modifiedLines = new ArrayList<>();
    Pattern regexPattern = Pattern.compile("^(\\S+)(.*\\s)(\\S+)\\s*$");

    for (String line : textLines) {
      Matcher matcher = regexPattern.matcher(line);
      if (matcher.find()) {
        String swappedLine = matcher.group(3) + matcher.group(2) + matcher.group(1);
        modifiedLines.add(swappedLine);
      } else {
        modifiedLines.add(line);
      }
    }
    return modifiedLines;
  }
}