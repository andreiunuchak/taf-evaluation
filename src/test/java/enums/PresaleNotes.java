package enums;

import lombok.Getter;

@Getter
public enum PresaleNotes {
    aegis("", ".docx"),
    atos("", ".docx"),
    azur("", ".docx"),
    empty("", ".txt"),
    expocenter("", ".docx"),
    serenity("", ".docx"),
    snowturns("", ".docx"),
    techplanet("https://www.figma.com/design/ExbK", ".docx"),
    tornike("", ".docx"),
    uniplus("", ".docx");

    private final String figmaURL;
    private final String extension;

    PresaleNotes(String figmaURL, String extension) {
        this.figmaURL = figmaURL;
        this.extension = extension;
    }
}
