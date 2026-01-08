package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yd4 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12506a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ yd4(Function1 function1, int i) {
        this.f12506a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f12506a;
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
