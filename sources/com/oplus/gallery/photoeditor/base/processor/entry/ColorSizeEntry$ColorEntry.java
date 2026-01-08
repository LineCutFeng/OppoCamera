package com.oplus.gallery.photoeditor.base.processor.entry;

/* loaded from: classes10.dex */
public enum ColorSizeEntry$ColorEntry {
    RED(0),
    ORANGE(1),
    YELLOW(2),
    GREEN(3),
    DARK_GREEN(4),
    BLUE(5),
    DARK_BLUE(6),
    PURPLE(7),
    ULTRAMARINE_PURPLE(8),
    PURPLE_GRAY(9),
    BLACK(10),
    GRAY(11),
    WHITE(12),
    TRANSPARENT(13);
    
    int mColor;
    int mLevel;

    ColorSizeEntry$ColorEntry(int i) {
        this.mLevel = i;
    }

    public int getColor() {
        return this.mColor;
    }

    public int getLevel() {
        return this.mLevel;
    }

    public void setColor(int i) {
        this.mColor = i;
    }
}
