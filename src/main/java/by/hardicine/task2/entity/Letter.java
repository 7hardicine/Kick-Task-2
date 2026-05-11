package by.hardicine.task2.entity;

import java.util.List;

public class Letter implements TextComponent {
  private final TextElementName type = TextElementName.LETTER;
  private final String character;

  public Letter(String character) {
    this.character = character;
  }

  @Override
  public String toString() {
    return character;
  }

  @Override
  public boolean addChild(TextComponent component) {
    throw new UnsupportedOperationException("Leaf node cannot have children");
  }

  @Override
  public boolean removeChild(TextComponent component) {
    throw new UnsupportedOperationException("Leaf node cannot have children");
  }

  @Override
  public TextElementName getElementName() {
    return type;
  }

  @Override
  public List<TextComponent> getTopChildren() {
    throw new UnsupportedOperationException("Leaf node has no children");
  }
}