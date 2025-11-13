package model;

public class Phrases {
    String text;
    int index;

    public Phrases(String text, int correctNumber) {
        this.text = text;
        this.index = correctNumber;
    }
    public String getText() {
        return text;
    }
    public int getIndex() {
        return index;
    }
}
