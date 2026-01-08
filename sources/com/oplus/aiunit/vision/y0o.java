package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.vision.d4a;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class y0o implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z0o f12346a;

    public /* synthetic */ y0o(z0o z0o) {
        this.f12346a = z0o;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        z0o z0o = this.f12346a;
        Intrinsics.checkNotNullParameter(z0o, "this$0");
        Intrinsics.checkNotNullParameter(str, "key");
        jsn jsn = null;
        Bitmap bitmap = null;
        nwn nwn = null;
        kg8.e("WatermarkVM", "valueObserver  " + str + "  " + obj, null);
        if (Intrinsics.areEqual(str, Const.KEY_WATERMARK_TRANSPARENT)) {
            if (obj instanceof Bitmap) {
                bitmap = (Bitmap) obj;
            }
            z0o.l = bitmap;
        } else if (Intrinsics.areEqual(str, Const.KEY_WATERMARK_DISPLAY_RECT) && (obj instanceof RectF)) {
            RectF rectF = (RectF) obj;
            jsn jsn2 = z0o.g;
            if (jsn2 != null) {
                nwn nwn2 = jsn2.b;
                if (nwn2 != null) {
                    nwn = nwn.a(nwn2, null, false, false, false, null, null, rectF, 0, 0.0d, 0.0d, 1983);
                }
                jsn = jsn.a(jsn2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
            }
            z0o.g = jsn;
        }
    }
}
