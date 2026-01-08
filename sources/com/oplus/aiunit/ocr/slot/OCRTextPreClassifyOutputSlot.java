package com.oplus.aiunit.ocr.slot;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.ocr.result.OCRTextPreClassifyResult;

/* loaded from: classes7.dex */
public class OCRTextPreClassifyOutputSlot extends FrameOutputSlot {
    public OCRTextPreClassifyOutputSlot(AIContext aIContext) {
        super(aIContext);
    }

    public OCRTextPreClassifyResult getTextPreClassifyResult() {
        return OCRTextPreClassifyResult.fromJson(getJsonResult());
    }
}
