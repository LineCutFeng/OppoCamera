package com.oplus.aiunit.vision.slot.ocr;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.result.ocr.OCRResult;

/* loaded from: classes7.dex */
public class OCROutputSlot extends FrameOutputSlot {
    public OCROutputSlot(AIContext aIContext) {
        super(aIContext);
    }

    public OCRResult getResult() {
        return new OCRResult(getJsonResult());
    }
}
