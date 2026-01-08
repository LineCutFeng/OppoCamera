package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoPlayProductTracker.kt */
/* loaded from: classes8.dex */
public final class qpa extends Lambda implements Function1<ExtraMap, Unit> {
    public static final qpa INSTANCE = new qpa();

    public qpa() {
        super(1);
    }

    public final void invoke(ExtraMap extraMap) {
        Intrinsics.checkNotNullParameter(extraMap, "$this$null");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ExtraMap extraMap) {
        invoke(extraMap);
        return Unit.INSTANCE;
    }
}
