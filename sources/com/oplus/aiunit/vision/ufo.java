package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ufo implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final Object f10795a;
    public Object b;

    public ufo(pgo pgo, acb acb) {
        this.f10795a = pgo;
        this.b = acb;
    }

    public final void a(int i) {
        Object obj = this.f10795a;
        ((JSONObject) obj).put(RequestParamConstant.PARAM_KEY_FLAG, i | ((JSONObject) obj).optInt(RequestParamConstant.PARAM_KEY_FLAG, 0));
    }

    public final void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        if (((JSONObject) this.b) == null) {
            JSONObject jSONObject = new JSONObject();
            this.b = jSONObject;
            ((JSONObject) this.f10795a).put("params", jSONObject);
        }
        JSONObject jSONObject2 = (JSONObject) this.b;
        if (jSONObject2 != null) {
            jSONObject2.put(str, str2);
        }
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = ((pgo) this.f10795a).getTAG();
        mzb.a(tag, "getImageVectorSize start failure:" + errorCode + "->" + str);
        acb acb = (acb) this.b;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        ((acb) this.b).b = dlm.a("getImageVectorSize start failure:", errorCode, "->", str);
        return (Integer) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pgo pgo = (pgo) this.f10795a;
        FrameInputSlot createInputSlot = pgo.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pgo.getDetector().createOutputSlot();
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.eraseColor(-65536);
        createInputSlot.setTargetBitmap(createBitmap);
        createInputSlot.setCustomParam("method", "method_get_image_vector_size");
        ErrorCode process = pgo.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pgo.getTAG();
            mzb.a(tag, "getImageVectorSize failed: code = " + process);
            acb acb = (acb) this.b;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            ((acb) this.b).b = dei.a(process, "getImageVectorSize failed: code = ");
            return null;
        }
        String jsonResult = createOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return Integer.valueOf(Integer.parseInt(jsonResult));
    }

    public ufo() {
        JSONObject jSONObject = new JSONObject();
        this.f10795a = jSONObject;
        jSONObject.put("type", "activity");
    }
}
