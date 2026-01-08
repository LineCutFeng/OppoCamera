package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class q0g extends Lambda implements Function1<Function0<? extends String>, Unit> {
    public static final q0g INSTANCE = new q0g();

    public q0g() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends String> function0) {
        invoke((Function0<String>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (bi8.G()) {
            kg8.P("PhotoLnSTouchEventHandler", null, function0, 2);
        }
    }
}
