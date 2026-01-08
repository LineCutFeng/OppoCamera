package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.result.picture.GameHotZoneItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: GameHotZoneOutputSlot.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/GameHotZoneOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getResult", "", "Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGameHotZoneOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GameHotZoneOutputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/GameHotZoneOutputSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
/* loaded from: classes7.dex */
public final class GameHotZoneOutputSlot extends FrameOutputSlot {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GameHotZoneOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final List<GameHotZoneItem> getResult() {
        boolean z;
        String jsonResult = getJsonResult();
        if (jsonResult == null || jsonResult.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONObject(jsonResult).getJSONArray("result");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                GameHotZoneItem fromJsonObject = GameHotZoneItem.Companion.fromJsonObject(jSONArray.optJSONObject(i));
                if (fromJsonObject != null) {
                    arrayList.add(fromJsonObject);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }
}
