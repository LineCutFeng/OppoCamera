package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.k66;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class iv8 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5645a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ iv8(Function1 function1, int i) {
        this.f5645a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f5645a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return jv8.a(obj, function1);
            case 1:
                return k66.g.a(obj, function1);
            case 2:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            default:
                Lazy lazy = dm0.f3326a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
        }
    }
}
