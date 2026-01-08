package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IEditingAbility.kt */
/* loaded from: classes9.dex */
public final class a9a extends Lambda implements Function1<mp6, Unit> {
    public static final a9a INSTANCE = new a9a();

    public a9a() {
        super(1);
    }

    public final void invoke(mp6 mp6) {
        Intrinsics.checkNotNullParameter(mp6, "<anonymous parameter 0>");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }
}
