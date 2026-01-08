package com.oplus.aiunit.core.base;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class FrameOutputSlot extends FrameSlot {
    private static final String OUTPUT_TAG_PREFIX = "output_";
    private static final String TAG = "FrameOutputSlot";
    private final Map<String, Bitmap> mBitmapCollection = new HashMap();
    private String mJsonResult = "";
    private String mStatistics = "";
    private FramePackage mFramePackage = null;

    public FrameOutputSlot(AIContext aIContext) {
        super(aIContext);
    }

    public void clearBitmaps() {
        this.mBitmapCollection.clear();
    }

    public void convertBitmap(FrameUnit frameUnit) {
        this.mBitmapCollection.put(frameUnit.getTag(), frameUnit.createBitmap());
    }

    public Bitmap getBitmap(String str) {
        return this.mBitmapCollection.get(str);
    }

    public FramePackage getFramePackage() {
        return this.mFramePackage;
    }

    public String getJsonResult() {
        return this.mJsonResult;
    }

    public Bitmap getOutputBitmap() {
        Bitmap bitmap = getBitmap(0);
        if (bitmap == null && this.mBitmapCollection.size() == 1) {
            return this.mBitmapCollection.values().iterator().next();
        }
        return bitmap;
    }

    public String getStatistics() {
        return this.mStatistics;
    }

    public void setFramePackage(FramePackage framePackage) {
        this.mFramePackage = framePackage;
    }

    public void setJsonResult(String str) {
        this.mJsonResult = str;
    }

    public void setStatistics(String str) {
        this.mStatistics = str;
    }

    public Bitmap getBitmap(int i) {
        return getBitmap(OUTPUT_TAG_PREFIX + i);
    }
}
