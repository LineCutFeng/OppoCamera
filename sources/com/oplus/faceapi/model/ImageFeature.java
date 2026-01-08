package com.oplus.faceapi.model;

import android.net.Uri;
import java.io.File;

/* loaded from: classes5.dex */
public class ImageFeature {
    private int height;
    private File imageFile;
    private String imagePath;
    public String newOutputPath;
    private int stride;
    public Uri uri;
    private int width;

    public ImageFeature() {
        this.uri = null;
    }

    public int getHeight() {
        return this.height;
    }

    public File getImageFile() {
        return this.imageFile;
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public int getStride() {
        return this.stride;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImageFile(File file) {
        this.imageFile = file;
    }

    public void setImagePath(String str) {
        this.imagePath = str;
    }

    public void setStride(int i) {
        this.stride = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public ImageFeature(int i, int i2, int i3, File file, Uri uri) {
        this.uri = null;
        this.width = i;
        this.height = i2;
        this.stride = i3;
        this.imagePath = file.getAbsolutePath();
        this.imageFile = file;
        this.uri = uri;
    }
}
