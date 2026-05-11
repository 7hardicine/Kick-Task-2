package by.hardicine.task2.entity;

import java.util.List;

public class Punctuation implements TextComponent {
  private final TextElementName type = TextElementName.PUNCTUATION;
  private final String sign;

  public Punctuation(String sign) {
    this.sign = sign;
  }

  @Override
  public String toString() {
    return sign;
  }

  @Override
  public boolean addChild(TextComponent component) {
    throw new UnsupportedOperationException("Punctuation is a leaf node");
  }

  @Override
  public boolean removeChild(TextComponent component) {
    throw new UnsupportedOperationException("Punctuation is a leaf node");
  }

  @Override
  public TextElementName getElementName() {
    return type;
  }

  @Override
  public List<TextComponent> getTopChildren() {
    throw new UnsupportedOperationException("Punctuation has no children");
  }
}