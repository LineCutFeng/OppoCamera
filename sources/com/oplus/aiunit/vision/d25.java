package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d25 implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pm7 f3091a;
    public final /* synthetic */ int b;
    public final /* synthetic */ acb c;

    public d25(pm7 pm7, int i, acb acb) {
        this.f3091a = pm7;
        this.b = i;
        this.c = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = this.f3091a.getTAG();
        AILog.e(tag, "getThresholdConfig start failure:" + errorCode + "->" + str);
        acb acb = this.c;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        acb.b = dlm.a("getThresholdConfig start failure:", errorCode, "->", str);
        return (Map) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pm7 pm7 = this.f3091a;
        FrameInputSlot createInputSlot = pm7.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pm7.getDetector().createOutputSlot();
        createInputSlot.setCustomParam("method", "method_threshold_config");
        createInputSlot.setCustomParam("param_threshold_scene_type", String.valueOf(this.b));
        ErrorCode process = pm7.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pm7.getTAG();
            AILog.e(tag, "getThresholdConfig failed: code = " + process);
            acb acb = this.c;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "getThresholdConfig failed: code = ");
            return null;
        }
        String jsonResult = createOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        try {
            JSONObject jSONObject = new JSONObject(jsonResult);
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, Float.valueOf((float) jSONObject.getDouble(next)));
            }
            return hashMap;
        } catch (Throwable th) {
            String tag2 = pm7.getTAG();
            AILog.e(tag2, "getThresholdConfigFromJson failed:" + th.getMessage());
            return MapsKt.emptyMap();
        }
    }
}
