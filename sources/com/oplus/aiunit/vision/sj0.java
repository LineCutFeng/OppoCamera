package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class sj0 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9947a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ sj0(Function1 function1, int i) {
        this.f9947a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f9947a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
        }
    }
}
