package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OneTouchShareController.kt */
/* loaded from: classes8.dex */
public final class tbe extends Lambda implements Function1<Set<? extends fue>, Unit> {
    public static final tbe INSTANCE = new tbe();

    public tbe() {
        super(1);
    }

    public final void invoke(Set<fue> set) {
        Intrinsics.checkNotNullParameter(set, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }
}
