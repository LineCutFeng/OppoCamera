package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.result.classify.SubjectResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: SubjectOutputSlot.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/SubjectOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getResult", "Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SubjectOutputSlot extends FrameOutputSlot {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SubjectOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final SubjectResult getResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonResult);
            return new SubjectResult(jSONObject.getInt("msuper_cls"), (float) jSONObject.getDouble("mconf"), (float) jSONObject.getDouble("mx1"), (float) jSONObject.getDouble("mx2"), (float) jSONObject.getDouble("my1"), (float) jSONObject.getDouble("my2"), jSONObject.getInt("mimg_width"), jSONObject.getInt("mimg_height"), jSONObject.optInt("mcls"), (float) jSONObject.optDouble("marea"), (float) jSONObject.optDouble("mcenterness"), jSONObject.optBoolean("mis_major"));
        } catch (Exception unused) {
            return null;
        }
    }
}
