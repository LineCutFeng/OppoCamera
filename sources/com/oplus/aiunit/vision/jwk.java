package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class jwk extends Lambda implements Function1<tx0, Unit> {
    public static final jwk INSTANCE = new jwk();

    public jwk() {
        super(1);
    }

    public final void invoke(tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, Downloads.Impl.COLUMN_CONTROL);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
        invoke(tx0);
        return Unit.INSTANCE;
    }
}
