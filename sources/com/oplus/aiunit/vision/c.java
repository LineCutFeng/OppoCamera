package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public Object f2602a;
    public final Object b;

    public c(pm7 pm7, acb acb) {
        this.f2602a = pm7;
        this.b = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = ((pm7) this.f2602a).getTAG();
        AILog.e(tag, "getMinCompareThreshold start failure:" + errorCode + "->" + str);
        Object obj = this.b;
        acb acb = (acb) obj;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        ((acb) obj).b = dlm.a("getMinCompareThreshold start failure:", errorCode, "->", str);
        return (Float) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        FrameInputSlot createInputSlot = ((pm7) this.f2602a).getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = ((pm7) this.f2602a).getDetector().createOutputSlot();
        createInputSlot.setCustomParam("method", "method_get_min_threshold");
        ErrorCode process = ((pm7) this.f2602a).getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = ((pm7) this.f2602a).getTAG();
            AILog.e(tag, "getMinCompareThreshold failed: code = " + process);
            acb acb = (acb) this.b;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "getMinCompareThreshold failed: code = ");
            return null;
        }
        String jsonResult = createOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return Float.valueOf(Float.parseFloat(jsonResult));
    }

    public c(Context context) {
        this.f2602a = context.getContentResolver();
        this.b = Uri.parse("content://com.oplus.dcc.provider.TrackContentProvider/dwd_sdk_log_inc_h");
    }

    public c(ClipViewWrapper clipViewWrapper) {
        SparseArray sparseArray = new SparseArray();
        this.b = sparseArray;
        sparseArray.put(1, new i73());
        this.f2602a = clipViewWrapper;
    }
}
