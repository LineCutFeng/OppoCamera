package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.aiunit.vision.jq5;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocItemBottomDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class kq5 extends um1<DocType> {
    public final Context e;
    public View g;
    public final DocType[] f = DocType.values();
    public final Lazy h = LazyKt.lazy(new jq5(this));

    public kq5(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.e = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<DocType> vn0) {
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return (jq5.a) this.h.getValue();
    }
}
