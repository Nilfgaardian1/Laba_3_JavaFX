package com.example.laba_3_javafx;

import java.io.File;

public interface Iterator {
    public boolean hasNext();
    public File next();
    public File preview();
    public boolean hasPreview();
    public int getCurrentIndex();
    public void reset();
    public void setCurrentIndex(int index);
}