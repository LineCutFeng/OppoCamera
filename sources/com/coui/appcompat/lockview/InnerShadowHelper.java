package com.coui.appcompat.lockview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
class InnerShadowHelper {
    List<Paint> mShadowLayerPaints = new ArrayList();
    List<Path> mShadowLayerPaths = new ArrayList();
    int mViewHeight;
    int mViewWidth;

    public InnerShadowHelper(int i, int i2) {
        this.mViewWidth = i;
        this.mViewHeight = i2;
    }

    public void addInnerShadowLayer(float f, float f2, float f3, int i, int i2, float f4, Path path) {
        Paint paint = new Paint();
        paint.setColor(i2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f4);
        paint.setShadowLayer(f, f2, f3, i);
        this.mShadowLayerPaints.add(paint);
        this.mShadowLayerPaths.add(path);
    }

    public Bitmap createInnerShadowBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(this.mViewWidth, this.mViewHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(0);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight(), null);
        for (int i = 0; i < this.mShadowLayerPaths.size(); i++) {
            if (!(this.mShadowLayerPaths.get(i) == null || this.mShadowLayerPaints.get(i) == null)) {
                canvas.clipPath(this.mShadowLayerPaths.get(i));
                canvas.drawPath(this.mShadowLayerPaths.get(i), this.mShadowLayerPaints.get(i));
            }
        }
        canvas.restoreToCount(saveLayer);
        return createBitmap;
    }

    public void reset() {
        List<Paint> list = this.mShadowLayerPaints;
        if (list != null) {
            list.clear();
        }
        List<Path> list2 = this.mShadowLayerPaths;
        if (list2 != null) {
            list2.clear();
        }
    }

    public void setInnerShadowBitmapSize(int i, int i2) {
        this.mViewWidth = i;
        this.mViewHeight = i2;
    }
}
