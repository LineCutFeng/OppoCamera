package com.oplus.aiunit.vision;

import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.aicaption.AICaptionClient;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jho implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pm7 f5903a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d = "";
    public final /* synthetic */ Collection e;
    public final /* synthetic */ acb f;

    public jho(pm7 pm7, boolean z, int i, Collection collection, acb acb) {
        this.f5903a = pm7;
        this.b = z;
        this.c = i;
        this.e = collection;
        this.f = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = this.f5903a.getTAG();
        AILog.e(tag, "code = " + errorCode);
        acb acb = this.f;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        acb.b = str;
        return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pm7 pm7 = this.f5903a;
        FrameInputSlot createInputSlot = pm7.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pm7.getDetector().createOutputSlot();
        createInputSlot.setCustomParam("method", AICaptionClient.METHOD_PROCESS);
        createInputSlot.setCustomParam("param_need_add_prompt", String.valueOf(this.b));
        createInputSlot.setCustomParam("param_scene_type", String.valueOf(this.c));
        createInputSlot.setCustomParam("param_add_prompt_language", this.d);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("input", new JSONArray(this.e));
        createInputSlot.setJsonSource(jSONObject.toString());
        ErrorCode process = pm7.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            AILog.e(pm7.getTAG(), "code = " + process);
            acb acb = this.f;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = process.name();
        } else {
            String jsonResult = createOutputSlot.getJsonResult();
            Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
            try {
                JSONObject jSONObject2 = new JSONObject(jsonResult);
                JSONArray jSONArray = jSONObject2.getJSONArray("output");
                int length = jSONArray.length();
                float[][] fArr = new float[length];
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(i2);
                    int length2 = jSONArray2.length();
                    float[] fArr2 = new float[length2];
                    for (int i3 = 0; i3 < length2; i3++) {
                        fArr2[i3] = (float) jSONArray2.getDouble(i3);
                    }
                    fArr[i2] = fArr2;
                }
                if (!jSONObject2.has("sparseWeights")) {
                    ArrayList arrayList = new ArrayList(length);
                    while (i < length) {
                        arrayList.add(new ae8(fArr[i], new SparseArray()));
                        i++;
                    }
                    return arrayList;
                }
                JSONArray jSONArray3 = jSONObject2.getJSONArray("sparseWeights");
                int length3 = jSONArray3.length();
                if (length3 != length) {
                    AILog.e(pm7.getTAG(), "weightArraySize:" + length3 + " != embeddingArraySize:" + length + ", some error has happen");
                } else {
                    SparseArray[] sparseArrayArr = new SparseArray[length3];
                    for (int i4 = 0; i4 < length3; i4++) {
                        SparseArray sparseArray = new SparseArray();
                        JSONObject jSONObject3 = jSONArray3.getJSONObject(i4);
                        Iterator<String> keys = jSONObject3.keys();
                        while (keys.hasNext()) {
                            try {
                                String next = keys.next();
                                Intrinsics.checkNotNull(next);
                                sparseArray.put(Integer.parseInt(next), Float.valueOf((float) jSONObject3.getDouble(next)));
                            } catch (Exception e) {
                                AILog.e(pm7.getTAG(), "exception:" + e.getMessage());
                            }
                        }
                        sparseArrayArr[i4] = sparseArray;
                    }
                    ArrayList arrayList2 = new ArrayList(length);
                    while (i < length) {
                        arrayList2.add(new ae8(fArr[i], sparseArrayArr[i]));
                        i++;
                    }
                    return arrayList2;
                }
            } catch (Throwable th) {
                AILog.e(pm7.getTAG(), "convert json to result failed:" + th.getMessage());
            }
        }
        return null;
    }
}
