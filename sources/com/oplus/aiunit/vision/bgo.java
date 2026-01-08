package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class bgo implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public Object f2363a;
    public Object b;

    public /* synthetic */ bgo(Object obj, Object obj2) {
        this.f2363a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = ((pgo) this.f2363a).getTAG();
        mzb.a(tag, "getMinCompareThreshold start failure:" + errorCode + "->" + str);
        acb acb = (acb) this.b;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        ((acb) this.b).b = dlm.a("getMinCompareThreshold start failure:", errorCode, "->", str);
        return (Float) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        FrameInputSlot createInputSlot = ((pgo) this.f2363a).getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = ((pgo) this.f2363a).getDetector().createOutputSlot();
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.eraseColor(-65536);
        createInputSlot.setTargetBitmap(createBitmap);
        createInputSlot.setCustomParam("method", "method_get_image_min_threshold");
        ErrorCode process = ((pgo) this.f2363a).getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = ((pgo) this.f2363a).getTAG();
            mzb.a(tag, "getMinCompareThreshold failed: code = " + process);
            acb acb = (acb) this.b;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            ((acb) this.b).b = dei.a(process, "getMinCompareThreshold failed: code = ");
            return null;
        }
        String jsonResult = createOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return Float.valueOf(Float.parseFloat(jsonResult));
    }
}
