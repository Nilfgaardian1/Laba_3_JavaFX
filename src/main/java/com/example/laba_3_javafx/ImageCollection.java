package com.example.laba_3_javafx;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;

public class ImageCollection implements Aggregate {
    private File[] files;

    public ImageCollection(File directory) {
        // Фильтр для изображений
        FilenameFilter imageFilter = (dir, name) -> {
            String lowerName = name.toLowerCase();
            return lowerName.endsWith(".jpg") ||
                    lowerName.endsWith(".jpeg") ||
                    lowerName.endsWith(".png") ||
                    lowerName.endsWith(".gif") ||
                    lowerName.endsWith(".bmp");
        };

        // Получаем все файлы изображений
        if (directory.exists() && directory.isDirectory()) {
            this.files = directory.listFiles(imageFilter);
            if (this.files == null) {
                this.files = new File[0];
            }
            Arrays.sort(this.files);
        } else {
            this.files = new File[0];
        }
    }

    public Iterator getIterator() {
        return new ImageFileIterator();
    }

    public File getFile(int index) {
        if (index >= 0 && index < files.length) {
            return files[index];
        }
        return null;
    }

    public int size() {
        return files.length;
    }

    public void updateFiles(File directory) {
        FilenameFilter imageFilter = (dir, name) -> {
            String lowerName = name.toLowerCase();
            return lowerName.endsWith(".jpg") ||
                    lowerName.endsWith(".jpeg") ||
                    lowerName.endsWith(".png") ||
                    lowerName.endsWith(".gif") ||
                    lowerName.endsWith(".bmp");
        };

        if (directory.exists() && directory.isDirectory()) {
            this.files = directory.listFiles(imageFilter);
            if (this.files == null) {
                this.files = new File[0];
            }
            Arrays.sort(this.files);
        } else {
            this.files = new File[0];
        }
    }

    private class ImageFileIterator implements Iterator {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex + 1 < files.length;
        }

        @Override
        public File next() {
            if (hasNext()) {
                currentIndex++;
                return files[currentIndex];
            }
            // Зацикливание: переходим в начало
            currentIndex = 0;
            return files[currentIndex];
        }

        @Override
        public File preview() {
            if (hasPreview()) {
                currentIndex--;
                return files[currentIndex];
            }
            // Зацикливание: переходим в конец
            currentIndex = files.length - 1;
            return files[currentIndex];
        }

        @Override
        public boolean hasPreview() {
            return currentIndex - 1 >= 0;
        }

        @Override
        public int getCurrentIndex() {
            return currentIndex;
        }

        @Override
        public void reset() {
            currentIndex = 0;
        }

        @Override
        public void setCurrentIndex(int index) {
            if (index >= 0 && index < files.length) {
                currentIndex = index;
            }
        }
    }
}