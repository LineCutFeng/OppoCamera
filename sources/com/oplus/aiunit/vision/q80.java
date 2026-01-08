package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.util.Pair;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.ocs.camera.ipuapi.process.watermark.result.WatermarkProcessResult;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiMasterIPUWatermarkEditor.kt */
/* loaded from: classes9.dex */
public final class q80 implements kba {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8846a;
    public com.oplus.ocs.camera.ipuapi.process.a b;

    /* compiled from: AiMasterIPUWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8847a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[WatermarkPosition.values().length];
            try {
                iArr[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPosition.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPosition.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f8847a = iArr;
            int[] iArr2 = new int[WatermarkTextSize.values().length];
            try {
                iArr2[WatermarkTextSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[WatermarkTextSize.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[WatermarkTextSize.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    public q80(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8846a = context;
    }

    /* JADX INFO: finally extract failed */
    public static Pair a(Bitmap bitmap, WatermarkProcessResult watermarkProcessResult) {
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(copy);
        RectF rectF = new RectF(0.0f, 0.0f, (float) copy.getWidth(), (float) copy.getHeight());
        canvas.save();
        try {
            canvas.clipRect(rectF);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.restore();
            RectF rectF2 = new RectF((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderXList()[4], (((float) copy.getHeight()) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderYList()[4])) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBitmapList()[4].getHeight()), ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderXList()[4]) + ((float) watermarkProcessResult.getWatermarkBitmapHold().getBitmapList()[4].getWidth()), ((float) copy.getHeight()) - ((float) watermarkProcessResult.getWatermarkBitmapHold().getBorderYList()[4]));
            canvas.save();
            try {
                canvas.drawBitmap(watermarkProcessResult.getWatermarkBitmapHold().getBitmapList()[4], (Rect) null, rectF2, (Paint) null);
                canvas.restore();
                return new Pair(rectF2, copy);
            } catch (Throwable th) {
                canvas.restore();
                throw th;
            }
        } catch (Throwable th2) {
            canvas.restore();
            throw th2;
        }
    }

    public static RectF c(WatermarkProcessResult watermarkProcessResult) {
        WatermarkYuvInfo yuvInfo = watermarkProcessResult.getWatermarkBitmapHold().getYuvInfo();
        return new RectF((float) watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartX(), (float) watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartY(), (float) (yuvInfo.mPictureSize.getWidth() + watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartX()), (float) (yuvInfo.mPictureSize.getHeight() + watermarkProcessResult.getWatermarkBitmapHold().getMakeupImageStartY()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.pqn e(com.oplus.aiunit.vision.jsn r17, android.graphics.Bitmap r18, com.oplus.ocs.camera.ipuapi.process.watermark.result.WatermarkProcessResult r19, int r20) {
        /*
        // Method dump skipped, instructions count: 370
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q80.e(com.oplus.aiunit.vision.jsn, android.graphics.Bitmap, com.oplus.ocs.camera.ipuapi.process.watermark.result.WatermarkProcessResult, int):com.oplus.aiunit.vision.pqn");
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x0181  */
    @Override // com.oplus.aiunit.vision.kba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pqn b(android.graphics.Bitmap r19, com.oplus.aiunit.vision.jsn r20) {
        /*
        // Method dump skipped, instructions count: 433
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q80.b(android.graphics.Bitmap, com.oplus.aiunit.vision.jsn):com.oplus.aiunit.vision.pqn");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005b, code lost:
        if (r12 != null) goto L_0x005f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01c1 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0198  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x019f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.iyn d(com.oplus.aiunit.vision.jsn r13) {
        /*
        // Method dump skipped, instructions count: 466
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q80.d(com.oplus.aiunit.vision.jsn):com.oplus.aiunit.vision.iyn");
    }
}
