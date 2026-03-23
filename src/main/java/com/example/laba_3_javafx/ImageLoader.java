package com.example.laba_3_javafx;

import javafx.scene.image.Image;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ImageLoader {
    public static Image loadFromFile(File file) {
        try {
            if (file != null && file.exists()) {
                return new Image(new FileInputStream(file));
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Image loadFromResource(String path) {
        return new Image(ImageLoader.class.getResourceAsStream(path));
    }
}