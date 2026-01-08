package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.d4a;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class oy1 implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ py1 f8269a;

    public /* synthetic */ oy1(py1 py1) {
        this.f8269a = py1;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        py1 py1 = this.f8269a;
        Intrinsics.checkNotNullParameter(py1, "this$0");
        Intrinsics.checkNotNullParameter(str, "key");
        kg8.b("WatermarkVM", 3, "valueObserver  " + str + "  " + obj);
        jsn jsn = null;
        v90 v90 = null;
        jsn jsn2 = null;
        v90 v902 = null;
        if (Intrinsics.areEqual(str, Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT)) {
            if (obj instanceof RectF) {
                RectF rectF = (RectF) obj;
                jsn jsn3 = py1.f;
                if (jsn3 != null) {
                    v90 v903 = jsn3.k;
                    if (v903 != null) {
                        v90 = v90.a(v903, null, rectF, null, 95);
                    }
                    jsn2 = jsn.a(jsn3, null, null, null, null, null, null, null, null, null, null, v90, false, 7167);
                }
                py1.f = jsn2;
            }
        } else if (Intrinsics.areEqual(str, Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT) && (obj instanceof RectF)) {
            RectF rectF2 = (RectF) obj;
            jsn jsn4 = py1.f;
            if (jsn4 != null) {
                v90 v904 = jsn4.k;
                if (v904 != null) {
                    v902 = v90.a(v904, rectF2, null, null, 111);
                }
                jsn = jsn.a(jsn4, null, null, null, null, null, null, null, null, null, null, v902, false, 7167);
            }
            py1.f = jsn;
        }
    }
}
