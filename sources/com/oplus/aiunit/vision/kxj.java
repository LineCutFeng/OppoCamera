package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectDBOperation.kt */
/* loaded from: classes9.dex */
public final class kxj extends Lambda implements Function1<StringBuilder, Unit> {
    public static final kxj INSTANCE = new kxj();

    public kxj() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(StringBuilder sb) {
        invoke(sb);
        return Unit.INSTANCE;
    }

    public final void invoke(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "$this$bracket");
        qxj.f9206a.getClass();
        sb.append(w07.e(new lxj(3, qxj.c())));
        sb.append(" OR ");
        sb.append(w07.e(new lxj(1, qxj.a())));
    }
}
