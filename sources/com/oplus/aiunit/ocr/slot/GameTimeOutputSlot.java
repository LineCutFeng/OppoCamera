package com.oplus.aiunit.ocr.slot;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: GameTimeOutputSlot.kt */
/* loaded from: classes7.dex */
public final class GameTimeOutputSlot extends FrameOutputSlot {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GameTimeOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final String getResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        try {
            return new JSONObject(jsonResult).getString("result");
        } catch (Exception unused) {
            return null;
        }
    }
}
