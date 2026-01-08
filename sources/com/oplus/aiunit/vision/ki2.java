package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ki2 implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6326a;
    public final Object b;

    public ki2(pm7 pm7, acb acb) {
        this.f6326a = pm7;
        this.b = acb;
    }

    public final void a(String str, ffj ffj) {
        synchronized (this.f6326a) {
            ((Map) this.b).put(str + ffj.f4115a, ffj);
        }
    }

    public final ffj b(String str, String str2) {
        synchronized (this.f6326a) {
            if (!((Map) this.b).containsKey(str + str2)) {
                return null;
            }
            return (ffj) ((Map) this.b).get(str + str2);
        }
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = ((pm7) this.f6326a).getTAG();
        AILog.e(tag, "getRecommendThreshold start failure:" + errorCode + "->" + str);
        Object obj = this.b;
        acb acb = (acb) obj;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        ((acb) obj).b = dlm.a("getRecommendThreshold start failure:", errorCode, "->", str);
        return (Float) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pm7 pm7 = (pm7) this.f6326a;
        FrameInputSlot createInputSlot = pm7.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pm7.getDetector().createOutputSlot();
        createInputSlot.setCustomParam("method", "method_get_recommend_threshold");
        ErrorCode process = pm7.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pm7.getTAG();
            AILog.e(tag, "getRecommendThreshold failed: code = " + process);
            acb acb = (acb) this.b;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "getRecommendThreshold failed: code = ");
            return null;
        }
        String jsonResult = createOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return Float.valueOf(Float.parseFloat(jsonResult));
    }

    public ki2(int i) {
        if (i != 2) {
            this.f6326a = new Object();
            this.b = new ConcurrentHashMap();
            return;
        }
        this.f6326a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
    }
}
