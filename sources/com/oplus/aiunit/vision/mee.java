package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class mee implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f7152a;

    public /* synthetic */ mee(qfe qfe) {
        this.f7152a = qfe;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Function1 function1 = this.f7152a;
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }
}
