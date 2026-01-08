package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class lsf implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f6901a;

    public /* synthetic */ lsf(c cVar) {
        this.f6901a = cVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        c cVar = this.f6901a;
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE)) {
            cVar.m(rsf.INSTANCE);
        }
    }
}
