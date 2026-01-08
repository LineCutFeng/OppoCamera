package com.oplus.aiunit.breakframe.slot;

import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.utils.AILog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BreakFrameInputSlot extends BaseInputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "BreakFrameInputSlot";

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BreakFrameInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot, com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlotInterface
    public <T> void handleExpendInput(T t, String str) {
        Intrinsics.checkNotNullParameter(str, "methods");
        AILog.d("BreakFrameInputSlot", "handleExpendInput methods: " + str);
    }
}
