package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineView.kt */
/* loaded from: classes8.dex */
public final class xfm extends Lambda implements Function1<jt1<?>, Unit> {
    public static final xfm INSTANCE = new xfm();

    public xfm() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
        invoke(jt1);
        return Unit.INSTANCE;
    }

    public final void invoke(jt1<?> jt1) {
        Intrinsics.checkNotNullParameter(jt1, "it");
        BaseLayouter i = jt1.i();
        aza aza = i instanceof aza ? (aza) i : null;
        if (aza != null) {
            aza.H0(0);
        }
    }
}
