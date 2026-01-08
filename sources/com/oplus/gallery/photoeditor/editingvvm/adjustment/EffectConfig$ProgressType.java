package com.oplus.gallery.photoeditor.editingvvm.adjustment;

/* loaded from: classes10.dex */
public enum EffectConfig$ProgressType {
    TYPE_POSITIVE_100(0, 100, 50),
    TYPE_NEGATIVE_100(-100, 100, 0);
    
    final int mMaxProgress;
    final int mMiddleProgress;
    final int mMinProgress;

    EffectConfig$ProgressType(int i, int i2, int i3) {
        this.mMinProgress = i;
        this.mMaxProgress = i2;
        this.mMiddleProgress = i3;
    }

    public int maxProgress() {
        return this.mMaxProgress;
    }

    public int middleProgress() {
        return this.mMiddleProgress;
    }

    public int minProgress() {
        return this.mMinProgress;
    }
}
