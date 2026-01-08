package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class fv8 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4293a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ fv8(Function1 function1, int i) {
        this.f4293a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f4293a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return gv8.invoke$lambda$0(function1, obj);
            case 1:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
        }
    }
}
