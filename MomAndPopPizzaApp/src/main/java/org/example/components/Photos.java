package org.example.components;

// Creates image regions styled by their image key and display size.

import javafx.scene.layout.Region;

public class Photos {
    public static Region of(String photoKey, String sizeClass) {
        Region photo = new Region();
        photo.getStyleClass().add("photo");
        if (sizeClass != null && !sizeClass.isBlank()) {
            photo.getStyleClass().add(sizeClass);
        }
        if (photoKey != null && !photoKey.isBlank()) {
            photo.getStyleClass().add(photoKey);
        }
        return photo;
    }
}
