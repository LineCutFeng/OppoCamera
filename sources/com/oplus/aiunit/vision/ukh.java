package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.detector.ocr.OCRTextPreClassifyDetector;
import com.oplus.aiunit.vision.result.ocr.OCRTextPreClassifyResult;
import com.oplus.aiunit.vision.slot.ocr.OCRTextPreClassifyOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreClassifyFeature.kt */
/* loaded from: classes5.dex */
public final class ukh extends m90<OCRTextPreClassifyDetector, FrameInputSlot, OCRTextPreClassifyOutputSlot, Integer, Bitmap, Void> {
    public final Context g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ukh(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = context;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.core.base.FrameDetector] */
    @Override // com.oplus.aiunit.vision.m90
    public final void a(OCRTextPreClassifyDetector oCRTextPreClassifyDetector) {
        Intrinsics.checkNotNullParameter(oCRTextPreClassifyDetector, "detector");
    }

    @Override // com.oplus.aiunit.vision.m90
    public final Object b(FrameOutputSlot frameOutputSlot, Object obj) {
        OCRTextPreClassifyOutputSlot oCRTextPreClassifyOutputSlot = (OCRTextPreClassifyOutputSlot) frameOutputSlot;
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(oCRTextPreClassifyOutputSlot, "outputSlot");
        OCRTextPreClassifyResult textPreClassifyResult = oCRTextPreClassifyOutputSlot.getTextPreClassifyResult();
        if (textPreClassifyResult != null) {
            return textPreClassifyResult.getResult();
        }
        return null;
    }

    /* Return type fixed from 'com.oplus.aiunit.core.base.FrameDetector' to match base method */
    @Override // com.oplus.aiunit.vision.m90
    public final OCRTextPreClassifyDetector c() {
        Context applicationContext = this.g.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new OCRTextPreClassifyDetector(applicationContext, "ocr_text_classify_super");
    }

    @Override // com.oplus.aiunit.vision.m90
    public final void h(FrameInputSlot frameInputSlot, Object obj) {
        Intrinsics.checkNotNullParameter(frameInputSlot, "inputSlot");
        frameInputSlot.setTargetBitmap((Bitmap) obj);
    }
}
