package com.oplus.aiunit.eraser.slot;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.eraser.data.PasserbyRecognitionResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PasserbyRecognitionOutputSlot extends FrameOutputSlot {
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
    public PasserbyRecognitionOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final PasserbyRecognitionResult getResult(int i) {
        PasserbyRecognitionResult.Companion companion = PasserbyRecognitionResult.Companion;
        String jsonResult = getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        PasserbyRecognitionResult fromJson = companion.fromJson(i, jsonResult);
        if (fromJson == null) {
            return null;
        }
        fromJson.setBitmap(getBitmap("passer_result"));
        return fromJson;
    }
}
