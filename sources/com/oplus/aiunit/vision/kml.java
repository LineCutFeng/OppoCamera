package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.okm;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EventDispatcher.kt */
/* loaded from: classes8.dex */
public final class kml extends Lambda implements Function1<okm.a, Unit> {
    public static final kml INSTANCE = new kml();

    public kml() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(okm.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(okm.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "subscriber");
        aVar.g();
    }
}
