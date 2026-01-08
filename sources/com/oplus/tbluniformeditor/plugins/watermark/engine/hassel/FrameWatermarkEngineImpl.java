package com.oplus.tbluniformeditor.plugins.watermark.engine.hassel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.u61;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalStyle;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkCode;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDevice;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine;

/* loaded from: classes4.dex */
public class FrameWatermarkEngineImpl implements IWatermarkEngine, IWatermarkDraw {
    private static final String TAG = "FrameWatermarkEngineImpl";
    public Context context;
    public float watermarkHeight = 0.0f;

    private void addWatermark(Bitmap bitmap, WatermarkInfo watermarkInfo) {
        WatermarkDevice watermarkDevice;
        boolean z;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float watermarkRealScale = getWatermarkRealScale((float) width, ((float) height) - this.watermarkHeight);
        StringBuilder a2 = bl2.a("[addWatermark] width: ", width, ", height: ", height, ", realScale: ");
        a2.append(watermarkRealScale);
        cj0.c(TAG, a2.toString());
        if (!bitmap.isMutable()) {
            bitmap = bitmap.copy(bitmap.getConfig(), true);
        }
        Canvas canvas = new Canvas(bitmap);
        canvas.save();
        if (watermarkInfo.getDevice() != null) {
            watermarkDevice = watermarkInfo.getDevice();
        } else {
            watermarkDevice = null;
        }
        if (watermarkDevice == null || !watermarkDevice.isHasselDevice()) {
            z = false;
        } else {
            z = true;
        }
        addWatermarkImpl(watermarkInfo, watermarkRealScale, canvas, width, height, z);
        canvas.restore();
    }

    private Bitmap generateNewBmpByOrientation(int i, float f, float f2, int i2, int i3, Bitmap bitmap, boolean z) {
        float f3 = (float) i3;
        float f4 = z ? 1.0f : 0.0f;
        float ceil = ((float) Math.ceil((double) ((f2 * f3) / f))) + f4;
        float f5 = (float) i2;
        float ceil2 = ((float) Math.ceil((double) ((f2 * f5) / f))) + f4;
        int i4 = (int) (f5 - ceil);
        int i5 = (int) (f3 - ceil2);
        if (i == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i2, i5, (Matrix) null, false);
        }
        if (i == 90) {
            return Bitmap.createBitmap(bitmap, (int) ceil, 0, i4, i3, (Matrix) null, false);
        }
        if (i == 180) {
            return Bitmap.createBitmap(bitmap, 0, (int) ceil2, i2, i5, (Matrix) null, false);
        }
        if (i == 270) {
            return Bitmap.createBitmap(bitmap, 0, 0, i4, i3, (Matrix) null, false);
        }
        cj0.f(TAG, "[generateNewBmpByOrientation] unknown orientation: " + i, null);
        return bitmap;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine
    @NonNull
    public WatermarkEditResult addWatermarkBackground(@NonNull Context context, @NonNull Bitmap bitmap, int i, @Nullable SpringFestivalStyle springFestivalStyle) {
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.DRAW_BACKGROUND, null, null, bitmap, null);
        if (bitmap.isRecycled()) {
            cj0.f(TAG, "[addWatermarkBackground] srcBitmap is recycled", null);
            watermarkEditResult.setErrorMsg("[hassel] srcBitmap is recycled");
            return watermarkEditResult;
        }
        this.context = context;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) width;
        float f2 = (float) height;
        float watermarkRealScale = getWatermarkRealScale(f, f2);
        float watermarkHeight = getWatermarkHeight(context, watermarkRealScale);
        this.watermarkHeight = watermarkHeight;
        int ceil = (int) Math.ceil((double) (watermarkHeight + f2));
        StringBuilder a2 = bl2.a("[addWatermarkBackground] width: ", width, ", height: ", height, " realScale: ");
        a2.append(watermarkRealScale);
        a2.append(", watermarkHeight:");
        a2.append(this.watermarkHeight);
        a2.append(", watermarkBgBmpHeight:");
        a2.append(ceil);
        cj0.c(TAG, a2.toString());
        Bitmap d = BitmapUtil.d(width, ceil, Bitmap.Config.ARGB_8888);
        if (bitmap.getColorSpace() != null) {
            BitmapUtil.h(d, bitmap.getColorSpace(), "create new bitmap");
        }
        Canvas canvas = new Canvas(d);
        canvas.save();
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, f, f2), (Paint) null);
        Paint paint = new Paint();
        paint.setColor(i);
        canvas.drawRect(new Rect(0, height, width, ceil), paint);
        canvas.restore();
        cj0.c(TAG, "[addWatermarkBackground], onPreCreate, newBmp width:" + d.getWidth() + ", newBmp height: " + d.getHeight());
        watermarkEditResult.setSuccess(true);
        watermarkEditResult.setBitmap(d);
        return watermarkEditResult;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine
    @NonNull
    public WatermarkEditResult addWatermarkContent(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, boolean z) {
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.DRAW_CONTENT, null, null, bitmap, null);
        if (bitmap.isRecycled()) {
            cj0.f(TAG, "[addWatermarkContent] srcBitmap is recycled", null);
            watermarkEditResult.setErrorMsg("[hassel] srcBitmap is recycled");
            return watermarkEditResult;
        }
        addWatermark(bitmap, watermarkInfo);
        RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), this.watermarkHeight);
        watermarkEditResult.setSuccess(true);
        watermarkEditResult.setDisplayRectF(rectF);
        watermarkEditResult.setBitmap(bitmap);
        return watermarkEditResult;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public float getWatermarkHeight(@NonNull Context context, float f) {
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public float getWatermarkRealScale(float f, float f2) {
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine
    @NonNull
    public WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2) {
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.REMOVE_WATERMARK, null, null, bitmap, null);
        WatermarkParams watermarkParams = null;
        if (bitmap.isRecycled()) {
            cj0.f(TAG, "[removeWatermark] error", null);
            watermarkEditResult.setErrorMsg("[hassel] srcBitmap is recycled");
            return watermarkEditResult;
        }
        WatermarkParams params = watermarkInfo.getParams();
        if (params != null) {
            if (!params.getDisplayRect().isEmpty()) {
                watermarkParams = params;
            }
            if (watermarkParams != null) {
                float width = watermarkParams.getDisplayRect().width();
                float height = watermarkParams.getDisplayRect().height();
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                StringBuilder a2 = d0f.a("[removeWatermark] watermarkWidth: ", width, ", watermarkHeight: ", height, ", bitmapWidth: ");
                u61.b(a2, width2, ", bitmapHeight: ", height2, ", rotation: ");
                a2.append(watermarkParams.getRotation());
                cj0.c(TAG, a2.toString());
                Bitmap generateNewBmpByOrientation = generateNewBmpByOrientation(watermarkParams.getRotation(), width, height, width2, height2, bitmap, watermarkParams.isFrameTypeWatermark());
                if (generateNewBmpByOrientation != bitmap) {
                    watermarkEditResult.setSuccess(true);
                    watermarkEditResult.setBitmap(generateNewBmpByOrientation);
                } else {
                    watermarkEditResult.setErrorMsg("[generateNewBmpByOrientation] unknown rotation: " + watermarkParams.getRotation());
                }
                return watermarkEditResult;
            }
        }
        watermarkEditResult.setErrorMsg("[hassel] params is null or displayRect is empty");
        return watermarkEditResult;
    }

    public void setWatermarkHeight(float f) {
        this.watermarkHeight = f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public void addWatermarkImpl(@NonNull WatermarkInfo watermarkInfo, float f, @NonNull Canvas canvas, int i, int i2, boolean z) {
    }
}
