package fr.izaalala.pixlife.enums;

public enum Visibility {
    PUBLIC("public"),
    PRIVATE("private"),
    FRIENDS("friends");

    private final String value;

    public String getValue() {
        return value;
    }

    Visibility(String value) {
        this.value = value;
    }
}
