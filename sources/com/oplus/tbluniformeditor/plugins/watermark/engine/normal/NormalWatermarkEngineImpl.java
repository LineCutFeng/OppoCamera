package com.oplus.tbluniformeditor.plugins.watermark.engine.normal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalStyle;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkCode;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPattern;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.hasseldevice.HasselDeviceDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.hasseldevice.HasselDeviceDrawImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.NormalDeviceDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.NormalDeviceDrawImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.RealmeNormalDeviceDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.RealmeNormalDeviceDrawImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.privacywatermark.PrivacyWatermarkDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.privacywatermark.PrivacyWatermarkDrawImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.privacywatermark.RealmePrivacyWatermarkDrawConfig;

/* loaded from: classes4.dex */
public class NormalWatermarkEngineImpl implements IWatermarkEngine {
    private static final float PHOTO_BASE_WIDTH = 1080.0f;
    private static final float TABLE_AND_FOLD_RADIO = 0.8333333f;
    private static final String TAG = e93.d("NormalWatermarkEngineImpl");
    private static final float WATERMARK_DENSITY = 3.0f;
    private static final int WATERMARK_NORMAL_BASE_WIDTH = 984;
    private static final float WATERMARK_RADIO = 1.097561f;
    private Context context;
    private PhoneInfo phoneInfo;

    public NormalWatermarkEngineImpl(@NonNull PhoneInfo phoneInfo) {
        this.phoneInfo = phoneInfo;
    }

    private BaseDrawConfig getDrawConfig(WatermarkInfo watermarkInfo, float f, float f2, float f3) {
        WatermarkPattern watermarkPattern;
        boolean z;
        WatermarkParams params = watermarkInfo.getParams();
        if (params != null) {
            watermarkPattern = params.getPattern();
        } else {
            watermarkPattern = null;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_PRIVACY) {
            z = true;
        } else {
            z = false;
        }
        WatermarkContent content = watermarkInfo.getContent();
        if (z) {
            if (this.phoneInfo.isRealmeBrand()) {
                return new RealmePrivacyWatermarkDrawConfig(this.context, watermarkInfo, f, f2, f3);
            }
            return new PrivacyWatermarkDrawConfig(this.context, watermarkInfo, f, f2, f3);
        } else if (content == null || !content.isShotOnRealmeDevice(this.context)) {
            if (watermarkInfo.getDevice() == null || !watermarkInfo.getDevice().isHasselDevice()) {
                return new NormalDeviceDrawConfig(this.context, watermarkInfo, f, f2, f3, this.phoneInfo);
            }
            return new HasselDeviceDrawConfig(this.context, watermarkInfo, f, f2, f3);
        } else if (this.phoneInfo.isRealmeBrand()) {
            return new RealmeNormalDeviceDrawConfig(this.context, watermarkInfo, f, f2, f3, this.phoneInfo);
        } else {
            return new RealmeNormalDeviceDrawConfig(this.context, watermarkInfo, f / 3.0f, f2, f3, this.phoneInfo);
        }
    }

    private IDrawNormalWatermark getDrawImpl(BaseDrawConfig baseDrawConfig) {
        if (baseDrawConfig instanceof HasselDeviceDrawConfig) {
            return new HasselDeviceDrawImpl(this.context, baseDrawConfig.getScale(), baseDrawConfig);
        }
        if (baseDrawConfig instanceof RealmeNormalDeviceDrawConfig) {
            return new RealmeNormalDeviceDrawImpl(this.context, baseDrawConfig.getScale(), baseDrawConfig);
        }
        if (baseDrawConfig instanceof NormalDeviceDrawConfig) {
            return new NormalDeviceDrawImpl(this.context, baseDrawConfig.getScale(), baseDrawConfig, this.phoneInfo);
        }
        if (baseDrawConfig instanceof PrivacyWatermarkDrawConfig) {
            return new PrivacyWatermarkDrawImpl(baseDrawConfig);
        }
        return new NormalDeviceDrawImpl(this.context, baseDrawConfig.getScale(), baseDrawConfig, this.phoneInfo);
    }

    private Bitmap getTransparentBgBitmap(Bitmap bitmap, IDrawNormalWatermark iDrawNormalWatermark) {
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(copy);
        RectF rectF = new RectF(0.0f, 0.0f, (float) copy.getWidth(), (float) copy.getHeight());
        int save = canvas.save();
        try {
            canvas.clipRect(rectF);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.restoreToCount(save);
            save = canvas.save();
            try {
                iDrawNormalWatermark.drawContent(canvas);
                return copy;
            } finally {
            }
        } finally {
        }
    }

    private float getWatermarkRealScale(float f, float f2) {
        float f3;
        if (this.phoneInfo.isRealmeBrand()) {
            f3 = Math.min(f, f2) / 984.0f;
        } else {
            f3 = (Math.min(f, f2) / 1080.0f) * WATERMARK_RADIO * 3.0f;
        }
        if (this.phoneInfo.isTablet()) {
            return f3 * TABLE_AND_FOLD_RADIO;
        }
        return f3;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine
    @NonNull
    public WatermarkEditResult addWatermarkBackground(@NonNull Context context, @NonNull Bitmap bitmap, int i, @Nullable SpringFestivalStyle springFestivalStyle) {
        this.context = context;
        return new WatermarkEditResult(true, WatermarkCode.DRAW_BACKGROUND, null, null, bitmap, null);
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine
    @NonNull
    public WatermarkEditResult addWatermarkContent(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, boolean z) {
        Bitmap bitmap2 = null;
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.DRAW_CONTENT, null, null, bitmap, null);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) width;
        float f2 = (float) height;
        float watermarkRealScale = getWatermarkRealScale(f, f2);
        if (watermarkInfo.getParams() == null) {
            cj0.m(TAG, "[addWatermarkContent] params is null", null);
            watermarkEditResult.setErrorMsg("[addWatermarkContent] params is null.");
            return watermarkEditResult;
        }
        IDrawNormalWatermark drawImpl = getDrawImpl(getDrawConfig(watermarkInfo, watermarkRealScale, f, f2));
        RectF displayRectF = drawImpl.getDisplayRectF();
        String str = TAG;
        StringBuilder a2 = bl2.a("[addWatermarkContent]: bitmap width: ", width, ", bitmap height: ", height, ", captureRect: ");
        a2.append(displayRectF);
        cj0.c(str, a2.toString());
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        if (copy == null || copy.getWidth() <= 0 || copy.getHeight() <= 0) {
            watermarkEditResult.setSuccess(false);
            watermarkEditResult.setErrorMsg("[addWatermarkContent] copy bitmap error");
            cj0.f(str, "[addWatermarkContent] can't add watermark because copyBmp is null or size less than zero", null);
        } else {
            Canvas canvas = new Canvas(copy);
            int save = canvas.save();
            try {
                drawImpl.drawContent(canvas);
                canvas.restoreToCount(save);
                watermarkEditResult.setSuccess(true);
                watermarkEditResult.setDisplayRectF(displayRectF);
                watermarkEditResult.setBitmap(copy);
                if (z) {
                    bitmap2 = getTransparentBgBitmap(bitmap, drawImpl);
                }
                watermarkEditResult.setTransparentBgBitmap(bitmap2);
            } catch (Throwable th) {
                canvas.restoreToCount(save);
                throw th;
            }
        }
        return watermarkEditResult;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine
    @NonNull
    public WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2) {
        RectF rectF;
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.REMOVE_WATERMARK, null, null, null, null);
        Bitmap d = BitmapUtil.d(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmap.getColorSpace() != null) {
            BitmapUtil.h(d, bitmap.getColorSpace(), "create new bitmap");
        }
        Canvas canvas = new Canvas(d);
        canvas.save();
        RectF rectF2 = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        WatermarkParams params = watermarkInfo.getParams();
        if (params != null) {
            rectF = params.getDisplayRect();
        } else {
            rectF = null;
        }
        if (bitmap2 == null || rectF == null) {
            cj0.f(TAG, "[removeWatermark] data is null", null);
            canvas.restore();
            watermarkEditResult.setErrorMsg("[removeWatermark] data is null");
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rectF2, (Paint) null);
            canvas.drawBitmap(bitmap2, (Rect) null, rectF, (Paint) null);
            canvas.restore();
            watermarkEditResult.setSuccess(true);
            watermarkEditResult.setDisplayRectF(rectF);
            watermarkEditResult.setBitmap(d);
        }
        return watermarkEditResult;
    }
}
