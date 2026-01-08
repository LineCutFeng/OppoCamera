package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.detector.ocr.OCRDetector;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrARStaticFeature.kt */
/* loaded from: classes5.dex */
public final class ysd extends xsd {
    public final Context j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ysd(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = context;
    }

    /* Return type fixed from 'com.oplus.aiunit.core.base.FrameDetector' to match base method */
    @Override // com.oplus.aiunit.vision.m90
    public final OCRDetector c() {
        Context applicationContext = this.j.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        OCRDetector oCRDetector = new OCRDetector(applicationContext, "ocr_ar");
        oCRDetector.setOcrType(1);
        return oCRDetector;
    }
}
