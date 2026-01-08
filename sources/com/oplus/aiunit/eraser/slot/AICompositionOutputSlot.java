package com.oplus.aiunit.eraser.slot;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.eraser.data.AICompositionResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AICompositionOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AICompositionOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final AICompositionResult getAICompositionResult(int i) {
        AICompositionResult.Companion companion = AICompositionResult.Companion;
        String jsonResult = getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return companion.fromJson(i, jsonResult);
    }
}
