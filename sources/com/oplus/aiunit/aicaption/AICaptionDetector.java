package com.oplus.aiunit.aicaption;

import android.content.Context;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AICaptionDetector extends FrameDetector<FrameInputSlot, FrameOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AICaptionDetector(Context context) {
        super(context, "ai_caption");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 8192, 8192};
    }
}
