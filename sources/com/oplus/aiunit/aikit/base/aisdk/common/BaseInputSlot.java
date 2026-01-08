package com.oplus.aiunit.aikit.base.aisdk.common;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseInputSlot extends FrameInputSlot implements BaseInputSlotInterface {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlotInterface
    public <T> void handleExpendInput(T t, String str) {
        Intrinsics.checkNotNullParameter(str, "methods");
    }
}
