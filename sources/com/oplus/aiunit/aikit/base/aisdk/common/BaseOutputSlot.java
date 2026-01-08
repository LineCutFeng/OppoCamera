package com.oplus.aiunit.aikit.base.aisdk.common;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseOutputSlot extends FrameOutputSlot {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }
}
