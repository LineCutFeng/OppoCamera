package com.oplus.aiunit.vision;

import java.util.List;
import java.util.WeakHashMap;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class pfi implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8486a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pfi(Object obj, int i) {
        this.f8486a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f8486a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (WeakHashMap) function1.invoke(obj);
            case 1:
                Function1 function12 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return (long[]) function12.invoke(obj);
            default:
                return Boolean.valueOf(fp7.b((fp7) obj2, (List) obj));
        }
    }
}
