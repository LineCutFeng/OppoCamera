package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.ocr.detector.OCRDetector;
import com.oplus.aiunit.vision.detector.ocr.OCRDetector;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.slot.ocr.OCROutputSlot;
import com.oplus.supertext.ostatic.DeviceType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrARFeature.kt */
/* loaded from: classes5.dex */
public class xsd extends m90<OCRDetector, FrameInputSlot, OCROutputSlot, xud, e32, Void> {
    public DeviceType g = DeviceType.GPU;
    public DeviceType h = DeviceType.CPU;
    public final int i = -1;

    /* compiled from: OcrARFeature.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12251a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            try {
                iArr[DeviceType.GPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f12251a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xsd(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.core.base.FrameDetector] */
    @Override // com.oplus.aiunit.vision.m90
    public final void a(OCRDetector oCRDetector) {
        int i;
        OCRDetector oCRDetector2 = oCRDetector;
        Intrinsics.checkNotNullParameter(oCRDetector2, "detector");
        int i2 = this.i;
        if (i2 == -1) {
            OCRDetector.OcrParameters.Builder builder = new OCRDetector.OcrParameters.Builder();
            DeviceType deviceType = this.g;
            int[] iArr = a.f12251a;
            int i3 = 0;
            if (iArr[deviceType.ordinal()] == 1) {
                i = 1;
            } else {
                i = 0;
            }
            builder.setPerformanceDetection(i);
            if (iArr[this.h.ordinal()] == 1) {
                i3 = 1;
            }
            builder.setPerformanceRecognition(i3);
            c0c.c("SuperTextStatic", "<OCRDetector parameters> detect type:" + this.g + ", recognition type:" + this.h);
            oCRDetector2.setParameters(builder.build());
            return;
        }
        OCRDetector.OcrNpuParameters.Builder builder2 = new OCRDetector.OcrNpuParameters.Builder();
        builder2.setPslOcrDetection(i2);
        builder2.setPslOcrRecognition(i2);
        builder2.setPslOcrLanguagedetection(i2);
        builder2.setPslOcrPredetection(i2);
        builder2.setPslOcrTextorientation(i2);
        c0c.c("SuperTextStatic", "<OCRDetector OcrNpuParameters> npuPSLOcrType: " + i2);
        oCRDetector2.setParameters(builder2.build());
    }

    @Override // com.oplus.aiunit.vision.m90
    public final Object b(FrameOutputSlot frameOutputSlot, Object obj) {
        OCROutputSlot oCROutputSlot = (OCROutputSlot) frameOutputSlot;
        e32 e32 = (e32) obj;
        Intrinsics.checkNotNullParameter(oCROutputSlot, "outputSlot");
        OCRResult result = oCROutputSlot.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        xud xud = new xud(result, ErrorCode.kErrorNone.value());
        if (e32 != null) {
            e32.b(xud);
        }
        return xud;
    }

    @Override // com.oplus.aiunit.vision.m90
    public final void h(FrameInputSlot frameInputSlot, Object obj) {
        Bitmap bitmap;
        String str;
        e32 e32 = (e32) obj;
        Intrinsics.checkNotNullParameter(frameInputSlot, "inputSlot");
        if (e32 != null) {
            bitmap = e32.e;
            if (bitmap == null) {
                bitmap = Bitmap.createBitmap(0, 0, Bitmap.Config.RGB_565);
                Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            }
        } else {
            bitmap = null;
        }
        frameInputSlot.setTargetBitmap(bitmap);
        frameInputSlot.setCustomParam("filter_empty", "1");
        if (e32 != null && (str = e32.b) != null) {
            frameInputSlot.setJsonSource(str);
        }
    }
}
