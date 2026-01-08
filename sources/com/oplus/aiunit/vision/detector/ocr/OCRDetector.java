package com.oplus.aiunit.vision.detector.ocr;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.Parameters;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.slot.ocr.OCROutputSlot;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCRDetector.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001d\u001eB\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0015J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/vision/slot/ocr/OCROutputSlot;", "context", "Landroid/content/Context;", "name", "", "(Landroid/content/Context;Ljava/lang/String;)V", "ocrType", "", "getOcrType", "()I", "setOcrType", "(I)V", "createOutputSlot", "getConfigMemoryPool", "", "getExtras", "Landroid/os/Bundle;", "isCamera2Supported", "", "preProcess", "", "iSlot", "oSlot", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "Companion", "OcrParameters", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class OCRDetector extends FrameDetector<FrameInputSlot, OCROutputSlot> {
    public static final Companion Companion = new Companion(null);
    public static final int OCR_TYPE_DYNAMIC = 2;
    public static final int OCR_TYPE_STATIC = 1;
    public static final String PARAM_KEY_OCR_TYPE = "ai::key::ocr::ocr_type";

    /* renamed from: a  reason: collision with root package name */
    public int f3235a;

    /* compiled from: OCRDetector.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$Companion;", "", "()V", "MIN_VERSION_AIUNIT_SUPPORT_CAMERA2", "", "OCR_TYPE_DYNAMIC", "OCR_TYPE_STATIC", "PARAM_KEY_OCR_TYPE", "", "TAG", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: OCRDetector.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0001H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters;", "Lcom/oplus/aiunit/core/data/Parameters;", "performanceDetection", "", "performanceRecognition", "performanceAR", "(III)V", "getPerformanceAR", "()I", "setPerformanceAR", "(I)V", "getPerformanceDetection", "setPerformanceDetection", "getPerformanceRecognition", "setPerformanceRecognition", "applyParam", "Lcom/oplus/aiunit/core/ParamPackage;", "clone", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Builder", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class OcrParameters extends Parameters {
        public static final Companion Companion = new Companion(null);
        private int performanceAR;
        private int performanceDetection;
        private int performanceRecognition;

        /* compiled from: OCRDetector.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters$Builder;", "", "()V", "performanceAR", "", "getPerformanceAR", "()I", "setPerformanceAR", "(I)V", "performanceDetection", "getPerformanceDetection", "setPerformanceDetection", "performanceRecognition", "getPerformanceRecognition", "setPerformanceRecognition", "build", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Builder {
            private int performanceAR;
            private int performanceDetection = 1;
            private int performanceRecognition;

            public final OcrParameters build() {
                return new OcrParameters(this.performanceDetection, this.performanceRecognition, this.performanceAR, null);
            }

            public final int getPerformanceAR() {
                return this.performanceAR;
            }

            public final int getPerformanceDetection() {
                return this.performanceDetection;
            }

            public final int getPerformanceRecognition() {
                return this.performanceRecognition;
            }

            public final void setPerformanceAR(int i) {
                this.performanceAR = i;
            }

            public final void setPerformanceDetection(int i) {
                this.performanceDetection = i;
            }

            public final void setPerformanceRecognition(int i) {
                this.performanceRecognition = i;
            }
        }

        /* compiled from: OCRDetector.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters$Companion;", "", "()V", "build", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public final OcrParameters build(Function1<? super Builder, Unit> function1) {
                Intrinsics.checkNotNullParameter(function1, "block");
                Builder builder = new Builder();
                function1.invoke(builder);
                return builder.build();
            }
        }

        public /* synthetic */ OcrParameters(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3);
        }

        @JvmStatic
        public static final OcrParameters build(Function1<? super Builder, Unit> function1) {
            return Companion.build(function1);
        }

        public static /* synthetic */ OcrParameters copy$default(OcrParameters ocrParameters, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = ocrParameters.performanceDetection;
            }
            if ((i4 & 2) != 0) {
                i2 = ocrParameters.performanceRecognition;
            }
            if ((i4 & 4) != 0) {
                i3 = ocrParameters.performanceAR;
            }
            return ocrParameters.copy(i, i2, i3);
        }

        @Override // com.oplus.aiunit.core.data.Parameters
        public ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(ParamsKt.PARAM_PARAMETERS_PERFORMANCE_OCR_DETECTION, Integer.valueOf(this.performanceDetection));
            paramPackage.setParam(ParamsKt.PARAM_PARAMETERS_PERFORMANCE_OCR_RECOGNITION, Integer.valueOf(this.performanceRecognition));
            paramPackage.setParam(ParamsKt.PARAM_PARAMETERS_PERFORMANCE_OCR_AR, Integer.valueOf(this.performanceAR));
            return paramPackage;
        }

        @Override // com.oplus.aiunit.core.data.Parameters
        public Parameters clone() {
            return copy$default(this, 0, 0, 0, 7, null);
        }

        public final int component1() {
            return this.performanceDetection;
        }

        public final int component2() {
            return this.performanceRecognition;
        }

        public final int component3() {
            return this.performanceAR;
        }

        public final OcrParameters copy(int i, int i2, int i3) {
            return new OcrParameters(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OcrParameters)) {
                return false;
            }
            OcrParameters ocrParameters = (OcrParameters) obj;
            if (this.performanceDetection == ocrParameters.performanceDetection && this.performanceRecognition == ocrParameters.performanceRecognition && this.performanceAR == ocrParameters.performanceAR) {
                return true;
            }
            return false;
        }

        public final int getPerformanceAR() {
            return this.performanceAR;
        }

        public final int getPerformanceDetection() {
            return this.performanceDetection;
        }

        public final int getPerformanceRecognition() {
            return this.performanceRecognition;
        }

        public int hashCode() {
            return Integer.hashCode(this.performanceAR) + l65.a(this.performanceRecognition, Integer.hashCode(this.performanceDetection) * 31, 31);
        }

        public final void setPerformanceAR(int i) {
            this.performanceAR = i;
        }

        public final void setPerformanceDetection(int i) {
            this.performanceDetection = i;
        }

        public final void setPerformanceRecognition(int i) {
            this.performanceRecognition = i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("OcrParameters[performanceDetection: ");
            sb.append(this.performanceDetection);
            sb.append(", performanceRecognition: ");
            sb.append(this.performanceRecognition);
            sb.append(", performanceAR: ");
            return cic.a(sb, this.performanceAR, ", ]");
        }

        private OcrParameters(int i, int i2, int i3) {
            this.performanceDetection = i;
            this.performanceRecognition = i2;
            this.performanceAR = i3;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OCRDetector(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public Bundle getExtras() {
        Bundle extras = super.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        extras.putInt("ai::key::ocr::ocr_type", this.f3235a);
        return extras;
    }

    public final int getOcrType() {
        return this.f3235a;
    }

    public final boolean isCamera2Supported() {
        AIUnit.Companion companion = AIUnit.Companion;
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return companion.isAIUnitSupported(context, 400003);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public final void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        FrameUnit a2 = k75.a(frameInputSlot, "iSlot", frameOutputSlot, "oSlot", framePackage, "framePackage", 0);
        if (a2 != null && a2.getImageFormat() == ImageFormat.RGB.value() && !isCamera2Supported()) {
            AILog.w("OcrDetector", "ocr for format rgb not support on current AIUnit!");
            framePackage.setErrorCode(ErrorCode.kErrorAIUnitVersionNotSupported);
        }
        super.preProcess(frameInputSlot, frameOutputSlot, framePackage);
    }

    public final void setOcrType(int i) {
        this.f3235a = i;
    }

    public /* synthetic */ OCRDetector(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "ocr_detection" : str);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public OCROutputSlot createOutputSlot() {
        return new OCROutputSlot(this);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OCRDetector(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
