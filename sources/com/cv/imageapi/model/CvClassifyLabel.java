package com.cv.imageapi.model;

/* loaded from: classes5.dex */
public class CvClassifyLabel {
    public String mEnlishLabel;
    public int mId;
    public String mLabel;
    public float mScore;

    public CvClassifyLabel() {
        this.mId = 0;
        this.mScore = 0.0f;
        this.mLabel = null;
        this.mEnlishLabel = null;
    }

    public boolean equals(Object obj) {
        if (this.mId == ((CvClassifyLabel) obj).mId) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.mId;
    }

    public String toString() {
        return "Id_" + this.mId + "_Score_" + this.mScore + "_Label_" + this.mLabel + "_mEnglishLabel_" + this.mEnlishLabel;
    }

    public CvClassifyLabel(int i, float f, String str, String str2) {
        this.mId = i;
        this.mScore = f;
        this.mLabel = str;
        this.mEnlishLabel = str2;
    }

    public CvClassifyLabel(int i, float f) {
        this.mId = i;
        this.mScore = f;
        this.mLabel = null;
        this.mEnlishLabel = null;
    }
}
