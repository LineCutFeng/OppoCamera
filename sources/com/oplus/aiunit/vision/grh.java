package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: PresentationSystem.kt */
/* loaded from: classes8.dex */
public final class grh extends Lambda implements Function0<xc1> {
    final /* synthetic */ nrh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public grh(nrh nrh) {
        super(0);
        this.this$0 = nrh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final xc1 invoke() {
        nrh nrh = this.this$0;
        KProperty<Object>[] kPropertyArr = nrh.w;
        wol wol = nrh.d().d().get("audiorendering");
        Intrinsics.checkNotNull(wol, "null cannot be cast to non-null type com.oplus.gallery.cobox.systemdependencies.audio.sink.AudioSinkManager");
        return (xc1) wol;
    }
}
