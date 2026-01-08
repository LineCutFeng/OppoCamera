package com.oplus.aiunit.vision;

import android.os.Handler;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StatusBarClickManager.kt */
/* loaded from: classes9.dex */
public final class j8l extends Lambda implements Function1<Handler, Unit> {
    public static final j8l INSTANCE = new j8l();

    public j8l() {
        super(1);
    }

    public final void invoke(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "it");
        Lazy lazy = m8l.c;
        if (handler.hasCallbacks((Runnable) lazy.getValue())) {
            handler.removeCallbacks((Runnable) lazy.getValue());
        }
        handler.post((Runnable) m8l.d.getValue());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Handler handler) {
        invoke(handler);
        return Unit.INSTANCE;
    }
}
