package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.f1d;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MobileDataConsumeDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class g1d extends um1<DocType> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(new f1d(this));

    public g1d(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.e = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<DocType> vn0) {
        DocType docType;
        if (NetworkMonitor.b()) {
            if (vn0 != null) {
                docType = vn0.f11335a;
            } else {
                docType = null;
            }
            if (docType != null && !vid.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return (f1d.a) this.f.getValue();
    }
}
