package models;

import lombok.Data;

@Data
public class FigmaModel {
    private String[] urls;
    private String token;

    public FigmaModel(String[] urls, String token) {
        this.urls = urls;
        this.token = token;
    }
}
