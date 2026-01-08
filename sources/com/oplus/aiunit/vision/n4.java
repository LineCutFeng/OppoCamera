package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeScanStrategy.kt */
/* loaded from: classes10.dex */
public final class n4 extends Lambda implements Function1<Bundle, Unit> {
    public static final n4 INSTANCE = new n4();

    public n4() {
        super(1);
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }
}
