package com.oplus.aiunit.ocr.detector;

import android.content.Context;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.ocr.slot.OCRTextPreClassifyOutputSlot;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCRTextPreClassifyDetector.kt */
/* loaded from: classes7.dex */
public final class OCRTextPreClassifyDetector extends FrameDetector<FrameInputSlot, OCRTextPreClassifyOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final int MIN_VERSION_AIUNIT_SUPPORT_SUPER = 400003;
    private static final String TAG = "OCRTextPreClassifyDetector";

    /* compiled from: OCRTextPreClassifyDetector.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OCRTextPreClassifyDetector(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public FrameInputSlot createInputSlot() {
        return new FrameInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return 150;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public boolean isSupported() {
        if (Intrinsics.areEqual(getName(), "ocr_text_classify_super")) {
            AIUnit.Companion companion = AIUnit.Companion;
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            if (!companion.isAIUnitSupported(context, MIN_VERSION_AIUNIT_SUPPORT_SUPER)) {
                AILog.w(TAG, "isSupported false. AIUnit version is below 400003!");
                return false;
            }
        }
        return super.isSupported();
    }

    public /* synthetic */ OCRTextPreClassifyDetector(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "ocr_text_pre_classify" : str);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public OCRTextPreClassifyOutputSlot createOutputSlot() {
        return new OCRTextPreClassifyOutputSlot(this);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OCRTextPreClassifyDetector(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
