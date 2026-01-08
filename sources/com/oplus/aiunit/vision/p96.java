package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingSession.kt */
/* loaded from: classes9.dex */
public final class p96 extends Lambda implements Function1<sv2, Unit> {
    public static final p96 INSTANCE = new p96();

    public p96() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(sv2 sv2) {
        invoke(sv2);
        return Unit.INSTANCE;
    }

    public final void invoke(sv2 sv2) {
        Intrinsics.checkNotNullParameter(sv2, "cacheUsage");
        kg8.b("EditingSession", 3, "[MemInfo] mediaCache spaceUsage: " + sv2.f10093a + ' ' + (((float) sv2.b) / 1048576.0f));
    }
}
