package com.oplus.aiunit.vision;

import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class sbe implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9834a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ sbe(int i, Function2 function2) {
        this.f9834a = i;
        this.b = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.f9834a;
        Function2 function2 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj, obj2);
                return;
            default:
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj, obj2);
                return;
        }
    }
}
