package com.oplus.aiunit.health.classify.slot;

import android.util.Log;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/health/classify/slot/ClassifyOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getPredictResult", "", "Companion", "aiunit.sdk.healthClassify_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ClassifyOutputSlot extends FrameOutputSlot {
    public static final String CLASSIFY_RESULT_KEY = "classify_result";
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "ClassifyInputSlot";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/health/classify/slot/ClassifyOutputSlot$Companion;", "", "", "CLASSIFY_RESULT_KEY", "Ljava/lang/String;", "", "RESULT_HEALTH_FILE", "I", "RESULT_NOT_HEALTH_FILE", "TAG", "aiunit.sdk.healthClassify_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ClassifyOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    public final int getPredictResult() {
        boolean z;
        JSONObject jSONObject;
        String jsonResult = getJsonResult();
        if (jsonResult == null || jsonResult.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 1;
        }
        try {
            jSONObject = new JSONObject(jsonResult);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return 1;
        }
        try {
            Object obj = jSONObject.get(CLASSIFY_RESULT_KEY);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) obj).intValue();
        } catch (JSONException e) {
            Log.i(TAG, "getPredictResult e:" + e.getMessage());
            return 1;
        }
    }
}
