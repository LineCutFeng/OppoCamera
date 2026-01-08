package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class lho implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pm7 f6776a;
    public final /* synthetic */ acb b;

    public lho(pm7 pm7, acb acb) {
        this.f6776a = pm7;
        this.b = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = this.f6776a.getTAG();
        AILog.e(tag, "getMaxCompareThreshold start failure:" + errorCode + "->" + str);
        acb acb = this.b;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        acb.b = dlm.a("getMaxCompareThreshold start failure:", errorCode, "->", str);
        return (Float) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pm7 pm7 = this.f6776a;
        FrameInputSlot createInputSlot = pm7.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pm7.getDetector().createOutputSlot();
        createInputSlot.setCustomParam("method", "method_get_max_threshold");
        ErrorCode process = pm7.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pm7.getTAG();
            AILog.e(tag, "getMaxCompareThreshold failed: code = " + process);
            acb acb = this.b;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "getMaxCompareThreshold failed: code = ");
            return null;
        }
        String jsonResult = createOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return Float.valueOf(Float.parseFloat(jsonResult));
    }
}
