package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class msf implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f7317a;

    public /* synthetic */ msf(c cVar) {
        this.f7317a = cVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        a aVar = (a) obj;
        c cVar = this.f7317a;
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "it");
        cVar.q("thumbnail_line", !aVar.a(a.f.b));
    }
}
