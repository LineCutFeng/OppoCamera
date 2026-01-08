package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalStyle;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPattern;
import com.oplus.tbluniformeditor.plugins.watermark.engine.color.ColorWatermarkDrawEngineImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkDrawEngineImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.lonely.LonelyPlanetWatermarkDrawEngineImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.normal.NormalWatermarkEngineImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.springfestival.SpringFestivalWatermarkDrawEngineImpl;
import com.oplus.tbluniformeditor.plugins.watermark.engine.street.StreetWatermarkDrawEngineImpl;

/* loaded from: classes4.dex */
public class GalleryWatermarkEditor implements IGraphicWatermarkEditor {
    public static final String TAG = "GalleryWatermarkEditor";
    private Context context;
    private IWatermarkEngine iColorWatermarkImpl;
    private IWatermarkEngine iLonelyPlanetWatermarkImpl;
    private IWatermarkEngine iNormalWatermarkImpl;
    private IWatermarkEngine iStreetWatermarkImpl;
    private PhoneInfo phoneInfo;
    private IWatermarkEngine iFrameWatermarkImpl = new FrameWatermarkDrawEngineImpl();
    private IWatermarkEngine iSpringFestivalWatermarkImpl = new SpringFestivalWatermarkDrawEngineImpl();

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.GalleryWatermarkEditor$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern = iArr;
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_STREET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_COLOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public GalleryWatermarkEditor(@NonNull Context context, @NonNull PhoneInfo phoneInfo) {
        this.context = context;
        this.phoneInfo = phoneInfo;
        this.iNormalWatermarkImpl = new NormalWatermarkEngineImpl(this.phoneInfo);
        this.iStreetWatermarkImpl = new StreetWatermarkDrawEngineImpl(this.phoneInfo);
        this.iLonelyPlanetWatermarkImpl = new LonelyPlanetWatermarkDrawEngineImpl(this.phoneInfo);
        this.iColorWatermarkImpl = new ColorWatermarkDrawEngineImpl(this.phoneInfo);
    }

    private IWatermarkEngine getImplByPattern(WatermarkPattern watermarkPattern) {
        if (watermarkPattern == null) {
            return this.iNormalWatermarkImpl;
        }
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[watermarkPattern.ordinal()];
        if (i == 1) {
            return this.iFrameWatermarkImpl;
        }
        if (i == 2) {
            return this.iStreetWatermarkImpl;
        }
        if (i == 3) {
            return this.iLonelyPlanetWatermarkImpl;
        }
        if (i == 4) {
            return this.iColorWatermarkImpl;
        }
        if (i != 5) {
            return this.iNormalWatermarkImpl;
        }
        return this.iSpringFestivalWatermarkImpl;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IGraphicWatermarkEditor
    @NonNull
    public WatermarkEditResult addWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo) {
        WatermarkPattern watermarkPattern;
        int i;
        SpringFestivalStyle springFestivalStyle;
        boolean z;
        int backgroundColor = watermarkInfo.getBackgroundColor();
        WatermarkParams params = watermarkInfo.getParams();
        if (params != null) {
            watermarkPattern = params.getPattern();
        } else {
            watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
        }
        IWatermarkEngine implByPattern = getImplByPattern(watermarkPattern);
        if (params != null && params.isGrayImage()) {
            return implByPattern.addWatermarkBackground(this.context, bitmap, backgroundColor, null);
        }
        if (params != null) {
            i = params.getRotation();
        } else {
            i = 0;
        }
        Bitmap g = BitmapUtil.g(bitmap, 360 - i, false);
        SpringFestivalParams springFestivalParams = watermarkInfo.getSpringFestivalParams();
        Context context = this.context;
        if (springFestivalParams != null) {
            springFestivalStyle = springFestivalParams.getStyle();
        } else {
            springFestivalStyle = null;
        }
        WatermarkEditResult addWatermarkBackground = implByPattern.addWatermarkBackground(context, g, backgroundColor, springFestivalStyle);
        if (!addWatermarkBackground.isSuccess()) {
            g.recycle();
            return addWatermarkBackground;
        }
        if (params == null || !params.isFloatWatermark()) {
            z = false;
        } else {
            z = true;
        }
        Bitmap bitmap2 = addWatermarkBackground.getBitmap();
        if (bitmap2 != null) {
            WatermarkEditResult addWatermarkContent = implByPattern.addWatermarkContent(bitmap2, watermarkInfo, z);
            Bitmap g2 = BitmapUtil.g(addWatermarkContent.getBitmap(), i, true);
            if (g2 != null) {
                addWatermarkContent.setBitmap(g2);
            } else {
                addWatermarkContent.setSuccess(false);
                addWatermarkContent.setBitmap(null);
            }
            if (z) {
                addWatermarkContent.setTransparentBgBitmap(BitmapUtil.g(addWatermarkContent.getTransparentBgBitmap(), i, true));
            }
            return addWatermarkContent;
        }
        cj0.f(TAG, "[addWatermark] bitmap is null.", null);
        return addWatermarkBackground;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IGraphicWatermarkEditor
    @NonNull
    public WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2) {
        WatermarkPattern watermarkPattern;
        WatermarkParams params = watermarkInfo.getParams();
        if (params != null) {
            watermarkPattern = params.getPattern();
        } else {
            watermarkPattern = null;
        }
        return getImplByPattern(watermarkPattern).removeWatermark(bitmap, watermarkInfo, bitmap2);
    }

    public GalleryWatermarkEditor(@NonNull Context context, @NonNull String str, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this.context = context;
        this.phoneInfo = new PhoneInfo(str, z, z2, z3, z4, false, i);
        this.iNormalWatermarkImpl = new NormalWatermarkEngineImpl(this.phoneInfo);
        this.iStreetWatermarkImpl = new StreetWatermarkDrawEngineImpl(this.phoneInfo);
        this.iLonelyPlanetWatermarkImpl = new LonelyPlanetWatermarkDrawEngineImpl(this.phoneInfo);
        this.iColorWatermarkImpl = new ColorWatermarkDrawEngineImpl(this.phoneInfo);
    }
}
