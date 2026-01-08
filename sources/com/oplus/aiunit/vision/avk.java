package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import java.io.PrintWriter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingWindowManager.kt */
/* loaded from: classes8.dex */
public final class avk extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ PrintWriter $writer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public avk(PrintWriter printWriter) {
        super(1);
        this.$writer = printWriter;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        aVar.k(this.$writer);
    }
}
