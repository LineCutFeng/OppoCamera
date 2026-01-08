package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LimitRule.kt */
/* loaded from: classes8.dex */
public final class ddl extends jnb<qlc> {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<qlc, Boolean> f3213a;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.qlc, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public ddl(Function1<? super qlc, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "strategy");
        this.f3213a = function1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.jnb
    public final boolean a(qlc qlc) {
        qlc qlc2 = qlc;
        Intrinsics.checkNotNullParameter(qlc2, "mediaItem");
        return this.f3213a.invoke(qlc2).booleanValue();
    }
}
