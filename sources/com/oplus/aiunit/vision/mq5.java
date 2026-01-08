package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ofi;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocItemDialog.kt */
/* loaded from: classes10.dex */
public final class mq5 {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super DocType, Unit> f7282a;
    public final vn0<DocType> b = new vn0<>(null);
    public final kq5 c;
    public final wn0<DocType> d;

    public mq5(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        lq5 lq5 = new lq5(this);
        ofi.a aVar = new ofi.a();
        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
        wn0<DocType> wn0 = new wn0<>(aVar);
        wn0.a(new hu4(baseActivity));
        wn0.a(new uid(baseActivity));
        wn0.a(new bkd(baseActivity));
        kq5 kq5 = new kq5(baseActivity);
        this.c = kq5;
        Intrinsics.checkNotNull(kq5);
        wn0.a(kq5);
        wn0.a(new g1d(baseActivity));
        wn0.c(lq5);
        this.d = wn0;
    }
}
