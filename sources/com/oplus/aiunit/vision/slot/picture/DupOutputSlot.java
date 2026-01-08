package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.result.picture.DupResult;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DupOutputSlot.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getResult", "Lcom/oplus/aiunit/vision/result/picture/DupResult;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DupOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);

    /* compiled from: DupOutputSlot.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupOutputSlot$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DupOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final DupResult getResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonResult);
            float optDouble = (float) jSONObject.optDouble(EventType.EventAssociationExtra.THRESHOLD);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("featureList");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONArray optJSONArray2 = optJSONArray.optJSONArray(i);
                        float[] fArr = new float[optJSONArray2.length()];
                        int length2 = optJSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            fArr[i2] = (float) optJSONArray2.optDouble(i2);
                        }
                        arrayList.add(fArr);
                    }
                }
            } catch (Exception e) {
                AILog.e("DupOutputSlot", "getResult parse featureList failed! " + e.getMessage());
            }
            try {
                JSONArray optJSONArray3 = jSONObject.optJSONArray("dupList");
                if (optJSONArray3 != null) {
                    int length3 = optJSONArray3.length();
                    for (int i3 = 0; i3 < length3; i3++) {
                        JSONArray optJSONArray4 = optJSONArray3.optJSONArray(i3);
                        ArrayList arrayList3 = new ArrayList();
                        int length4 = optJSONArray4.length();
                        for (int i4 = 0; i4 < length4; i4++) {
                            arrayList3.add(optJSONArray4.optString(i4));
                        }
                        arrayList2.add(arrayList3);
                    }
                }
            } catch (Exception e2) {
                AILog.e("DupOutputSlot", "getResult parse dupList failed! " + e2.getMessage());
            }
            return new DupResult(optDouble, arrayList, arrayList2);
        } catch (Exception unused) {
            return null;
        }
    }
}
