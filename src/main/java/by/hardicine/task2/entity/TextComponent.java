package by.hardicine.task2.entity;

import java.util.List;

public interface TextComponent {
  String toString();
  boolean addChild(TextComponent textComponent);
  boolean removeChild(TextComponent textComponent);
  TextElementName getElementName();
  List<TextComponent> getTopChildren();
}