package by.hardicine.task2.entity;

import java.util.ArrayList;
import java.util.List;

public class TextComposite implements TextComponent {
  private final TextElementName type;
  private final List<TextComponent> children;

  public TextComposite(TextElementName type) {
    this.type = type;
    this.children = new ArrayList<>();
  }

  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder();
    for (TextComponent child : children) {
      boolean isParagraph = (child.getElementName() == TextElementName.PARAGRAPH);
      if (isParagraph) {
        builder.append(child.getElementName().getValue()).append(child.toString());
      } else {
        builder.append(child.toString()).append(child.getElementName().getValue());
      }
    }
    return builder.toString();
  }

  @Override
  public boolean addChild(TextComponent component) {
    return children.add(component);
  }

  @Override
  public boolean removeChild(TextComponent component) {
    return children.remove(component);
  }

  @Override
  public TextElementName getElementName() {
    return type;
  }

  @Override
  public List<TextComponent> getTopChildren() {
    return children;
  }
}