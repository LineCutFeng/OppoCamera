package com.oplus.aiunit.vision.slot.face;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.result.face.FaceResultList;

/* loaded from: classes7.dex */
public class FaceOutputSlot extends FrameOutputSlot {
    public FaceOutputSlot(AIContext aIContext) {
        super(aIContext);
    }

    public FaceResultList getFaceList() {
        return FaceResultList.fromJson(getJsonResult());
    }
}
