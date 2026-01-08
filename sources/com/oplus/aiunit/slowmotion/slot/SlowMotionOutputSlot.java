package com.oplus.aiunit.slowmotion.slot;

import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.core.base.AIContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SlowMotionOutputSlot extends BaseOutputSlot {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "SlowMotionOutputSlot";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SlowMotionOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }
}
