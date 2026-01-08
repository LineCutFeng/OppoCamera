package com.oplus.gallery.collagepage.viewmodel;

import com.oplus.aiunit.vision.ghm;
import com.oplus.aiunit.vision.m54;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function1<CollageViewModel.f.a, Boolean> {
    final /* synthetic */ m54 $event;
    final /* synthetic */ CollageViewModel.f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(CollageViewModel.f fVar, m54 m54) {
        super(1);
        this.this$0 = fVar;
        this.$event = m54;
    }

    public final Boolean invoke(CollageViewModel.f.a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "it");
        CollageViewModel.f fVar = this.this$0;
        ghm ghm = this.$event.b;
        fVar.getClass();
        if (aVar.f13869a.q1(ghm) > 0) {
            z = false;
        } else {
            aVar.b.run();
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
