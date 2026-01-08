package com.oplus.aiunit.ocr.detector;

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
import com.oplus.aiunit.ocr.slot.OCROutputSlot;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u61;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCRDetector.kt */
/* loaded from: classes7.dex */
public final class OCRDetector extends FrameDetector<FrameInputSlot, OCROutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final int MIN_VERSION_AIUNIT_SUPPORT_CAMERA2 = 400003;
    public static final int OCR_TYPE_DYNAMIC = 2;
    public static final int OCR_TYPE_STATIC = 1;
    public static final String PARAM_KEY_OCR_TYPE = "ai::key::ocr::ocr_type";
    private static final String PARAM_PARAMETERS_PERFORMANCE_OCR_DETECTION = "package::parameters_performance::235929626";
    private static final String PARAM_PARAMETERS_PERFORMANCE_OCR_DETECTION_QUANTIZED = "package::parameters_performance::235929638";
    private static final String PARAM_PARAMETERS_PERFORMANCE_OCR_LANGUAGE_DETECTION = "package::parameters_performance::235929628";
    private static final String PARAM_PARAMETERS_PERFORMANCE_OCR_LANGUAGE_JAKO = "package::parameters_performance::235929631";
    private static final String PARAM_PARAMETERS_PERFORMANCE_OCR_PRE_DETECTION = "package::parameters_performance::235929637";
    private static final String PARAM_PARAMETERS_PERFORMANCE_OCR_RECOGNITION = "package::parameters_performance::235929630";
    private static final String PARAM_PARAMETERS_PERFORMANCE_OCR_TEXT_ORIENTATION = "package::parameters_performance::235929627";
    private static final String PARAM_PARAMETERS_PSL_OCR_DETECTION = "package::parameters_psl::235929626";
    private static final String PARAM_PARAMETERS_PSL_OCR_DETECTION_QUANTIZED = "package::parameters_psl::235929638";
    private static final String PARAM_PARAMETERS_PSL_OCR_LANGUAGE_DETECTION = "package::parameters_psl::235929628";
    private static final String PARAM_PARAMETERS_PSL_OCR_LANGUAGE_JAKO = "package::parameters_psl::235929631";
    private static final String PARAM_PARAMETERS_PSL_OCR_PRE_DETECTION = "package::parameters_psl::235929637";
    private static final String PARAM_PARAMETERS_PSL_OCR_RECOGNITION = "package::parameters_psl::235929630";
    private static final String PARAM_PARAMETERS_PSL_OCR_TEXT_ORIENTATION = "package::parameters_psl::235929627";
    private static final String TAG = "OcrDetector";
    private int ocrType;

    /* compiled from: OCRDetector.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: OCRDetector.kt */
    /* loaded from: classes7.dex */
    public static final class OcrNpuParameters extends Parameters {
        public static final Companion Companion = new Companion(null);
        public static final int RUN_DEVICE_CPU = 0;
        public static final int RUN_DEVICE_DEFAULT = -1;
        public static final int RUN_DEVICE_GPU = 1;
        public static final int RUN_DEVICE_NPU = 2;
        private int performanceOcrDetection;
        private int performanceOcrDetectionQuantized;
        private int performanceOcrLanguageJako;
        private int performanceOcrLanguagedetection;
        private int performanceOcrPredetection;
        private int performanceOcrRecognition;
        private int performanceOcrTextorientation;
        private int pslOcrDetection;
        private int pslOcrDetectionQuantized;
        private int pslOcrLanguageJako;
        private int pslOcrLanguagedetection;
        private int pslOcrPredetection;
        private int pslOcrRecognition;
        private int pslOcrTextorientation;

        /* compiled from: OCRDetector.kt */
        /* loaded from: classes7.dex */
        public static final class Builder {
            private int performanceOcrDetection = -1;
            private int pslOcrDetection = -1;
            private int performanceOcrRecognition = -1;
            private int pslOcrRecognition = -1;
            private int performanceOcrLanguagedetection = -1;
            private int pslOcrLanguagedetection = -1;
            private int performanceOcrPredetection = -1;
            private int pslOcrPredetection = -1;
            private int performanceOcrTextorientation = -1;
            private int pslOcrTextorientation = -1;
            private int performanceOcrLanguageJako = -1;
            private int pslOcrLanguageJako = -1;
            private int performanceOcrDetectionQuantized = -1;
            private int pslOcrDetectionQuantized = -1;

            public final OcrNpuParameters build() {
                return new OcrNpuParameters(this.performanceOcrDetection, this.pslOcrDetection, this.performanceOcrRecognition, this.pslOcrRecognition, this.performanceOcrLanguagedetection, this.pslOcrLanguagedetection, this.performanceOcrPredetection, this.pslOcrPredetection, this.performanceOcrTextorientation, this.pslOcrTextorientation, this.performanceOcrLanguageJako, this.pslOcrLanguageJako, this.performanceOcrDetectionQuantized, this.pslOcrDetectionQuantized, null);
            }

            public final int getPerformanceOcrDetection() {
                return this.performanceOcrDetection;
            }

            public final int getPerformanceOcrDetectionQuantized() {
                return this.performanceOcrDetectionQuantized;
            }

            public final int getPerformanceOcrLanguageJako() {
                return this.performanceOcrLanguageJako;
            }

            public final int getPerformanceOcrLanguagedetection() {
                return this.performanceOcrLanguagedetection;
            }

            public final int getPerformanceOcrPredetection() {
                return this.performanceOcrPredetection;
            }

            public final int getPerformanceOcrRecognition() {
                return this.performanceOcrRecognition;
            }

            public final int getPerformanceOcrTextorientation() {
                return this.performanceOcrTextorientation;
            }

            public final int getPslOcrDetection() {
                return this.pslOcrDetection;
            }

            public final int getPslOcrDetectionQuantized() {
                return this.pslOcrDetectionQuantized;
            }

            public final int getPslOcrLanguageJako() {
                return this.pslOcrLanguageJako;
            }

            public final int getPslOcrLanguagedetection() {
                return this.pslOcrLanguagedetection;
            }

            public final int getPslOcrPredetection() {
                return this.pslOcrPredetection;
            }

            public final int getPslOcrRecognition() {
                return this.pslOcrRecognition;
            }

            public final int getPslOcrTextorientation() {
                return this.pslOcrTextorientation;
            }

            public final void setPerformanceOcrDetection(int i) {
                this.performanceOcrDetection = i;
            }

            public final void setPerformanceOcrDetectionQuantized(int i) {
                this.performanceOcrDetectionQuantized = i;
            }

            public final void setPerformanceOcrLanguageJako(int i) {
                this.performanceOcrLanguageJako = i;
            }

            public final void setPerformanceOcrLanguagedetection(int i) {
                this.performanceOcrLanguagedetection = i;
            }

            public final void setPerformanceOcrPredetection(int i) {
                this.performanceOcrPredetection = i;
            }

            public final void setPerformanceOcrRecognition(int i) {
                this.performanceOcrRecognition = i;
            }

            public final void setPerformanceOcrTextorientation(int i) {
                this.performanceOcrTextorientation = i;
            }

            public final void setPslOcrDetection(int i) {
                this.pslOcrDetection = i;
            }

            public final void setPslOcrDetectionQuantized(int i) {
                this.pslOcrDetectionQuantized = i;
            }

            public final void setPslOcrLanguageJako(int i) {
                this.pslOcrLanguageJako = i;
            }

            public final void setPslOcrLanguagedetection(int i) {
                this.pslOcrLanguagedetection = i;
            }

            public final void setPslOcrPredetection(int i) {
                this.pslOcrPredetection = i;
            }

            public final void setPslOcrRecognition(int i) {
                this.pslOcrRecognition = i;
            }

            public final void setPslOcrTextorientation(int i) {
                this.pslOcrTextorientation = i;
            }
        }

        /* compiled from: OCRDetector.kt */
        /* loaded from: classes7.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public final OcrNpuParameters build(Function1<? super Builder, Unit> function1) {
                Intrinsics.checkNotNullParameter(function1, "block");
                Builder builder = new Builder();
                function1.invoke(builder);
                return builder.build();
            }

            private Companion() {
            }
        }

        public /* synthetic */ OcrNpuParameters(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14);
        }

        @JvmStatic
        public static final OcrNpuParameters build(Function1<? super Builder, Unit> function1) {
            return Companion.build(function1);
        }

        public static /* synthetic */ OcrNpuParameters copy$default(OcrNpuParameters ocrNpuParameters, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, Object obj) {
            return ocrNpuParameters.copy((i15 & 1) != 0 ? ocrNpuParameters.performanceOcrDetection : i, (i15 & 2) != 0 ? ocrNpuParameters.pslOcrDetection : i2, (i15 & 4) != 0 ? ocrNpuParameters.performanceOcrRecognition : i3, (i15 & 8) != 0 ? ocrNpuParameters.pslOcrRecognition : i4, (i15 & 16) != 0 ? ocrNpuParameters.performanceOcrLanguagedetection : i5, (i15 & 32) != 0 ? ocrNpuParameters.pslOcrLanguagedetection : i6, (i15 & 64) != 0 ? ocrNpuParameters.performanceOcrPredetection : i7, (i15 & 128) != 0 ? ocrNpuParameters.pslOcrPredetection : i8, (i15 & 256) != 0 ? ocrNpuParameters.performanceOcrTextorientation : i9, (i15 & 512) != 0 ? ocrNpuParameters.pslOcrTextorientation : i10, (i15 & 1024) != 0 ? ocrNpuParameters.performanceOcrLanguageJako : i11, (i15 & 2048) != 0 ? ocrNpuParameters.pslOcrLanguageJako : i12, (i15 & 4096) != 0 ? ocrNpuParameters.performanceOcrDetectionQuantized : i13, (i15 & 8192) != 0 ? ocrNpuParameters.pslOcrDetectionQuantized : i14);
        }

        @Override // com.oplus.aiunit.core.data.Parameters
        public ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_DETECTION, Integer.valueOf(this.performanceOcrDetection));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PSL_OCR_DETECTION, Integer.valueOf(this.pslOcrDetection));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_RECOGNITION, Integer.valueOf(this.performanceOcrRecognition));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PSL_OCR_RECOGNITION, Integer.valueOf(this.pslOcrRecognition));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_LANGUAGE_DETECTION, Integer.valueOf(this.performanceOcrLanguagedetection));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PSL_OCR_LANGUAGE_DETECTION, Integer.valueOf(this.pslOcrLanguagedetection));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_PRE_DETECTION, Integer.valueOf(this.performanceOcrPredetection));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PSL_OCR_PRE_DETECTION, Integer.valueOf(this.pslOcrPredetection));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_TEXT_ORIENTATION, Integer.valueOf(this.performanceOcrTextorientation));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PSL_OCR_TEXT_ORIENTATION, Integer.valueOf(this.pslOcrTextorientation));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_LANGUAGE_JAKO, Integer.valueOf(this.performanceOcrLanguageJako));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PSL_OCR_LANGUAGE_JAKO, Integer.valueOf(this.pslOcrLanguageJako));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_DETECTION_QUANTIZED, Integer.valueOf(this.performanceOcrDetectionQuantized));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PSL_OCR_DETECTION_QUANTIZED, Integer.valueOf(this.pslOcrDetectionQuantized));
            return paramPackage;
        }

        @Override // com.oplus.aiunit.core.data.Parameters
        public Parameters clone() {
            return copy$default(this, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, null);
        }

        public final int component1() {
            return this.performanceOcrDetection;
        }

        public final int component10() {
            return this.pslOcrTextorientation;
        }

        public final int component11() {
            return this.performanceOcrLanguageJako;
        }

        public final int component12() {
            return this.pslOcrLanguageJako;
        }

        public final int component13() {
            return this.performanceOcrDetectionQuantized;
        }

        public final int component14() {
            return this.pslOcrDetectionQuantized;
        }

        public final int component2() {
            return this.pslOcrDetection;
        }

        public final int component3() {
            return this.performanceOcrRecognition;
        }

        public final int component4() {
            return this.pslOcrRecognition;
        }

        public final int component5() {
            return this.performanceOcrLanguagedetection;
        }

        public final int component6() {
            return this.pslOcrLanguagedetection;
        }

        public final int component7() {
            return this.performanceOcrPredetection;
        }

        public final int component8() {
            return this.pslOcrPredetection;
        }

        public final int component9() {
            return this.performanceOcrTextorientation;
        }

        public final OcrNpuParameters copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            return new OcrNpuParameters(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OcrNpuParameters)) {
                return false;
            }
            OcrNpuParameters ocrNpuParameters = (OcrNpuParameters) obj;
            if (this.performanceOcrDetection == ocrNpuParameters.performanceOcrDetection && this.pslOcrDetection == ocrNpuParameters.pslOcrDetection && this.performanceOcrRecognition == ocrNpuParameters.performanceOcrRecognition && this.pslOcrRecognition == ocrNpuParameters.pslOcrRecognition && this.performanceOcrLanguagedetection == ocrNpuParameters.performanceOcrLanguagedetection && this.pslOcrLanguagedetection == ocrNpuParameters.pslOcrLanguagedetection && this.performanceOcrPredetection == ocrNpuParameters.performanceOcrPredetection && this.pslOcrPredetection == ocrNpuParameters.pslOcrPredetection && this.performanceOcrTextorientation == ocrNpuParameters.performanceOcrTextorientation && this.pslOcrTextorientation == ocrNpuParameters.pslOcrTextorientation && this.performanceOcrLanguageJako == ocrNpuParameters.performanceOcrLanguageJako && this.pslOcrLanguageJako == ocrNpuParameters.pslOcrLanguageJako && this.performanceOcrDetectionQuantized == ocrNpuParameters.performanceOcrDetectionQuantized && this.pslOcrDetectionQuantized == ocrNpuParameters.pslOcrDetectionQuantized) {
                return true;
            }
            return false;
        }

        public final int getPerformanceOcrDetection() {
            return this.performanceOcrDetection;
        }

        public final int getPerformanceOcrDetectionQuantized() {
            return this.performanceOcrDetectionQuantized;
        }

        public final int getPerformanceOcrLanguageJako() {
            return this.performanceOcrLanguageJako;
        }

        public final int getPerformanceOcrLanguagedetection() {
            return this.performanceOcrLanguagedetection;
        }

        public final int getPerformanceOcrPredetection() {
            return this.performanceOcrPredetection;
        }

        public final int getPerformanceOcrRecognition() {
            return this.performanceOcrRecognition;
        }

        public final int getPerformanceOcrTextorientation() {
            return this.performanceOcrTextorientation;
        }

        public final int getPslOcrDetection() {
            return this.pslOcrDetection;
        }

        public final int getPslOcrDetectionQuantized() {
            return this.pslOcrDetectionQuantized;
        }

        public final int getPslOcrLanguageJako() {
            return this.pslOcrLanguageJako;
        }

        public final int getPslOcrLanguagedetection() {
            return this.pslOcrLanguagedetection;
        }

        public final int getPslOcrPredetection() {
            return this.pslOcrPredetection;
        }

        public final int getPslOcrRecognition() {
            return this.pslOcrRecognition;
        }

        public final int getPslOcrTextorientation() {
            return this.pslOcrTextorientation;
        }

        public int hashCode() {
            return Integer.hashCode(this.pslOcrDetectionQuantized) + l65.a(this.performanceOcrDetectionQuantized, l65.a(this.pslOcrLanguageJako, l65.a(this.performanceOcrLanguageJako, l65.a(this.pslOcrTextorientation, l65.a(this.performanceOcrTextorientation, l65.a(this.pslOcrPredetection, l65.a(this.performanceOcrPredetection, l65.a(this.pslOcrLanguagedetection, l65.a(this.performanceOcrLanguagedetection, l65.a(this.pslOcrRecognition, l65.a(this.performanceOcrRecognition, l65.a(this.pslOcrDetection, Integer.hashCode(this.performanceOcrDetection) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final void setPerformanceOcrDetection(int i) {
            this.performanceOcrDetection = i;
        }

        public final void setPerformanceOcrDetectionQuantized(int i) {
            this.performanceOcrDetectionQuantized = i;
        }

        public final void setPerformanceOcrLanguageJako(int i) {
            this.performanceOcrLanguageJako = i;
        }

        public final void setPerformanceOcrLanguagedetection(int i) {
            this.performanceOcrLanguagedetection = i;
        }

        public final void setPerformanceOcrPredetection(int i) {
            this.performanceOcrPredetection = i;
        }

        public final void setPerformanceOcrRecognition(int i) {
            this.performanceOcrRecognition = i;
        }

        public final void setPerformanceOcrTextorientation(int i) {
            this.performanceOcrTextorientation = i;
        }

        public final void setPslOcrDetection(int i) {
            this.pslOcrDetection = i;
        }

        public final void setPslOcrDetectionQuantized(int i) {
            this.pslOcrDetectionQuantized = i;
        }

        public final void setPslOcrLanguageJako(int i) {
            this.pslOcrLanguageJako = i;
        }

        public final void setPslOcrLanguagedetection(int i) {
            this.pslOcrLanguagedetection = i;
        }

        public final void setPslOcrPredetection(int i) {
            this.pslOcrPredetection = i;
        }

        public final void setPslOcrRecognition(int i) {
            this.pslOcrRecognition = i;
        }

        public final void setPslOcrTextorientation(int i) {
            this.pslOcrTextorientation = i;
        }

        public String toString() {
            int i = this.performanceOcrDetection;
            int i2 = this.pslOcrDetection;
            int i3 = this.performanceOcrRecognition;
            int i4 = this.pslOcrRecognition;
            int i5 = this.performanceOcrLanguagedetection;
            int i6 = this.pslOcrLanguagedetection;
            int i7 = this.performanceOcrPredetection;
            int i8 = this.pslOcrPredetection;
            int i9 = this.performanceOcrTextorientation;
            int i10 = this.pslOcrTextorientation;
            int i11 = this.performanceOcrLanguageJako;
            int i12 = this.pslOcrLanguageJako;
            int i13 = this.performanceOcrDetectionQuantized;
            int i14 = this.pslOcrDetectionQuantized;
            StringBuilder a2 = bl2.a("OcrNpuParameters[performanceOcrDetection: ", i, ", pslOcrDetection: ", i2, ", performanceOcrRecognition: ");
            u61.b(a2, i3, ", pslOcrRecognition: ", i4, ", performanceOcrLanguagedetection: ");
            u61.b(a2, i5, ", pslOcrLanguagedetection: ", i6, ", performanceOcrPredetection: ");
            u61.b(a2, i7, ", pslOcrPredetection: ", i8, ", performanceOcrTextorientation: ");
            u61.b(a2, i9, ", pslOcrTextorientation: ", i10, "performanceOcrLanguageJako: ");
            u61.b(a2, i11, ", pslOcrLanguageJako: ", i12, "performanceOcrDetectionQuantized: ");
            a2.append(i13);
            a2.append(", pslOcrDetectionQuantized: ");
            a2.append(i14);
            a2.append("]");
            return a2.toString();
        }

        private OcrNpuParameters(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            this.performanceOcrDetection = i;
            this.pslOcrDetection = i2;
            this.performanceOcrRecognition = i3;
            this.pslOcrRecognition = i4;
            this.performanceOcrLanguagedetection = i5;
            this.pslOcrLanguagedetection = i6;
            this.performanceOcrPredetection = i7;
            this.pslOcrPredetection = i8;
            this.performanceOcrTextorientation = i9;
            this.pslOcrTextorientation = i10;
            this.performanceOcrLanguageJako = i11;
            this.pslOcrLanguageJako = i12;
            this.performanceOcrDetectionQuantized = i13;
            this.pslOcrDetectionQuantized = i14;
        }
    }

    /* compiled from: OCRDetector.kt */
    /* loaded from: classes7.dex */
    public static final class OcrParameters extends Parameters {
        public static final Companion Companion = new Companion(null);
        private int performanceAR;
        private int performanceDetection;
        private int performanceRecognition;

        /* compiled from: OCRDetector.kt */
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
        /* loaded from: classes7.dex */
        public static final class Companion {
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

            private Companion() {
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
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_DETECTION, Integer.valueOf(this.performanceDetection));
            paramPackage.setParam(OCRDetector.PARAM_PARAMETERS_PERFORMANCE_OCR_RECOGNITION, Integer.valueOf(this.performanceRecognition));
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
            int i = this.performanceDetection;
            int i2 = this.performanceRecognition;
            return cic.a(bl2.a("OcrParameters[performanceDetection: ", i, ", performanceRecognition: ", i2, ", performanceAR: "), this.performanceAR, ", ]");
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

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return 150;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, 4096};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public Bundle getExtras() {
        Bundle extras = super.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        extras.putInt("ai::key::ocr::ocr_type", this.ocrType);
        return extras;
    }

    public final int getOcrType() {
        return this.ocrType;
    }

    public final boolean isCamera2Supported() {
        AIUnit.Companion companion = AIUnit.Companion;
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return companion.isAIUnitSupported(context, MIN_VERSION_AIUNIT_SUPPORT_CAMERA2);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        FrameUnit a2 = k75.a(frameInputSlot, "iSlot", frameOutputSlot, "oSlot", framePackage, "framePackage", 0);
        if (a2 != null && a2.getImageFormat() == ImageFormat.RGB.value() && !isCamera2Supported()) {
            AILog.w(TAG, "ocr for format rgb not support on current AIUnit!");
            framePackage.setErrorCode(ErrorCode.kErrorAIUnitVersionNotSupported);
        }
        super.preProcess(frameInputSlot, frameOutputSlot, framePackage);
    }

    public final void setOcrType(int i) {
        this.ocrType = i;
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
