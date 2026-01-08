package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.EffectParamsHelper;
import java.util.List;

/* loaded from: classes12.dex */
public class LayerInfo {
    private static final String TAG = e93.d("LayerInfo");
    private Bitmap mContentBitmap;
    private int mId;
    private boolean mIsEliminated;
    private boolean mIsPasserby;
    private Bitmap mMaskBitmap;
    private RectF mMaskRect;
    private List<float[]> mPoints;

    public Bitmap getContentBitmap() {
        return this.mContentBitmap;
    }

    public int getId() {
        return this.mId;
    }

    public Bitmap getMaskBitmap() {
        return this.mMaskBitmap;
    }

    public RectF getMaskRect() {
        return this.mMaskRect;
    }

    public List<float[]> getPoints() {
        return this.mPoints;
    }

    public Rect getSegmentRect(int i, int i2, int i3) {
        if (this.mMaskRect == null) {
            cj0.f(TAG, "[getSegmentRect] can't find position because maskRect is null", null);
            return null;
        }
        int i4 = EffectParamsHelper.getExtractBitmapSize(i, i2, i3)[0];
        if (i4 <= 0) {
            String str = TAG;
            cj0.f(str, "[getSegmentRect] lnsMaskWidth is less than 0, value: " + i4, null);
            return null;
        }
        float f = ((float) i) / ((float) i4);
        Rect rect = new Rect();
        RectF rectF = this.mMaskRect;
        rect.set((int) (rectF.left * f), (int) (rectF.top * f), (int) (rectF.right * f), (int) (rectF.bottom * f));
        return rect;
    }

    public boolean isEliminated() {
        return this.mIsEliminated;
    }

    public boolean isPasserby() {
        return this.mIsPasserby;
    }

    public void setContentBitmap(Bitmap bitmap) {
        this.mContentBitmap = bitmap;
    }

    public void setEliminated(boolean z) {
        this.mIsEliminated = z;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setMaskBitmap(Bitmap bitmap) {
        this.mMaskBitmap = bitmap;
    }

    public void setMaskRect(RectF rectF) {
        this.mMaskRect = rectF;
    }

    public void setPasserby(boolean z) {
        this.mIsPasserby = z;
    }

    public void setPoints(List<float[]> list) {
        this.mPoints = list;
    }
}
