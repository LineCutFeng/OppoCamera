package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.oplus.aiunit.vision.be7;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.con;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.eja;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.iyn;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.watermark.result.WatermarkProcessResult;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.ShootingInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkCustomInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPosition;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkTextSize;
import java.util.Objects;

/* loaded from: classes4.dex */
public abstract class BaseIPUWatermarkEditor implements IGraphicWatermarkEditor {
    private static final int ALIGNED_STRIDE_MULTIPLE_FOUR = 4;
    private static final int MAX_BUFFER_SIZE = 192000000;
    private static final float MODE_SAVE_PHOTO_SCALE = 1.0f;
    private static final long NS_TO_S = 1000000000;
    protected static final String TAG = e93.d("IPUWatermarkEditor");
    private static final int WATERMARK_DIRECTION_OVERLAY = 4;
    protected Context mContext;
    protected PhoneInfo mPhoneInfo;
    private eja mWatermarkClient;

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config;
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition;
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize;

        static {
            int[] iArr = new int[WatermarkTextSize.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize = iArr;
            try {
                iArr[WatermarkTextSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[WatermarkTextSize.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[WatermarkTextSize.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[WatermarkPosition.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition = iArr2;
            try {
                iArr2[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[Bitmap.Config.values().length];
            $SwitchMap$android$graphics$Bitmap$Config = iArr3;
            try {
                iArr3[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGBA_1010102.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public BaseIPUWatermarkEditor(@NonNull Context context, @NonNull PhoneInfo phoneInfo) {
        this.mContext = context;
        this.mPhoneInfo = phoneInfo;
    }

    private int getBytesPerPixel(Bitmap.Config config) {
        int i = AnonymousClass1.$SwitchMap$android$graphics$Bitmap$Config[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 4;
            }
        }
        return i2;
    }

    private ProcessConfig getProcessConfig() {
        ProcessConfig processConfig = new ProcessConfig();
        processConfig.f15984a = 1.0f;
        processConfig.b = ProcessConfig.Format.BITMAP;
        processConfig.c = ProcessConfig.RenderMode.SAVE;
        return processConfig;
    }

    private boolean isShotOnOneplusDevice(WatermarkContent watermarkContent) {
        String str;
        if (watermarkContent != null) {
            str = watermarkContent.getMake();
        } else {
            str = Build.BRAND;
        }
        return str.toLowerCase().contains(this.mContext.getResources().getString(R.string.common_oneplus_brand_exp).toLowerCase());
    }

    private String toNano(String str) {
        double d;
        try {
            d = Double.parseDouble(str);
        } catch (NumberFormatException e) {
            String str2 = TAG;
            cj0.f(str2, "[toNano]: " + e.getMessage(), null);
            d = 0.0d;
        }
        return String.valueOf(d * 1.0E9d);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01bf, code lost:
        if (r1 != null) goto L_0x01ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01eb, code lost:
        if (r1 == null) goto L_0x01f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01ed, code lost:
        ((com.oplus.ocs.camera.ipuapi.process.a) r1).f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01f2, code lost:
        return r0;
     */
    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IGraphicWatermarkEditor
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult addWatermark(@androidx.annotation.NonNull android.graphics.Bitmap r19, @androidx.annotation.NonNull com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo r20) {
        /*
        // Method dump skipped, instructions count: 509
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor.addWatermark(android.graphics.Bitmap, com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo):com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult");
    }

    /* JADX INFO: finally extract failed */
    public Pair<RectF, Bitmap> captureOverlayWatermarkTransBitmapAndRect(Bitmap bitmap, WatermarkProcessResult watermarkProcessResult) {
        if (((long) bitmap.getWidth()) * ((long) bitmap.getHeight()) * ((long) getBytesPerPixel(bitmap.getConfig())) < 192000000 || !bitmap.isMutable()) {
            bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        } else {
            cj0.c(TAG, "[captureOverlayWatermarkTransBitmapAndRect] reuse srcBitmap");
        }
        Canvas canvas = new Canvas(bitmap);
        RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        canvas.save();
        try {
            canvas.clipRect(rectF);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.restore();
            RectF rectF2 = new RectF((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderXList()[4], (((float) bitmap.getHeight()) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderYList()[4])) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBitmapList()[4].getHeight()), ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderXList()[4]) + ((float) watermarkProcessResult.getWatermarkBitmapHold().getBitmapList()[4].getWidth()), ((float) bitmap.getHeight()) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderYList()[4]));
            canvas.save();
            try {
                canvas.drawBitmap(watermarkProcessResult.getWatermarkBitmapHold().getBitmapList()[4], (Rect) null, rectF2, (Paint) null);
                canvas.restore();
                return new Pair<>(rectF2, bitmap);
            } catch (Throwable th) {
                canvas.restore();
                throw th;
            }
        } catch (Throwable th2) {
            canvas.restore();
            throw th2;
        }
    }

    public RectF captureSrcPictureDisplayRect(WatermarkProcessResult watermarkProcessResult) {
        WatermarkYuvInfo yuvInfo = watermarkProcessResult.getWatermarkBitmapHold().getYuvInfo();
        RectF rectF = new RectF((float) watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartX(), (float) watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartY(), (float) (yuvInfo.mPictureSize.getWidth() + watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartX()), (float) (yuvInfo.mPictureSize.getHeight() + watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartY()));
        int width = watermarkProcessResult.getResultBitmap().getWidth();
        int height = watermarkProcessResult.getResultBitmap().getHeight();
        String str = TAG;
        cj0.c(str, "[captureSrcPictureDisplayRect] ipuResultImageWidth:" + width + ",ipuResultImageHeight:" + height);
        StringBuilder sb = new StringBuilder("[captureSrcPictureDisplayRect] ipuImageDisplayRectF:");
        sb.append(rectF);
        cj0.c(str, sb.toString());
        return rectF;
    }

    public abstract eja<?, ?, ?> createWatermarkClient();

    public iyn.b getCaptureInfo(@NonNull WatermarkInfo watermarkInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        ShootingInfo shootingInfo;
        int i;
        WatermarkContent content = watermarkInfo.getContent();
        if (content == null || (shootingInfo = content.getShootingInfo()) == null) {
            str = "";
            str4 = str;
            str3 = str4;
            str2 = str3;
        } else {
            str4 = shootingInfo.getIsoSpeedRatings();
            str = toNano(shootingInfo.getExposureTime());
            str3 = shootingInfo.getAperture();
            str2 = be7.a(shootingInfo.getFocalLengthIn35MM());
            if (iyl.a(str2)) {
                str2 = be7.a(shootingInfo.getFocalLength());
            } else {
                try {
                    i = Integer.parseInt(str2);
                } catch (NumberFormatException unused) {
                    cj0.m(be7.f2328a, "[parseIntSafely]: parse int error", null);
                    i = 0;
                }
                if (i == 0) {
                    str2 = be7.a(shootingInfo.getFocalLength());
                }
            }
        }
        if ("".equals(str4)) {
            str4 = "null";
        }
        if ("".equals(str)) {
            str = "0";
        }
        if ("".equals(str3)) {
            str3 = "0";
        }
        if ("".equals(str2)) {
            str2 = "null";
        }
        return new iyn.b(str4, str, str3, str2);
    }

    public String getPhotoDevice(WatermarkContent watermarkContent, boolean z) {
        if (isShotOnOneplusDevice(watermarkContent) && z) {
            return this.mContext.getResources().getString(R.string.graphiceditorability_watermark_device_oneplus);
        }
        if (watermarkContent == null || watermarkContent.getDeviceName() == null) {
            return "";
        }
        return watermarkContent.getDeviceName();
    }

    public iyn.c getUserConfig(@NonNull WatermarkInfo watermarkInfo) {
        boolean z;
        boolean z2;
        String str;
        con con;
        iyn.c cVar = new iyn.c();
        WatermarkParams params = watermarkInfo.getParams();
        WatermarkContent content = watermarkInfo.getContent();
        WatermarkCustomInfo customInfo = watermarkInfo.getCustomInfo();
        boolean z3 = false;
        if (params == null || !params.getShowDevice()) {
            z = false;
        } else {
            z = true;
        }
        cVar.f5688a = z;
        if (params == null || !params.getShowLocation()) {
            z2 = false;
        } else {
            z2 = true;
        }
        cVar.c = z2;
        if (params != null && params.getShowTime()) {
            z3 = true;
        }
        cVar.b = z3;
        String str2 = "";
        if (content != null) {
            str = content.getTime();
        } else {
            str = str2;
        }
        cVar.d = str;
        if (customInfo != null) {
            str2 = customInfo.getInfo();
        }
        cVar.f = str2;
        int[] iArr = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition;
        Objects.requireNonNull(params);
        int i = iArr[params.getPosition().ordinal()];
        if (i == 1) {
            cVar.h = "upper_left_corner";
        } else if (i == 2) {
            cVar.h = "bottom_left_corner";
        } else if (i == 3) {
            cVar.h = "center";
        } else if (i == 4) {
            cVar.h = "upper_right_corner";
        } else if (i != 5) {
            cVar.h = "bottom_center";
        } else {
            cVar.h = "bottom_right_corner";
        }
        if (content != null) {
            con = content.getCameraAddress();
        } else {
            con = null;
        }
        cVar.e = con;
        int i2 = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
        if (i2 == 1) {
            cVar.g = "Small";
        } else if (i2 != 2) {
            cVar.g = "Medium";
        } else {
            cVar.g = "Large";
        }
        return cVar;
    }

    public abstract iyn getWatermarkProcessParameter(WatermarkInfo watermarkInfo, Bitmap bitmap);

    public abstract WatermarkEditResult postProcessIpuAddWatermarkResult(WatermarkInfo watermarkInfo, Bitmap bitmap, WatermarkProcessResult watermarkProcessResult, int i);

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IGraphicWatermarkEditor
    @NonNull
    public WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2) {
        return null;
    }
}
