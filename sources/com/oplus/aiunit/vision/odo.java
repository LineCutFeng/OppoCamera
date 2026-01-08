package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class odo implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pgo f8005a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Bitmap d;
    public final /* synthetic */ acb e;

    public odo(pgo pgo, boolean z, float f, Bitmap bitmap, acb acb) {
        this.f8005a = pgo;
        this.b = z;
        this.c = f;
        this.d = bitmap;
        this.e = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = this.f8005a.getTAG();
        mzb.a(tag, "embeddingImage start failure:" + errorCode + "->" + str);
        acb acb = this.e;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        acb.b = dlm.a("embeddingImage start failure:", errorCode, "->", str);
        return (float[]) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pgo pgo = this.f8005a;
        FrameInputSlot createInputSlot = pgo.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pgo.getDetector().createOutputSlot();
        createInputSlot.setCustomParam("method", "method_image_process");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method_image_process_key_open_reject", this.b);
        jSONObject.put("method_image_process_key_reject_threshold", Float.valueOf(this.c));
        createInputSlot.setJsonSource(jSONObject.toString());
        createInputSlot.setTargetBitmap(this.d);
        ErrorCode process = pgo.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pgo.getTAG();
            mzb.a(tag, "embeddingImage failed: code = " + process);
            acb acb = this.e;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "embeddingImage failed: code = ");
        } else {
            String jsonResult = createOutputSlot.getJsonResult();
            if (!(jsonResult == null || jsonResult.length() == 0)) {
                try {
                    JSONArray optJSONArray = new JSONObject(jsonResult).optJSONArray("output");
                    if (optJSONArray != null) {
                        int length = optJSONArray.length();
                        float[] fArr = new float[length];
                        for (int i = 0; i < length; i++) {
                            fArr[i] = (float) optJSONArray.getDouble(i);
                        }
                        return fArr;
                    }
                } catch (Exception e) {
                    String tag2 = pgo.getTAG();
                    mzb.a(tag2, "jsonToFloatArray failed:" + e.getMessage());
                }
            }
        }
        return null;
    }
}
