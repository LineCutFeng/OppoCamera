package com.oplus.aiunit.vision;

import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class t35 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10197a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ t35(Function1 function1, int i) {
        this.f10197a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f10197a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (ksd) function1.invoke(obj);
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (kcl) function1.invoke(obj);
        }
    }
}
