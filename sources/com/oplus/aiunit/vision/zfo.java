package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class zfo implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final Object f12980a;
    public final Object b;

    public /* synthetic */ zfo(Object obj, Object obj2) {
        this.f12980a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = ((pgo) this.f12980a).getTAG();
        mzb.a(tag, "getMaxCompareThreshold start failure:" + errorCode + "->" + str);
        Object obj = this.b;
        acb acb = (acb) obj;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        ((acb) obj).b = dlm.a("getMaxCompareThreshold start failure:", errorCode, "->", str);
        return (Float) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pgo pgo = (pgo) this.f12980a;
        FrameInputSlot createInputSlot = pgo.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pgo.getDetector().createOutputSlot();
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.eraseColor(-65536);
        createInputSlot.setTargetBitmap(createBitmap);
        createInputSlot.setCustomParam("method", "method_get_image_max_threshold");
        ErrorCode process = pgo.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pgo.getTAG();
            mzb.a(tag, "getMaxCompareThreshold failed: code = " + process);
            acb acb = (acb) this.b;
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
