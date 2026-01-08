package com.oplus.aiunit.vision;

import java.util.Map;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bl1 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2414a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ bl1(Function1 function1, int i) {
        this.f2414a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f2414a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return cl1.a(obj, function1);
            case 1:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (Map) function1.invoke(obj);
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (cve) function1.invoke(obj);
        }
    }
}
