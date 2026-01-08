package com.oplus.aiunit.vision;

import java.util.HashSet;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class nc0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7528a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ nc0(Function1 function1, int i) {
        this.f7528a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f7528a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (HashSet) function1.invoke(obj);
        }
    }
}
