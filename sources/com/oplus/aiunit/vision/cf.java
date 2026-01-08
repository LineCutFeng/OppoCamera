package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AILogoVM.kt */
/* loaded from: classes10.dex */
public final class cf extends Lambda implements Function1<ze, ze> {
    public static final cf INSTANCE = new cf();

    public cf() {
        super(1);
    }

    public final ze invoke(ze zeVar) {
        Intrinsics.checkNotNullParameter(zeVar, "$this$publishLogoState");
        return ze.a(zeVar, false, false, 10);
    }
}
