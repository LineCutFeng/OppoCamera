package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public class CompletionInfo {
    private final int mCode;
    private final Bitmap mCompleteImage;
    private final String mMessage;
    private final int mSpecificCode;

    public CompletionInfo(Bitmap bitmap, int i, int i2, String str) {
        this.mCompleteImage = bitmap;
        this.mCode = i;
        this.mSpecificCode = i2;
        this.mMessage = str;
    }

    public int getCode() {
        return this.mCode;
    }

    public Bitmap getCompleteImage() {
        return this.mCompleteImage;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public int getSpecificCode() {
        return this.mSpecificCode;
    }
}
