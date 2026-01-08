package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.result.picture.BoxInfo;
import com.oplus.aiunit.vision.result.picture.ObjectInfo;
import com.oplus.aiunit.vision.result.picture.PointInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ObjectOutputSlot.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/ObjectOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getResult", "", "Lcom/oplus/aiunit/vision/result/picture/ObjectInfo;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ObjectOutputSlot extends FrameOutputSlot {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final List<ObjectInfo> getResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONObject(jsonResult).getJSONArray("objectInfoList");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int i2 = jSONObject.getInt("objectId");
                JSONObject jSONObject2 = jSONObject.getJSONObject("bbox");
                JSONObject jSONObject3 = jSONObject2.getJSONObject("p1");
                PointInfo pointInfo = new PointInfo((float) jSONObject3.getDouble("x"), (float) jSONObject3.getDouble("y"));
                JSONObject jSONObject4 = jSONObject2.getJSONObject("p2");
                arrayList.add(new ObjectInfo(i2, new BoxInfo(pointInfo, new PointInfo((float) jSONObject4.getDouble("x"), (float) jSONObject4.getDouble("y")), (float) jSONObject2.getDouble("conf")), jSONObject.getInt("superCls")));
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }
}
