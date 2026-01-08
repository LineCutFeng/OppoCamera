package com.oplus.tbluniformeditor.plugins.watermark.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.g01;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.vgc;
import com.oplus.aiunit.vision.yge;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.UltraHdrInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPattern;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IPUAiMasterWatermarkEditor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class WatermarkUtil {
    private static final int ALIGINED_STRIDE_UP_BASE = 3;
    private static final int COLOR_B = 2;
    private static final int COLOR_G = 1;
    private static final int COLOR_R = 0;
    private static final float CORRECT_MIN_PIXEL = 0.0f;
    private static final float DIFF_MIN_PIXEL = 1.0f;
    private static final int NUMBER_4 = 4;
    private static final float OPLUS_R_BASE_DESIGN_HEIGHT = 656.0f;
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT_HDR = 2;
    private static final int ROAD_MAP_COUNT_SDR = 1;
    public static final int ROTATION_0 = 0;
    public static final int ROTATION_180 = 180;
    public static final int ROTATION_270 = 270;
    public static final int ROTATION_360 = 360;
    public static final int ROTATION_90 = 90;
    private static final String TAG = e93.d("WatermarkUtil");

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.utils.WatermarkUtil$1  reason: invalid class name */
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
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_STREET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_COLOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_AI_MASTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private WatermarkUtil() {
    }

    public static void addGainWatermark(int i, @NonNull SourceInfo sourceInfo) {
        Rect calculateExpandRect = calculateExpandRect(i, ((float) sourceInfo.getDstBitmap().getWidth()) / ((float) sourceInfo.getDstBitmap().getHeight()), sourceInfo.getSrcGainBitmap().getWidth(), sourceInfo.getSrcGainBitmap().getHeight());
        new Canvas(sourceInfo.getDstGainBitmap()).drawBitmap(sourceInfo.getSrcGainBitmap(), (float) calculateExpandRect.left, (float) calculateExpandRect.top, (Paint) null);
    }

    public static void addGainWatermarkAiMaster(Context context, JSONObject jSONObject, int i, @NonNull SourceInfo sourceInfo, UltraHdrInfo ultraHdrInfo) {
        int[] watermarkFinalPictureParams = IPUAiMasterWatermarkEditor.getWatermarkFinalPictureParams(context, jSONObject, new Size(sourceInfo.getSrcBitmap().getWidth(), sourceInfo.getSrcBitmap().getHeight()), i);
        if (watermarkFinalPictureParams == null) {
            cj0.f(TAG, "calcGainBitmapSizeAiMaster finalPicParams not valid", null);
            return;
        }
        RectF calculateExpandRectAiMaster = calculateExpandRectAiMaster(watermarkFinalPictureParams, sourceInfo.getSrcBitmap().getWidth(), sourceInfo.getSrcBitmap().getHeight(), sourceInfo.getSrcGainBitmap().getWidth(), sourceInfo.getSrcGainBitmap().getHeight());
        Canvas canvas = new Canvas(sourceInfo.getDstGainBitmap());
        if (shouldProcessHdrGainMap(sourceInfo, ultraHdrInfo)) {
            processHdrGainMap(sourceInfo, ultraHdrInfo, canvas, calculateExpandRectAiMaster);
        } else {
            canvas.drawBitmap(sourceInfo.getSrcGainBitmap(), calculateExpandRectAiMaster.left, calculateExpandRectAiMaster.top, (Paint) null);
        }
    }

    public static Size calcGainBitmapSize(@NonNull Context context, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull Size size) {
        return calcGainBitmapSizeAiMaster(context, iPluginArgumentsAccessor, size);
    }

    private static Size calcGainBitmapSizeAiMaster(@NonNull Context context, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull Size size) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return null;
        }
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PARAMS_INFO, null);
        if (hashMap == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        }
        WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
        String str2 = (String) hashMap.get(Const.KEY_WATERMARK_PATTERN);
        if (str2 != null) {
            watermarkPattern = WatermarkPattern.valueOf(str2);
        }
        if (watermarkPattern != WatermarkPattern.PATTERN_AI_MASTER) {
            return calcGainBitmapSizeTradition(context, iPluginArgumentsAccessor, size);
        }
        HashMap hashMap2 = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_AI_MASTER_INFO, null);
        if (hashMap2 == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        }
        String str3 = (String) hashMap2.get(Const.KEY_WATERMARK_AI_MASTER_STYLE_ID);
        JSONObject jSONObject = (JSONObject) hashMap2.get(Const.KEY_WATERMARK_AI_MASTER_STYLE_JSON);
        if (str3 == null || jSONObject == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        }
        Integer num = (Integer) hashMap.get(Const.KEY_WATERMARK_ROTATION);
        int intValue = num != null ? num.intValue() : 0;
        int i = (intValue + 360) % 360;
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (iArr != null && iArr2 != null && iArr.length == 2 && iArr2.length == 2) {
            if (IPUAiMasterWatermarkEditor.isOnlyOverlayWatermark(jSONObject)) {
                return new Size(iArr[1], iArr2[1]);
            }
            if (str.equals(Const.CMD_WATERMARK_ADD)) {
                int[] watermarkFinalPictureParams = IPUAiMasterWatermarkEditor.getWatermarkFinalPictureParams(context, jSONObject, new Size(iArr[0], iArr2[0]), intValue);
                if (watermarkFinalPictureParams == null || watermarkFinalPictureParams.length != 6) {
                    setResultInfo(iPluginArgumentsAccessor, 1001);
                    return null;
                }
                RectF calculateExpandRectAiMaster = calculateExpandRectAiMaster(watermarkFinalPictureParams, iArr[0], iArr2[0], iArr[1], iArr2[1]);
                return new Size(Math.round(calculateExpandRectAiMaster.width()), Math.round(calculateExpandRectAiMaster.height()));
            } else if (str.equals(Const.CMD_WATERMARK_REMOVE)) {
                RectF rectF = (RectF) hashMap2.get(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT);
                if (rectF == null) {
                    setResultInfo(iPluginArgumentsAccessor, 1002);
                    return null;
                }
                Rect calculateCropRectAiMaster = calculateCropRectAiMaster(resetDisplayRectIfNeed(iPluginArgumentsAccessor, new Size(iArr[0], iArr2[0]), rectF), i, iArr[0], iArr2[0], iArr[1], iArr2[1]);
                return new Size(calculateCropRectAiMaster.width(), calculateCropRectAiMaster.height());
            }
        }
        return null;
    }

    private static Size calcGainBitmapSizeTradition(@NonNull Context context, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull Size size) {
        WatermarkPattern watermarkPattern;
        int i;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return null;
        }
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PARAMS_INFO, null);
        if (hashMap == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        }
        WatermarkPattern watermarkPattern2 = WatermarkPattern.PATTERN_NORMAL;
        String str2 = (String) hashMap.get(Const.KEY_WATERMARK_PATTERN);
        if (str2 != null) {
            watermarkPattern = WatermarkPattern.valueOf(str2);
        } else {
            watermarkPattern = watermarkPattern2;
        }
        RectF rectF = (RectF) hashMap.get(Const.KEY_WATERMARK_DISPLAY_RECT);
        Integer num = (Integer) hashMap.get(Const.KEY_WATERMARK_ROTATION);
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int i2 = (i + 360) % 360;
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (iArr == null || iArr2 == null || rectF == null || iArr.length != 2 || iArr2.length != 2) {
            return null;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_NO_WATERMARK || watermarkPattern == watermarkPattern2 || watermarkPattern == WatermarkPattern.PATTERN_PRIVACY) {
            return new Size(iArr[1], iArr2[1]);
        }
        if (str.equals(Const.CMD_WATERMARK_ADD)) {
            Rect calculateExpandRect = calculateExpandRect(i2, ((float) size.getWidth()) / ((float) size.getHeight()), iArr[1], iArr2[1]);
            return new Size(calculateExpandRect.right, calculateExpandRect.bottom);
        } else if (!str.equals(Const.CMD_WATERMARK_REMOVE)) {
            return null;
        } else {
            RectF resetDisplayRectIfNeed = resetDisplayRectIfNeed(iPluginArgumentsAccessor, new Size(iArr[0], iArr2[0]), rectF);
            Size generateNewBmpSizeByOrientation = generateNewBmpSizeByOrientation(i, resetDisplayRectIfNeed.width(), resetDisplayRectIfNeed.height(), iArr[0], iArr2[0], isFrameTypeWatermark(watermarkPattern));
            Rect calculateCropRect = calculateCropRect(i2, ((float) generateNewBmpSizeByOrientation.getWidth()) / ((float) generateNewBmpSizeByOrientation.getHeight()), iArr[1], iArr2[1]);
            return new Size(calculateCropRect.width(), calculateCropRect.height());
        }
    }

    public static Size calcPrimaryBitmapSize(@NonNull Context context, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return calcPrimaryBitmapSizeAiMaster(context, iPluginArgumentsAccessor);
    }

    private static Size calcPrimaryBitmapSizeAiMaster(@NonNull Context context, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int i;
        boolean z;
        int[] iArr;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return null;
        }
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PARAMS_INFO, null);
        if (hashMap == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (iArr2 == null || iArr3 == null) {
            cj0.f(TAG, "[calcPrimaryBitmapSizeForAiMasterWatermark] inputSourceMapWidth or inputSourceMapHeight not valid", null);
            return null;
        }
        WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
        String str2 = (String) hashMap.get(Const.KEY_WATERMARK_PATTERN);
        if (str2 != null) {
            watermarkPattern = WatermarkPattern.valueOf(str2);
        }
        if (watermarkPattern != WatermarkPattern.PATTERN_AI_MASTER) {
            return calcPrimaryBitmapSizeTradition(context, iPluginArgumentsAccessor);
        }
        HashMap hashMap2 = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_AI_MASTER_INFO, null);
        if (hashMap2 == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        }
        String str3 = (String) hashMap2.get(Const.KEY_WATERMARK_AI_MASTER_STYLE_ID);
        JSONObject jSONObject = (JSONObject) hashMap2.get(Const.KEY_WATERMARK_AI_MASTER_STYLE_JSON);
        if (str3 == null || jSONObject == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        } else if (IPUAiMasterWatermarkEditor.isOnlyOverlayWatermark(jSONObject)) {
            return new Size(iArr2[0], iArr3[0]);
        } else {
            if (str.equals(Const.CMD_WATERMARK_ADD)) {
                try {
                    Integer num = (Integer) hashMap.get(Const.KEY_WATERMARK_ROTATION);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = 0;
                    }
                    if (!vgc.a(iArr2[0]) || !vgc.a(iArr3[0])) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        iArr = IPUAiMasterWatermarkEditor.getWatermarkFinalPictureParams(context, jSONObject, new Size(getAlignedStrideUpToMultipleOf4(iArr2[0]), getAlignedStrideUpToMultipleOf4(iArr3[0])), i);
                    } else {
                        iArr = IPUAiMasterWatermarkEditor.getWatermarkFinalPictureParams(context, jSONObject, new Size(iArr2[0], iArr3[0]), i);
                    }
                    if (iArr != null && iArr.length == 6) {
                        return new Size(iArr[4], iArr[5]);
                    }
                    setResultInfo(iPluginArgumentsAccessor, 1001);
                    return null;
                } catch (Exception e) {
                    yge.b(e, new StringBuilder("[calcPrimaryBitmapSizeForAiMasterWatermark] failed:"), TAG, null);
                    return null;
                }
            } else {
                if (str.equals(Const.CMD_WATERMARK_REMOVE)) {
                    if (IPUAiMasterWatermarkEditor.isOnlyOverlayWatermark(jSONObject)) {
                        if (((RectF) hashMap.get(Const.KEY_WATERMARK_DISPLAY_RECT)) != null) {
                            return new Size(iArr2[0], iArr3[0]);
                        }
                        setResultInfo(iPluginArgumentsAccessor, 1002);
                        return null;
                    } else if (IPUAiMasterWatermarkEditor.isOnlyFrameWatermark(jSONObject) || IPUAiMasterWatermarkEditor.isFrameAndOverlayWatermark(jSONObject)) {
                        RectF rectF = (RectF) hashMap2.get(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT);
                        if (rectF == null || rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                            setResultInfo(iPluginArgumentsAccessor, 1002);
                        } else {
                            RectF resetDisplayRectIfNeed = resetDisplayRectIfNeed(iPluginArgumentsAccessor, new Size(iArr2[0], iArr3[0]), rectF);
                            return new Size((int) resetDisplayRectIfNeed.width(), (int) resetDisplayRectIfNeed.height());
                        }
                    }
                }
                return null;
            }
        }
    }

    private static Size calcPrimaryBitmapSizeTradition(@NonNull Context context, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        WatermarkPattern watermarkPattern;
        int i;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return null;
        }
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PARAMS_INFO, null);
        if (hashMap == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return null;
        }
        WatermarkPattern watermarkPattern2 = WatermarkPattern.PATTERN_NORMAL;
        String str2 = (String) hashMap.get(Const.KEY_WATERMARK_PATTERN);
        if (str2 != null) {
            watermarkPattern = WatermarkPattern.valueOf(str2);
        } else {
            watermarkPattern = watermarkPattern2;
        }
        RectF rectF = (RectF) hashMap.get(Const.KEY_WATERMARK_DISPLAY_RECT);
        Integer num = (Integer) hashMap.get(Const.KEY_WATERMARK_ROTATION);
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int i2 = (i + 360) % 360;
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (iArr == null || iArr2 == null || rectF == null) {
            return null;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_NO_WATERMARK || watermarkPattern == watermarkPattern2 || watermarkPattern == WatermarkPattern.PATTERN_PRIVACY) {
            return new Size(iArr[0], iArr2[0]);
        }
        if (str.equals(Const.CMD_WATERMARK_ADD)) {
            if (i2 == 0 || i2 == 180) {
                return new Size(iArr[0], (int) Math.ceil((double) (((float) iArr2[0]) + getWatermarkHeight(watermarkPattern, context, getWatermarkRealScale(watermarkPattern, (float) iArr[0], (float) iArr2[0])))));
            }
            return new Size((int) Math.ceil((double) (((float) iArr[0]) + getWatermarkHeight(watermarkPattern, context, getWatermarkRealScale(watermarkPattern, (float) iArr2[0], (float) iArr[0])))), iArr2[0]);
        } else if (!str.equals(Const.CMD_WATERMARK_REMOVE)) {
            return null;
        } else {
            RectF resetDisplayRectIfNeed = resetDisplayRectIfNeed(iPluginArgumentsAccessor, new Size(iArr[0], iArr2[0]), rectF);
            return generateNewBmpSizeByOrientation(i, resetDisplayRectIfNeed.width(), resetDisplayRectIfNeed.height(), iArr[0], iArr2[0], isFrameTypeWatermark(watermarkPattern));
        }
    }

    private static Rect calculateCropRect(int i, float f, int i2, int i3) {
        Rect rect = new Rect(0, 0, i2, i3);
        if (i == 90) {
            rect.left = rect.right - ((int) (((float) rect.height()) * f));
        } else if (i == 180) {
            rect.top = rect.bottom - ((int) (((float) rect.width()) / f));
        } else if (i != 270) {
            rect.bottom = (int) (((float) rect.width()) / f);
        } else {
            rect.right = (int) (((float) rect.height()) * f);
        }
        return rect;
    }

    private static Rect calculateCropRectAiMaster(RectF rectF, int i, int i2, int i3, int i4, int i5) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = (float) i2;
        float f4 = (float) i3;
        float f5 = f / f3;
        float f6 = (f3 - rectF.right) / f3;
        float f7 = f2 / f4;
        float f8 = (f4 - rectF.bottom) / f4;
        float f9 = (float) i4;
        float f10 = f5 * f9;
        float f11 = (float) i5;
        float f12 = f7 * f11;
        float f13 = (f11 - f12) - (f8 * f11);
        Rect rect = new Rect(0, 0, i4, i5);
        int i6 = (int) f10;
        rect.left = i6;
        int i7 = (int) f12;
        rect.top = i7;
        float f14 = (float) i6;
        rect.right = (int) (f14 + ((f9 - f10) - (f6 * f9)));
        rect.bottom = (int) (((float) i7) + f13);
        return rect;
    }

    private static Rect calculateExpandRect(int i, float f, int i2, int i3) {
        Rect rect = new Rect(0, 0, i2, i3);
        if (i == 90) {
            int i4 = (int) (((float) i3) * f);
            rect.left = i4 - i2;
            rect.right = i4;
        } else if (i == 180) {
            int i5 = (int) (((float) i2) / f);
            rect.top = i5 - i3;
            rect.bottom = i5;
        } else if (i != 270) {
            rect.top = 0;
            rect.bottom = (int) (((float) i2) / f);
        } else {
            rect.left = 0;
            rect.right = (int) (((float) i3) * f);
        }
        return rect;
    }

    private static RectF calculateExpandRectAiMaster(int[] iArr, int i, int i2, int i3, int i4) {
        int i5 = iArr[0];
        int i6 = iArr[1];
        float f = (float) i3;
        float f2 = (float) i4;
        int i7 = iArr[4];
        float f3 = ((float) i7) * (f / ((float) i));
        int i8 = iArr[5];
        float f4 = ((float) i8) * (f2 / ((float) i2));
        float f5 = (((float) i5) / ((float) i7)) * f3;
        float f6 = (((float) i6) / ((float) i8)) * f4;
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        rectF.left = f5;
        rectF.top = f6;
        rectF.right = f5 + f3;
        rectF.bottom = f6 + f4;
        return rectF;
    }

    public static RectF calculateFinalScaleRect(RectF rectF, Size size, Size size2, boolean z) {
        boolean z2;
        if (rectF == null || size == null || size2 == null) {
            return rectF;
        }
        float max = ((float) Math.max(size.getWidth(), size.getHeight())) / ((float) Math.max(size2.getWidth(), size2.getHeight()));
        if (!vgc.a(size.getWidth()) || !vgc.a(size.getHeight())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (((double) max) == 1.0d && z2) {
            return rectF;
        }
        float f = rectF.left / max;
        float f2 = rectF.top / max;
        float f3 = rectF.right / max;
        float f4 = rectF.bottom / max;
        if (z) {
            return new RectF(f, f2, f3, f4);
        }
        float alignedStrideUpToMultipleOf4 = (float) getAlignedStrideUpToMultipleOf4((int) f);
        float alignedStrideUpToMultipleOf42 = (float) getAlignedStrideUpToMultipleOf4((int) f2);
        float alignedStrideDownToMultipleOf4 = (float) getAlignedStrideDownToMultipleOf4((int) f3);
        float alignedStrideDownToMultipleOf42 = (float) getAlignedStrideDownToMultipleOf4((int) f4);
        if (isNeedCompensate(f - alignedStrideUpToMultipleOf4)) {
            alignedStrideUpToMultipleOf4 += 4.0f;
        }
        if (isNeedCompensate(f2 - alignedStrideUpToMultipleOf42)) {
            alignedStrideUpToMultipleOf42 += 4.0f;
        }
        if (isNeedCompensate(alignedStrideDownToMultipleOf4 - f3) && alignedStrideDownToMultipleOf4 > 4.0f) {
            alignedStrideDownToMultipleOf4 -= 4.0f;
        }
        if (alignedStrideDownToMultipleOf42 > 4.0f) {
            alignedStrideDownToMultipleOf42 -= 4.0f;
        }
        return new RectF(alignedStrideUpToMultipleOf4, alignedStrideUpToMultipleOf42, alignedStrideDownToMultipleOf4, alignedStrideDownToMultipleOf42);
    }

    private static Color calculateGainmapGama(UltraHdrInfo ultraHdrInfo) {
        int length = ultraHdrInfo.mRatioMin.length;
        float[] fArr = new float[length];
        int i = 0;
        while (true) {
            float[] fArr2 = ultraHdrInfo.mRatioMin;
            if (i >= fArr2.length) {
                break;
            }
            fArr[i] = (float) Math.log10((double) fArr2[i]);
            i++;
        }
        float[] fArr3 = new float[ultraHdrInfo.mRatioMax.length];
        int i2 = 0;
        while (true) {
            float[] fArr4 = ultraHdrInfo.mRatioMax;
            if (i2 >= fArr4.length) {
                break;
            }
            fArr3[i2] = (float) Math.log10((double) fArr4[i2]);
            i2++;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            float f = fArr[i3];
            float f2 = fArr3[i3] - f;
            if (Math.abs(f2) < 1.0E-6f) {
                arrayList.add(Float.valueOf(0.0f));
            } else {
                arrayList.add(Float.valueOf((0.0f - f) / f2));
            }
        }
        float[] fArr5 = new float[ultraHdrInfo.mGamma.length];
        int i4 = 0;
        while (true) {
            float[] fArr6 = ultraHdrInfo.mGamma;
            float f3 = 1.0f;
            if (i4 >= fArr6.length) {
                return Color.valueOf(fArr5[0], fArr5[1], fArr5[2], 1.0f);
            }
            float f4 = fArr6[i4];
            if (f4 != 0.0f) {
                f3 = f4;
            }
            fArr5[i4] = (float) Math.pow((double) ((Float) arrayList.get(i4)).floatValue(), 1.0d / ((double) f3));
            i4++;
        }
    }

    public static void calculateGalleryAddRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, int i, boolean z, boolean z2) {
        if (z) {
            calculateGalleryLHDRAddRect(iPluginArgumentsAccessor, sourceInfo, i, z2);
        } else {
            calculateGallerySDRAddRect(iPluginArgumentsAccessor, sourceInfo, i, z2);
        }
    }

    public static void calculateGalleryLHDRAddRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, int i, boolean z) {
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        new RectF();
        new RectF();
        if (z) {
            int i2 = (i + 360) % 360;
            if (i2 == 90) {
                int width = sourceInfo.getDstBitmap().getWidth() - sourceInfo.getSrcBitmap().getWidth();
                int width2 = sourceInfo.getDstGainBitmap().getWidth() - sourceInfo.getSrcGainBitmap().getWidth();
                rectF4 = new RectF((float) width, 0.0f, (float) sourceInfo.getDstBitmap().getWidth(), (float) sourceInfo.getDstBitmap().getHeight());
                rectF3 = new RectF((float) width2, 0.0f, (float) sourceInfo.getDstGainBitmap().getWidth(), (float) sourceInfo.getDstGainBitmap().getHeight());
            } else if (i2 != 180) {
                rectF2 = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
                rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
            } else {
                int height = sourceInfo.getDstBitmap().getHeight() - sourceInfo.getSrcBitmap().getHeight();
                int height2 = sourceInfo.getDstGainBitmap().getHeight() - sourceInfo.getSrcGainBitmap().getHeight();
                rectF4 = new RectF(0.0f, (float) height, (float) sourceInfo.getDstBitmap().getWidth(), (float) sourceInfo.getDstBitmap().getHeight());
                rectF3 = new RectF(0.0f, (float) height2, (float) sourceInfo.getDstGainBitmap().getWidth(), (float) sourceInfo.getDstGainBitmap().getHeight());
            }
            rectF = rectF3;
            rectF2 = rectF4;
        } else {
            rectF2 = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
            rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_PRIMARY_RECT, rectF2);
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_GAIN_RECT, rectF);
    }

    public static void calculateGallerySDRAddRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, int i, boolean z) {
        RectF rectF;
        RectF rectF2;
        new RectF();
        if (z) {
            int i2 = (i + 360) % 360;
            if (i2 == 90) {
                rectF2 = new RectF((float) (sourceInfo.getDstBitmap().getWidth() - sourceInfo.getSrcBitmap().getWidth()), 0.0f, (float) sourceInfo.getDstBitmap().getWidth(), (float) sourceInfo.getDstBitmap().getHeight());
            } else if (i2 != 180) {
                rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
            } else {
                rectF2 = new RectF(0.0f, (float) (sourceInfo.getDstBitmap().getHeight() - sourceInfo.getSrcBitmap().getHeight()), (float) sourceInfo.getDstBitmap().getWidth(), (float) sourceInfo.getDstBitmap().getHeight());
            }
            rectF = rectF2;
        } else {
            rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_PRIMARY_RECT, rectF);
    }

    public static void calculateHDRRemoveRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, int i, boolean z) {
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        new RectF();
        new RectF();
        if (z) {
            int i2 = (i + 360) % 360;
            if (i2 == 90) {
                int width = sourceInfo.getSrcBitmap().getWidth() - sourceInfo.getDstBitmap().getWidth();
                int width2 = sourceInfo.getSrcGainBitmap().getWidth() - sourceInfo.getDstGainBitmap().getWidth();
                rectF4 = new RectF((float) width, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
                rectF3 = new RectF((float) width2, 0.0f, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
            } else if (i2 != 180) {
                rectF2 = new RectF(0.0f, 0.0f, (float) sourceInfo.getDstBitmap().getWidth(), (float) sourceInfo.getDstBitmap().getHeight());
                rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getDstGainBitmap().getWidth(), (float) sourceInfo.getDstGainBitmap().getHeight());
            } else {
                int height = sourceInfo.getSrcBitmap().getHeight() - sourceInfo.getDstBitmap().getHeight();
                int height2 = sourceInfo.getSrcGainBitmap().getHeight() - sourceInfo.getDstGainBitmap().getHeight();
                rectF4 = new RectF(0.0f, (float) height, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
                rectF3 = new RectF(0.0f, (float) height2, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
            }
            rectF = rectF3;
            rectF2 = rectF4;
        } else {
            rectF2 = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
            rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_PRIMARY_RECT, rectF2);
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_GAIN_RECT, rectF);
    }

    public static void calculateIPUAddRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, @NonNull RectF rectF, int i, boolean z, boolean z2) {
        float width = rectF.width();
        float height = rectF.height();
        if (z) {
            calculateIPULHDRAddRect(iPluginArgumentsAccessor, sourceInfo, i, width, height, z2);
        } else {
            calculateIPUSDRAddRect(iPluginArgumentsAccessor, sourceInfo, i, width, height, z2);
        }
    }

    public static void calculateIPULHDRAddRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, int i, float f, float f2, boolean z) {
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        new RectF();
        new RectF();
        if (z) {
            int i2 = (i + 360) % 360;
            int width = sourceInfo.getDstBitmap().getWidth();
            float height = (float) sourceInfo.getDstBitmap().getHeight();
            float f3 = z ? 1.0f : 0.0f;
            float ceil = ((float) Math.ceil((double) ((f2 * height) / f))) + f3;
            float f4 = (float) width;
            float ceil2 = ((float) Math.ceil((double) ((f2 * f4) / f))) + f3;
            int i3 = (int) (f4 - ceil);
            int i4 = (int) (height - ceil2);
            if (i2 == 90) {
                rectF2 = new RectF((float) ((int) ceil), 0.0f, f4, height);
                rectF3 = new RectF((float) (sourceInfo.getDstGainBitmap().getWidth() - sourceInfo.getSrcGainBitmap().getWidth()), 0.0f, (float) sourceInfo.getDstGainBitmap().getWidth(), (float) sourceInfo.getDstGainBitmap().getHeight());
            } else if (i2 == 180) {
                rectF2 = new RectF(0.0f, (float) ((int) ceil2), f4, height);
                rectF3 = new RectF(0.0f, (float) (sourceInfo.getDstGainBitmap().getHeight() - sourceInfo.getSrcGainBitmap().getHeight()), (float) sourceInfo.getDstGainBitmap().getWidth(), (float) sourceInfo.getDstGainBitmap().getHeight());
            } else if (i2 != 270) {
                rectF2 = new RectF(0.0f, 0.0f, f4, (float) i4);
                rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
            } else {
                rectF2 = new RectF(0.0f, 0.0f, (float) i3, height);
                rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
            }
            rectF = rectF3;
        } else {
            rectF2 = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
            rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcGainBitmap().getWidth(), (float) sourceInfo.getSrcGainBitmap().getHeight());
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_PRIMARY_RECT, rectF2);
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_GAIN_RECT, rectF);
    }

    public static void calculateIPUSDRAddRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, int i, float f, float f2, boolean z) {
        RectF rectF;
        RectF rectF2;
        new RectF();
        if (z) {
            int i2 = (i + 360) % 360;
            int width = sourceInfo.getDstBitmap().getWidth();
            float height = (float) sourceInfo.getDstBitmap().getHeight();
            float f3 = z ? 1.0f : 0.0f;
            float ceil = ((float) Math.ceil((double) ((f2 * height) / f))) + f3;
            float f4 = (float) width;
            float ceil2 = ((float) Math.ceil((double) ((f2 * f4) / f))) + f3;
            int i3 = (int) (f4 - ceil);
            int i4 = (int) (height - ceil2);
            if (i2 == 90) {
                rectF2 = new RectF((float) ((int) ceil), 0.0f, f4, height);
            } else if (i2 == 180) {
                rectF2 = new RectF(0.0f, (float) ((int) ceil2), f4, height);
            } else if (i2 != 270) {
                rectF = new RectF(0.0f, 0.0f, f4, (float) i4);
                iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_PRIMARY_RECT, rectF);
            } else {
                rectF2 = new RectF(0.0f, 0.0f, (float) i3, height);
            }
        } else {
            rectF2 = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
        }
        rectF = rectF2;
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_PRIMARY_RECT, rectF);
    }

    public static RectF calculateRectAccordingRotation(int i, int i2, RectF rectF, int i3) {
        RectF rectF2 = new RectF();
        if (i3 == 90) {
            float f = ((float) i) - rectF.bottom;
            float f2 = rectF.left;
            rectF2.set(f, f2, rectF.height() + f, rectF.width() + f2);
        } else if (i3 == 180) {
            float f3 = ((float) i) - rectF.right;
            float f4 = ((float) i2) - rectF.bottom;
            rectF2.set(f3, f4, rectF.width() + f3, rectF.height() + f4);
        } else if (i3 != 270) {
            rectF2.set(rectF);
        } else {
            float height = rectF.bottom - rectF.height();
            float f5 = ((float) i2) - rectF.right;
            rectF2.set(height, f5, rectF.height() + height, rectF.width() + f5);
        }
        return rectF2;
    }

    public static void calculateSDRRemoveRect(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, int i, boolean z) {
        RectF rectF;
        RectF rectF2;
        new RectF();
        if (z) {
            int i2 = (i + 360) % 360;
            if (i2 == 90) {
                rectF2 = new RectF((float) (sourceInfo.getSrcBitmap().getWidth() - sourceInfo.getDstBitmap().getWidth()), 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
            } else if (i2 != 180) {
                rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getDstBitmap().getWidth(), (float) sourceInfo.getDstBitmap().getHeight());
            } else {
                rectF2 = new RectF(0.0f, (float) (sourceInfo.getSrcBitmap().getHeight() - sourceInfo.getDstBitmap().getHeight()), (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
            }
            rectF = rectF2;
        } else {
            rectF = new RectF(0.0f, 0.0f, (float) sourceInfo.getSrcBitmap().getWidth(), (float) sourceInfo.getSrcBitmap().getHeight());
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_PRIMARY_RECT, rectF);
    }

    public static SourceInfo checkAndGetSourceFromPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) || checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor)) {
            return null;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            return null;
        }
        int sum = Arrays.stream(iArr).sum();
        int[][] iArr2 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkInputSourceMapIndexError(iArr2, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int i = iArr2[0][0];
        if (checkInputSourceMapPackageError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null), iPluginArgumentsAccessor, sum, i)) {
            return null;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (checkInputSourceMapError(objArr, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr3, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr4, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int i2 = iArr3[i];
        int i3 = iArr4[i];
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1)).intValue();
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkOutputSourceMapIndexError(iArr5, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        int i4 = iArr5[0];
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, intValue) || checkOutputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, intValue) || checkOutputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, intValue) || checkSourceSizeError(i2, i3, iPluginArgumentsAccessor)) {
            return null;
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        SourceInfo sourceInfo = new SourceInfo();
        Bitmap bitmap = (Bitmap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_CAPTURE, null);
        if (z) {
            int i5 = iArr2[0][1];
            int i6 = iArr5[1];
            sourceInfo.setSrcBitmap((Bitmap) objArr[i]);
            sourceInfo.setSrcGainBitmap((Bitmap) objArr[i5]);
            sourceInfo.setDstBitmap((Bitmap) objArr2[i4]);
            sourceInfo.setDstGainBitmap((Bitmap) objArr2[i6]);
            sourceInfo.setCaptureBitmap(bitmap);
        } else {
            sourceInfo.setSrcBitmap((Bitmap) objArr[i]);
            sourceInfo.setDstBitmap((Bitmap) objArr2[i4]);
            sourceInfo.setCaptureBitmap(bitmap);
        }
        if (checkSourceError(iPluginArgumentsAccessor, sourceInfo, z)) {
            return null;
        }
        return sourceInfo;
    }

    public static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str) && Const.WATERMARK_CMD_LIST.contains(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    public static boolean checkDisplayRectFError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull RectF rectF, @NonNull SourceInfo sourceInfo, int i) {
        if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            setResultInfo(iPluginArgumentsAccessor, 1001);
            return true;
        }
        int i2 = (i + 360) % 360;
        if (i2 == 90 || i2 == 270) {
            if (rectF.width() + rectF.left <= ((float) sourceInfo.getSrcBitmap().getHeight())) {
                if (rectF.height() + rectF.top <= ((float) sourceInfo.getSrcBitmap().getWidth())) {
                    return false;
                }
            }
            setResultInfo(iPluginArgumentsAccessor, 1001);
            return true;
        }
        if (rectF.width() + rectF.left <= ((float) sourceInfo.getSrcBitmap().getWidth())) {
            if (rectF.height() + rectF.top <= ((float) sourceInfo.getSrcBitmap().getHeight())) {
                return false;
            }
        }
        setResultInfo(iPluginArgumentsAccessor, 1001);
        return true;
    }

    public static String checkDynamicRangeScheme(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if ((!strArr[0].equals("sdr") || !strArr2[0].equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) && strArr[0].equals(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR)) {
            if (strArr2[0].equals(IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR)) {
                return IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR;
            }
            if (strArr2[0].equals(IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR)) {
                return IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR;
            }
        }
        return IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE;
    }

    private static boolean checkInputSourceHDRInfoError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
        if (!checkIsInputHDR(iPluginArgumentsAccessor) || hashMap != null) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceMapCntError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && (Arrays.stream(iArr).sum() == 1 || Arrays.stream(iArr).sum() == 2)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && iArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceMapIndexError(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return true;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceMapPackageError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return true;
        } else if ("bitmap".equals(strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return true;
        }
    }

    private static boolean checkInputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceRoadCntError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_COMBINE.equals(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    public static boolean checkIsInputHDR(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        return strArr[0].equals(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR);
    }

    private static boolean checkOutputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkOutputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkOutputSourceMapIndexError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkOutputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    private static boolean checkSourceError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo, boolean z) {
        if (sourceInfo == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return true;
        } else if (z && (sourceInfo.getSrcGainBitmap() == null || sourceInfo.getDstGainBitmap() == null)) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return true;
        } else if (sourceInfo.getSrcBitmap() != null && sourceInfo.getDstBitmap() != null) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return true;
        }
    }

    private static boolean checkSourceSizeError(int i, int i2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1002);
        return true;
    }

    public static Bitmap createBitmapSafe(Bitmap bitmap, int i, int i2, int i3, int i4) {
        if (bitmap.isRecycled() || bitmap.getHeight() < 0 || bitmap.getWidth() < 0) {
            cj0.f(TAG, "createBitmapSafe dstBitmap is recycled or width or height < 0", null);
            return null;
        } else if (i + i3 > bitmap.getWidth() || i2 + i4 > bitmap.getHeight()) {
            cj0.f(TAG, yge.a(bl2.a("createBitmapSafe (left + width) or (top + height) beyond bitmap size, left = ", i, ", top = ", i2, ", width = "), i3, ", height = ", i4), null);
            return null;
        } else if (i >= 0 && i2 >= 0 && i3 > 0 && i4 > 0) {
            return ConcurrentBitmapUtil.createBitmap(bitmap, i, i2, i3, i4);
        } else {
            cj0.f(TAG, yge.a(bl2.a("createBitmapSafe left or top < 0 or width or height <= 0, left = ", i, ", top = ", i2, ", width = "), i3, ", height = ", i4), null);
            return null;
        }
    }

    public static Size generateNewBmpSizeByOrientation(int i, float f, float f2, int i2, int i3, boolean z) {
        float f3 = (float) i3;
        float f4 = z ? 1.0f : 0.0f;
        float f5 = (float) i2;
        int ceil = (int) (f5 - (((float) Math.ceil((double) ((f2 * f3) / f))) + f4));
        int ceil2 = (int) (f3 - (((float) Math.ceil((double) ((f2 * f5) / f))) + f4));
        if (i != 0) {
            if (i != 90) {
                if (i != 180) {
                    if (i != 270) {
                        return new Size(i2, i3);
                    }
                }
            }
            return new Size(ceil, i3);
        }
        return new Size(i2, ceil2);
    }

    public static int getAlignedStrideDownToMultipleOf4(int i) {
        return (i >> 2) << 2;
    }

    public static int getAlignedStrideUpTo4(int i) {
        int i2 = ((i + 3) >> 2) << 2;
        int i3 = (i >> 2) << 2;
        if (Math.abs(i3 - i) >= Math.abs(i2 - i)) {
            return i2;
        }
        return i3;
    }

    public static int getAlignedStrideUpToMultipleOf4(int i) {
        return ((i + 3) >> 2) << 2;
    }

    public static boolean getArgFromPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getArgFromPipelineDuringGetInputInfo] check command error", null);
            return false;
        } else if (checkInputSourceRoadDynamicRangeEditSchemeError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null), iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getArgFromPipelineDuringGetInputInfo] check input source road dynamic range edit scheme error", null);
            return false;
        } else if (checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getArgFromPipelineDuringGetInputInfo] check input source road cnt error", null);
            return false;
        } else if (checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getArgFromPipelineDuringGetInputInfo] check input source road dynamic range error", null);
            return false;
        } else if (checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getArgFromPipelineDuringGetInputInfo] check input source road dynamic range scheme error", null);
            return false;
        } else if (checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getArgFromPipelineDuringGetInputInfo] check input source road dynamic range scheme args error", null);
            return false;
        } else if (!checkInputSourceMapFormatError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null), iPluginArgumentsAccessor)) {
            return true;
        } else {
            cj0.f(TAG, "[getArgFromPipelineDuringGetInputInfo] check input source map format error", null);
            return false;
        }
    }

    public static boolean getArgFromPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        int sum = Arrays.stream(iArr).sum();
        if (checkInputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, sum)) {
            return false;
        }
        return !checkInputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, sum);
    }

    public static Size getBitmapSize(Bitmap bitmap) {
        if (bitmap != null) {
            return new Size(bitmap.getWidth(), bitmap.getHeight());
        }
        return null;
    }

    public static String getErrorMessage(int i) {
        if (i == 0) {
            return "success";
        }
        if (i == 1001) {
            return "error unknown";
        }
        if (i != 1002) {
            return onb.a("Excepted error (code: ", i, ")");
        }
        return "invalid param";
    }

    public static float getWatermarkHeight(@NonNull WatermarkPattern watermarkPattern, @NonNull Context context, float f) {
        float f2;
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[watermarkPattern.ordinal()];
        if (i == 1 || i == 2) {
            f2 = context.getResources().getFloat(R.dimen.graphiceditorability_hassel_watermark_height);
        } else if (i != 3 && i != 4 && i != 5) {
            return 0.0f;
        } else {
            f2 = context.getResources().getDimension(R.dimen.graphiceditorability_lonely_planet_water_mark_height);
        }
        return f2 * f;
    }

    public static float getWatermarkRealScale(@NonNull WatermarkPattern watermarkPattern, float f, float f2) {
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[watermarkPattern.ordinal()];
        if (i == 1 || i == 2) {
            if (f2 >= f) {
                return (f / 1080.0f) * 0.6f * 3.0f;
            }
            return (f2 / 1080.0f) * 0.6f * 3.0f;
        } else if (i == 3 || i == 4 || i == 5) {
            return Math.min(f, f2) / 656.0f;
        } else {
            return 0.0f;
        }
    }

    public static boolean isAiMasterPattern(@NonNull WatermarkPattern watermarkPattern) {
        if (watermarkPattern == WatermarkPattern.PATTERN_AI_MASTER) {
            return true;
        }
        return false;
    }

    public static boolean isFloatWatermark(@NonNull WatermarkPattern watermarkPattern) {
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[watermarkPattern.ordinal()];
        if (i == 6 || i == 8) {
            return true;
        }
        return false;
    }

    public static boolean isFrameTypeWatermark(@NonNull WatermarkPattern watermarkPattern) {
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[watermarkPattern.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
            return true;
        }
        return false;
    }

    public static boolean isIPUWatermark(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, boolean z2, boolean z3, @NonNull PhoneInfo phoneInfo) {
        WatermarkPattern watermarkPattern;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        if (!((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null)).equals(Const.CMD_WATERMARK_ADD)) {
            return false;
        }
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PARAMS_INFO, null);
        if (hashMap == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return false;
        }
        WatermarkPattern watermarkPattern2 = WatermarkPattern.PATTERN_NORMAL;
        String str = (String) hashMap.get(Const.KEY_WATERMARK_PATTERN);
        if (str != null) {
            watermarkPattern = WatermarkPattern.valueOf(str);
        } else {
            watermarkPattern = watermarkPattern2;
        }
        Boolean bool = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_GRAY_IMAGE);
        if (bool != null) {
            z4 = bool.booleanValue();
        } else {
            z4 = false;
        }
        HashMap hashMap2 = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_DEVICE_INFO, null);
        if (hashMap2 == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return false;
        }
        Boolean bool2 = (Boolean) hashMap2.get(Const.KEY_WATERMARK_IS_HASSEL_DEVICE);
        if (bool2 != null) {
            z5 = bool2.booleanValue();
        } else {
            z5 = false;
        }
        if ((!z || !z3) && !z2) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!isPatternSupportIPU(watermarkPattern) || z4) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (watermarkPattern != watermarkPattern2 || z5 || !phoneInfo.isFirstAPILevelBeforeU()) {
            z8 = false;
        } else {
            z8 = true;
        }
        if (!z6 || !z7 || z8) {
            return false;
        }
        return true;
    }

    private static boolean isNeedCompensate(float f) {
        if (f > 0.0f || (f < 0.0f && Math.abs(f) < 1.0f)) {
            return true;
        }
        return false;
    }

    public static boolean isPatternSupportIPU(@NonNull WatermarkPattern watermarkPattern) {
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[watermarkPattern.ordinal()];
        if (i == 1 || i == 3 || i == 4 || i == 5 || i == 6 || i == 7) {
            return true;
        }
        return false;
    }

    public static boolean isSupportAiMasterWatermark(Context context) {
        return IPUClient.b(context, IPUClient.IPUFeature.AI_MASTER_WATERMARK);
    }

    private static void processHdrGainMap(SourceInfo sourceInfo, UltraHdrInfo ultraHdrInfo, Canvas canvas, RectF rectF) {
        sourceInfo.getDstGainBitmap().eraseColor(calculateGainmapGama(ultraHdrInfo).toArgb());
        canvas.drawBitmap(sourceInfo.getSrcGainBitmap(), rectF.left, rectF.top, (Paint) null);
        canvas.drawBitmap(sourceInfo.getDstGainBitmap(), 0.0f, 0.0f, (Paint) null);
    }

    public static Bitmap removeGainWatermark(int i, @NonNull SourceInfo sourceInfo, WatermarkPattern watermarkPattern) {
        if (!isFrameTypeWatermark(watermarkPattern)) {
            return sourceInfo.getSrcGainBitmap();
        }
        return BitmapUtil.e(sourceInfo.getSrcGainBitmap(), calculateCropRect(i, ((float) sourceInfo.getDstBitmap().getWidth()) / ((float) sourceInfo.getDstBitmap().getHeight()), sourceInfo.getSrcGainBitmap().getWidth(), sourceInfo.getSrcGainBitmap().getHeight()));
    }

    public static Bitmap removeGainWatermarkAiMaster(RectF rectF, int i, @NonNull SourceInfo sourceInfo) {
        return BitmapUtil.e(sourceInfo.getSrcGainBitmap(), calculateCropRectAiMaster(rectF, i, sourceInfo.getSrcBitmap().getWidth(), sourceInfo.getSrcBitmap().getHeight(), sourceInfo.getSrcGainBitmap().getWidth(), sourceInfo.getSrcGainBitmap().getHeight()));
    }

    private static RectF resetDisplayRectIfNeed(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, Size size, RectF rectF) {
        if (((Boolean) iPluginArgumentsAccessor.getArg(Const.KEY_HAS_SCALE_RECT_AND_CAPTURE, Boolean.TRUE)).booleanValue()) {
            return rectF;
        }
        return calculateFinalScaleRect(rectF, (Size) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PHOTO_SIZE, null), size, false);
    }

    public static void setArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        String str = TAG;
        cj0.c(str, "[setArgToPipelineDuringGetInputInfo] current input source road dynamic range is HDR: " + z);
        if (z) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{2});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0, 1}});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap", "bitmap"});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN});
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
    }

    public static boolean setArgToPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, @NonNull Size size, @Nullable Size size2) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr[0]);
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (checkInputSourceRoadDynamicRangeSchemeError(strArr2, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr2[0]);
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (checkInputSourceRoadDynamicRangeSchemeArgsError(strArr3, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr3[0]);
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (checkInputSourceMapFormatError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        if (z) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 2);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0, 1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap", "bitmap"});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN});
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr2, iPluginArgumentsAccessor)) {
            return false;
        }
        int sum = Arrays.stream(iArr2).sum();
        if (checkInputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, sum) || checkInputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, sum)) {
            return false;
        }
        if (!z) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{size.getWidth()});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{size.getHeight()});
        } else if (size2 == null) {
            setResultInfo(iPluginArgumentsAccessor, 1002);
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{size.getWidth(), size2.getWidth()});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{size.getHeight(), size2.getHeight()});
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    public static void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, getErrorMessage(i));
    }

    private static boolean shouldProcessHdrGainMap(SourceInfo sourceInfo, UltraHdrInfo ultraHdrInfo) {
        if (sourceInfo.getSrcGainBitmap() == null || sourceInfo.getSrcGainBitmap().getConfig() != Bitmap.Config.ARGB_8888 || !g01.a() || ultraHdrInfo == null) {
            return false;
        }
        return true;
    }

    public static Bitmap strideAlignedUp(Bitmap bitmap) {
        boolean z;
        if (bitmap == null) {
            cj0.m(TAG, "[strideAlignedUp]: bitmap is null.", null);
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (!vgc.a(width) || !vgc.a(height)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            width = getAlignedStrideUpToMultipleOf4(bitmap.getWidth());
            height = getAlignedStrideUpToMultipleOf4(bitmap.getHeight());
        }
        if (width > bitmap.getWidth() || height > bitmap.getHeight()) {
            return Bitmap.createScaledBitmap(bitmap, width, height, true);
        }
        return bitmap;
    }
}
