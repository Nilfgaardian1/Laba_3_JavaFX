package com.example.laba_3_javafx;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.io.File;

public class HelloController {
    public Button firstButton;
    public Button prevButton;
    public Button nextButton;
    public Button lastButton;

    @FXML
    private ImageView imageView;
    @FXML
    private Label counterLabel;
    @FXML
    private Label infoLabel;
    @FXML
    private Button autoPlayButton;

    private ImageCollection imageCollection;
    private Iterator iterator;
    private File currentDirectory;
    private boolean autoPlay = false;
    private javafx.animation.Animation autoPlayAnimation;

    @FXML
    public void initialize() {
        currentDirectory = new File("src/Pictures");

        imageCollection = new ImageCollection(currentDirectory);
        iterator = imageCollection.getIterator();

        if (imageCollection.size() > 0) {
            showCurrentImage();
        } else {
            infoLabel.setText("Нет изображений в папке");
            counterLabel.setText("0 из 0");
        }
    }

    private void showCurrentImage() {
        if (imageCollection.size() > 0) {
            File currentFile = imageCollection.getFile(iterator.getCurrentIndex());
            if (currentFile != null) {
                Image image = ImageLoader.loadFromFile(currentFile);
                if (image != null) {
                    imageView.setImage(image);
                    updateCounter();
                    updateFileInfo(currentFile);
                }
            }
        }
    }

    private void updateCounter() {
        counterLabel.setText((iterator.getCurrentIndex() + 1) + " из " + imageCollection.size());
    }

    private void updateFileInfo(File file) {
        infoLabel.setText("Файл: " + file.getName());
    }

    @FXML
    private void onPrevButtonClick() {
        if (imageCollection.size() > 0) {
            File prevFile = iterator.preview();
            animateTransition(prevFile);
        }
    }

    @FXML
    private void onNextButtonClick() {
        if (imageCollection.size() > 0) {
            File nextFile = iterator.next();
            animateTransition(nextFile);
        }
    }

    @FXML
    private void onFirstButtonClick() {
        if (imageCollection.size() > 0) {
            iterator.reset();
            showCurrentImage();
            animateTransition(imageCollection.getFile(0));
        }
    }
    @FXML
    private void onLastButtonClick() {
        if (imageCollection.size() > 0) {
            iterator.setCurrentIndex(imageCollection.size() - 1);
            showCurrentImage();
            animateTransition(imageCollection.getFile(imageCollection.size() - 1));
        }
    }
    @FXML
    private void onAutoPlayClick() {
        if (autoPlay) {
            stopAutoPlay();
        } else {
            startAutoPlay();
        }
    }
    private void startAutoPlay() {
        autoPlay = true;
        autoPlayButton.setText("⏸ Стоп");

        autoPlayAnimation = new javafx.animation.Timeline(
                new javafx.animation.KeyFrame(Duration.seconds(3), event -> {
                    if (imageCollection.size() > 0) {
                        File nextFile = iterator.next();
                        animateTransition(nextFile);
                    }
                })
        );
        autoPlayAnimation.setCycleCount(javafx.animation.Animation.INDEFINITE);
        autoPlayAnimation.play();
    }

    private void stopAutoPlay() {
        autoPlay = false;
        autoPlayButton.setText("▶ Авто");
        if (autoPlayAnimation != null) {
            autoPlayAnimation.stop();
        }
    }

    private void animateTransition(File newFile) {
        if (newFile != null) {
            Image newImage = ImageLoader.loadFromFile(newFile);
            if (newImage != null) {
                FadeTransition fadeOut = new FadeTransition(Duration.millis(300), imageView);
                fadeOut.setFromValue(1.0);
                fadeOut.setToValue(0.0);

                fadeOut.setOnFinished(event -> {
                    imageView.setImage(newImage);
                    updateCounter();
                    updateFileInfo(newFile);

                    FadeTransition fadeIn = new FadeTransition(Duration.millis(300), imageView);
                    fadeIn.setFromValue(0.0);
                    fadeIn.setToValue(1.0);
                    fadeIn.play();
                });

                fadeOut.play();
            }
        }
    }

//    public void refreshImages() {
//        imageCollection.updateFiles(currentDirectory);
//        iterator.reset();
//        if (imageCollection.size() > 0) {
//            showCurrentImage();
//        } else {
//            imageView.setImage(null);
//            counterLabel.setText("0 из 0");
//            infoLabel.setText("Нет изображений");
//        }
//    }
}