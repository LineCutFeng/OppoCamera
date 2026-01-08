package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.dataloading.w1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class glf implements q9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f4631a;

    public /* synthetic */ glf(j jVar) {
        this.f4631a = jVar;
    }

    @Override // com.oplus.aiunit.vision.q9e
    public final void a(f45 f45) {
        j jVar = this.f4631a;
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(f45, "it");
        jVar.getClass();
        j.y("notifyDataDirty", new w1(jVar));
    }
}
