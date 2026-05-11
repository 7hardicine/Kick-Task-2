package by.hardicine.task2.entity;

public enum TextElementName {
  TEXT("\n"),
  PARAGRAPH("\n    "),
  SENTENCE(""),
  LEXEME(" "),
  LETTER(""),
  PUNCTUATION("");

  private final String value;

  TextElementName(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}