package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class kho implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pm7 f6323a;
    public final /* synthetic */ int b;
    public final /* synthetic */ acb c;

    public kho(pm7 pm7, int i, acb acb) {
        this.f6323a = pm7;
        this.b = i;
        this.c = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = this.f6323a.getTAG();
        mzb.a(tag, "getAllConfig start failure:" + errorCode + "->" + str);
        acb acb = this.c;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        acb.b = dlm.a("getAllConfig start failure:", errorCode, "->", str);
        return null;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pm7 pm7 = this.f6323a;
        FrameInputSlot createInputSlot = pm7.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pm7.getDetector().createOutputSlot();
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.eraseColor(-65536);
        createInputSlot.setTargetBitmap(createBitmap);
        createInputSlot.setCustomParam("method", "method_all_config");
        createInputSlot.setCustomParam("param_threshold_scene_type", String.valueOf(this.b));
        ErrorCode process = pm7.getDetector().process(createInputSlot, createOutputSlot);
        if (process != ErrorCode.kErrorNone) {
            String tag = pm7.getTAG();
            mzb.a(tag, "getAllConfig failed: code = " + process);
            acb acb = this.c;
            mm1.a(process, acb, process);
            acb.f1864a = process;
            acb.b = dei.a(process, "getAllConfig failed: code = ");
        } else {
            String jsonResult = createOutputSlot.getJsonResult();
            if (!(jsonResult == null || jsonResult.length() == 0)) {
                try {
                    JSONObject jSONObject = new JSONObject(jsonResult);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<String> keys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
                    while (keys.hasNext()) {
                        String next = keys.next();
                        Intrinsics.checkNotNull(next);
                        String string = jSONObject.getString(next);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        linkedHashMap.put(next, string);
                    }
                    return linkedHashMap;
                } catch (Exception e) {
                    String tag2 = pm7.getTAG();
                    mzb.a(tag2, "failed:" + e.getMessage());
                }
            }
        }
        return null;
    }
}
