package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;

/* loaded from: classes12.dex */
public class EliminateTextMaskFilter {
    private static final String TAG = e93.d("EliminateTextMaskFilter");
    private final int mMaskHeight;
    private final int mMaskWidth;
    private final Bitmap mPathMask;
    private final Bitmap mTextMask;

    public EliminateTextMaskFilter(@NonNull SegmentResult segmentResult, @NonNull Bitmap bitmap, Bitmap bitmap2) {
        this.mPathMask = bitmap;
        this.mTextMask = bitmap2;
        this.mMaskWidth = segmentResult.getMask().getWidth();
        this.mMaskHeight = segmentResult.getMask().getHeight();
    }

    private Bitmap drawOverlapsArea(Bitmap bitmap, Bitmap bitmap2) {
        cj0.c(TAG, "drawOverlapsArea called");
        Bitmap createBitmap = Bitmap.createBitmap(this.mMaskWidth, this.mMaskHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        return createBitmap.copy(Bitmap.Config.ALPHA_8, true);
    }

    public Bitmap clearOverlapsArea(Bitmap bitmap, Bitmap bitmap2) {
        cj0.c(TAG, "clearOverlapsArea called");
        Bitmap createBitmap = Bitmap.createBitmap(this.mMaskWidth, this.mMaskHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        return createBitmap.copy(Bitmap.Config.ARGB_8888, true);
    }

    public boolean isOverlapWithText(float f) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = this.mTextMask;
        if (bitmap == null) {
            return false;
        }
        Bitmap drawOverlapsArea = drawOverlapsArea(bitmap, this.mPathMask);
        int maskArea = EliminateMaskHelper.getMaskArea(this.mPathMask);
        int maskArea2 = EliminateMaskHelper.getMaskArea(drawOverlapsArea);
        drawOverlapsArea.recycle();
        String str = TAG;
        StringBuilder a2 = be8.a("[isOverlapWithText] overlapMaskArea = ", maskArea2, ", cost time: ");
        a2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        a2.append(" ms");
        cj0.c(str, a2.toString());
        float f2 = ((float) maskArea2) / ((float) maskArea);
        if (f2 < f || f2 > 1.0f) {
            return false;
        }
        return true;
    }
}
