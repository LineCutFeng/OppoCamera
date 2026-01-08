package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AILogoVM.kt */
/* loaded from: classes10.dex */
public final class bf extends Lambda implements Function1<ze, ze> {
    public static final bf INSTANCE = new bf();

    public bf() {
        super(1);
    }

    public final ze invoke(ze zeVar) {
        Intrinsics.checkNotNullParameter(zeVar, "$this$publishLogoState");
        return ze.a(zeVar, false, true, 10);
    }
}
