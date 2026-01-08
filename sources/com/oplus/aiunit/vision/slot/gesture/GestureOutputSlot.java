package com.oplus.aiunit.vision.slot.gesture;

import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.result.gesture.GestureResultList;

/* loaded from: classes7.dex */
public class GestureOutputSlot extends FrameOutputSlot {
    public GestureOutputSlot(FrameDetector frameDetector) {
        super(frameDetector);
    }

    public GestureResultList getHandList() {
        return GestureResultList.fromJson(getJsonResult());
    }
}
