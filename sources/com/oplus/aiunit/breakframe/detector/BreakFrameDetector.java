package com.oplus.aiunit.breakframe.detector;

import android.content.Context;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseDetector;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.breakframe.slot.BreakFrameInputSlot;
import com.oplus.aiunit.breakframe.slot.BreakFrameOutputSlot;
import com.oplus.aiunit.core.utils.AILog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BreakFrameDetector extends BaseDetector<BaseInputSlot, BaseOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BreakFrameDetector(Context context, String str, String str2) {
        super(context, str2, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(str2, "detectorName");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public BreakFrameInputSlot createInputSlot() {
        AILog.i("BreakFrameDetector", "createInputSlot");
        return new BreakFrameInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public BreakFrameOutputSlot createOutputSlot() {
        AILog.i("BreakFrameDetector", "createOutputSlot");
        return new BreakFrameOutputSlot(this);
    }
}
