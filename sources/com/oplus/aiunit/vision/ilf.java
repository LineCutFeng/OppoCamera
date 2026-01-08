package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.dataloading.b2;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class ilf implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f5543a;

    public /* synthetic */ ilf(j jVar) {
        this.f5543a = jVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        a aVar = (a) obj;
        j jVar = this.f5543a;
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "operation");
        jVar.getClass();
        j.y("updateDataLoadingMode." + aVar, new b2(aVar, jVar));
    }
}
