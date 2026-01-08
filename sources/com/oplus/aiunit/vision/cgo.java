package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class cgo implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pgo f2791a;
    public final /* synthetic */ acb b;

    public cgo(pgo pgo, acb acb) {
        this.f2791a = pgo;
        this.b = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = this.f2791a.getTAG();
        mzb.a(tag, "getRecommendThreshold start failure:" + errorCode + "->" + str);
        acb acb = this.b;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        acb.b = dlm.a("getRecommendThreshold start failure:", errorCode, "->", str);
        return (Float) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pgo pgo = this.f2791a;
        FrameInputSlot createInputSlot = pgo.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pgo.getDetector().createOutputSlot();
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.eraseColor(-65536);
        createInputSlot.setTargetBitmap(createBitmap);
        createInputSlot.setCustomParam("method", "method_get_image_recommend_threshold");
        ErrorCode process = pgo.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pgo.getTAG();
            mzb.a(tag, "getRecommendThreshold failed: code = " + process);
            acb acb = this.b;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "getRecommendThreshold failed: code = ");
            return null;
        }
        String jsonResult = createOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return Float.valueOf(Float.parseFloat(jsonResult));
    }
}
