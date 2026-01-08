package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.oplus.aiunit.vision.iyn;
import com.oplus.aiunit.vision.kyn;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.watermark.result.WatermarkProcessResult;
import com.oplus.ocs.ipu.watermark.WatermarkConstant$FrameWatermarkStyle;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.RealmeWatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkColorInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDevice;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDirectorFilterInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkFilterInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPattern;
import com.oplus.tbluniformeditor.plugins.watermark.utils.WatermarkUtil;
import java.util.Objects;

/* loaded from: classes4.dex */
public class IPUWatermarkEditor extends BaseIPUWatermarkEditor {

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.IPUWatermarkEditor$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern = iArr;
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_FRAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_STREET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_NO_WATERMARK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public IPUWatermarkEditor(@NonNull Context context, @NonNull PhoneInfo phoneInfo) {
        super(context, phoneInfo);
    }

    public Pair<Bitmap, RectF> captureWatermarkRegion(WatermarkInfo watermarkInfo, Bitmap bitmap, WatermarkProcessResult watermarkProcessResult) {
        RectF rectF;
        WatermarkParams params = watermarkInfo.getParams();
        Bitmap bitmap2 = null;
        if (params == null) {
            rectF = null;
        } else if (WatermarkUtil.isFloatWatermark(params.getPattern())) {
            Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            Canvas canvas = new Canvas(copy);
            RectF rectF2 = new RectF(0.0f, 0.0f, (float) copy.getWidth(), (float) copy.getHeight());
            canvas.save();
            try {
                canvas.clipRect(rectF2);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                RectF rectF3 = new RectF((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderX(), (((float) copy.getHeight()) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderY())) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBitmap().getHeight()), ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderX()) + ((float) watermarkProcessResult.getWatermarkBitmapHold().getBitmap().getWidth()), ((float) copy.getHeight()) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderY()));
                canvas.save();
                try {
                    canvas.drawBitmap(watermarkProcessResult.getWatermarkBitmapHold().getBitmap(), (Rect) null, rectF3, (Paint) null);
                    canvas.restore();
                    bitmap2 = copy;
                    rectF = rectF3;
                } finally {
                }
            } finally {
            }
        } else {
            rectF = new RectF(0.0f, 0.0f, (float) watermarkProcessResult.getResultBitmap().getWidth(), ((float) watermarkProcessResult.getResultBitmap().getHeight()) - ((float) bitmap.getHeight()));
        }
        return new Pair<>(bitmap2, rectF);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor
    public iyn getWatermarkProcessParameter(WatermarkInfo watermarkInfo, Bitmap bitmap) {
        String str;
        boolean z;
        boolean z2;
        WatermarkFilterInfo filter;
        String str2;
        boolean z3;
        String str3;
        String str4;
        boolean z4;
        String str5;
        String str6;
        WatermarkContent content = watermarkInfo.getContent();
        String str7 = "";
        if (content != null) {
            str = getPhotoDevice(content, watermarkInfo.hasNormalWatermark());
        } else {
            str = str7;
        }
        int i = 0;
        if (content == null || !content.isShotOnRealmeDevice(this.mContext)) {
            z = false;
        } else {
            z = true;
        }
        WatermarkDevice device = watermarkInfo.getDevice();
        if (device == null || !device.isHasselDevice()) {
            z2 = false;
        } else {
            z2 = true;
        }
        iyn.c userConfig = getUserConfig(watermarkInfo);
        iyn.b captureInfo = getCaptureInfo(watermarkInfo);
        int[] iArr = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern;
        WatermarkParams params = watermarkInfo.getParams();
        Objects.requireNonNull(params);
        int i2 = iArr[params.getPattern().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    RealmeWatermarkInfo realmeWatermarkInfo = watermarkInfo.getRealmeWatermarkInfo();
                    if (!(realmeWatermarkInfo == null || (filter = realmeWatermarkInfo.getFilter()) == null)) {
                        str7 = filter.getInfo();
                    }
                    iyn iyn = new iyn();
                    iyn.m = 6;
                    iyn.q = str;
                    iyn.r = str7;
                    iyn.o = captureInfo;
                    return iyn;
                } else if (i2 == 4) {
                    iyn iyn2 = new iyn();
                    iyn2.m = 5;
                    iyn2.q = str;
                    iyn2.j = 0;
                    iyn2.o = captureInfo;
                    return iyn2;
                } else if (i2 != 5) {
                    return null;
                } else {
                    RealmeWatermarkInfo realmeWatermarkInfo2 = watermarkInfo.getRealmeWatermarkInfo();
                    if (realmeWatermarkInfo2 != null) {
                        WatermarkColorInfo colorInfo = realmeWatermarkInfo2.getColorInfo();
                        if (colorInfo != null) {
                            z4 = colorInfo.isUseBlackBackground();
                            str5 = colorInfo.getColors();
                        } else {
                            str5 = str7;
                            z4 = false;
                        }
                        WatermarkDirectorFilterInfo directorFilterInfo = realmeWatermarkInfo2.getDirectorFilterInfo();
                        if (directorFilterInfo != null) {
                            str7 = directorFilterInfo.getDirectorDesc();
                            str6 = directorFilterInfo.getDirectorFilter();
                        } else {
                            str6 = str7;
                        }
                        str3 = str6;
                        str2 = str5;
                        str4 = str7;
                        z3 = z4;
                    } else {
                        str4 = str7;
                        str3 = str4;
                        str2 = str3;
                        z3 = false;
                    }
                    if (device != null) {
                        i = device.getSubWatermarkType();
                    }
                    iyn.a aVar = new iyn.a(str);
                    aVar.a(captureInfo, str4, str3, z3, str2, i);
                    return aVar.f5686a;
                }
            } else if (z2) {
                iyn iyn3 = new iyn();
                iyn3.m = 4;
                iyn3.q = str;
                iyn3.g = WatermarkConstant$FrameWatermarkStyle.HASSELBLAD;
                iyn3.j = 0;
                iyn3.o = captureInfo;
                return iyn3;
            } else {
                iyn iyn4 = new iyn();
                iyn4.m = 4;
                iyn4.q = str;
                iyn4.g = WatermarkConstant$FrameWatermarkStyle.GENERAL;
                iyn4.j = 0;
                iyn4.o = captureInfo;
                return iyn4;
            }
        } else if (z2) {
            iyn iyn5 = new iyn();
            iyn5.m = 3;
            iyn5.q = str;
            iyn5.p = userConfig;
            return iyn5;
        } else {
            iyn iyn6 = new iyn();
            if (z) {
                iyn6.m = 1;
            } else {
                iyn6.m = 0;
            }
            iyn6.q = str;
            iyn6.p = userConfig;
            return iyn6;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor
    public WatermarkEditResult postProcessIpuAddWatermarkResult(WatermarkInfo watermarkInfo, Bitmap bitmap, WatermarkProcessResult watermarkProcessResult, int i) {
        Pair<Bitmap, RectF> captureWatermarkRegion = captureWatermarkRegion(watermarkInfo, bitmap, watermarkProcessResult);
        return new WatermarkEditResult(true, null, null, captureWatermarkRegion.second, BitmapUtil.g(watermarkProcessResult.getResultBitmap(), i, true), BitmapUtil.g(captureWatermarkRegion.first, i, true), null);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor, com.oplus.tbluniformeditor.plugins.watermark.engine.IGraphicWatermarkEditor
    @NonNull
    public WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2) {
        return new WatermarkEditResult(false, null, null, null, null, null);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor
    public kyn createWatermarkClient() {
        return (kyn) IPUClient.a(this.mContext, kyn.class);
    }
}
