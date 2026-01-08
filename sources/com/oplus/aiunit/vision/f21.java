package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppConfigControl.kt */
/* loaded from: classes11.dex */
public final class f21 extends Lambda implements Function1<Throwable, Unit> {
    public static final f21 INSTANCE = new f21();

    public f21() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "error");
        i0c.b(tmm.f10424a, "AppConfigControl", hb5.b(th, new StringBuilder("appFlexibleConfig subscribe error: ")), null, 12);
    }
}
