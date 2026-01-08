package com.oplus.aiunit.slowmotion.detector;

import android.content.Context;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseDetector;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.slowmotion.slot.SlowMotionInputSlot;
import com.oplus.aiunit.slowmotion.slot.SlowMotionOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SlowMotionDetector extends BaseDetector<BaseInputSlot, BaseOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SlowMotionDetector(Context context, String str, String str2) {
        super(context, str2, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(str2, "detectorName");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public SlowMotionInputSlot createInputSlot() {
        AILog.i(" SlowMotionDetector", "createInputSlot");
        return new SlowMotionInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public SlowMotionOutputSlot createOutputSlot() {
        AILog.i(" SlowMotionDetector", "createOutputSlot");
        return new SlowMotionOutputSlot(this);
    }
}
