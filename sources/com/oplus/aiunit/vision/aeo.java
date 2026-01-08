package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class aeo implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pgo f1902a;
    public final /* synthetic */ List b;
    public final /* synthetic */ acb c;

    public aeo(pgo pgo, List list, acb acb) {
        this.f1902a = pgo;
        this.b = list;
        this.c = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = this.f1902a.getTAG();
        mzb.a(tag, "embeddingTextArray start failure:" + errorCode + "->" + str);
        acb acb = this.c;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        acb.b = dlm.a("embeddingTextArray start failure:", errorCode, "->", str);
        return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pgo pgo = this.f1902a;
        FrameInputSlot createInputSlot = pgo.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pgo.getDetector().createOutputSlot();
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.eraseColor(-65536);
        createInputSlot.setTargetBitmap(createBitmap);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("input", new JSONArray((Collection) this.b));
        createInputSlot.setJsonSource(jSONObject.toString());
        createInputSlot.setCustomParam("method", "method_text_process");
        ErrorCode process = pgo.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            mzb.a(pgo.getTAG(), "embeddingTextArray failed, code:" + process);
            acb acb = this.c;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "embeddingTextArray failed, code:");
        } else {
            String jsonResult = createOutputSlot.getJsonResult();
            if (!(jsonResult == null || jsonResult.length() == 0)) {
                try {
                    JSONArray optJSONArray = new JSONObject(jsonResult).optJSONArray("output");
                    if (optJSONArray != null) {
                        int length = optJSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i = 0; i < length; i++) {
                            JSONArray jSONArray = optJSONArray.getJSONArray(i);
                            int length2 = jSONArray.length();
                            float[] fArr = new float[length2];
                            for (int i2 = 0; i2 < length2; i2++) {
                                fArr[i2] = (float) jSONArray.getDouble(i2);
                            }
                            arrayList.add(fArr);
                        }
                        return arrayList;
                    }
                } catch (Exception e) {
                    mzb.a(pgo.getTAG(), "getTextEmbeddingResultFromJson failed:" + e.getMessage());
                }
            }
        }
        return null;
    }
}
