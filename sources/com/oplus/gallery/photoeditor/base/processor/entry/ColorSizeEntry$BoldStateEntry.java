package com.oplus.gallery.photoeditor.base.processor.entry;

/* loaded from: classes10.dex */
public enum ColorSizeEntry$BoldStateEntry {
    NORMAL(0, false),
    BOLD(1, true);
    
    boolean mBoldText;
    int mLevel;

    ColorSizeEntry$BoldStateEntry(int i, boolean z) {
        this.mLevel = i;
        this.mBoldText = z;
    }

    public boolean getBoldText() {
        return this.mBoldText;
    }

    public int getLevel() {
        return this.mLevel;
    }
}
