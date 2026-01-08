package com.oplus.aiunit.vision;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jxm implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6086a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ jxm(Function1 function1, int i) {
        this.f6086a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f6086a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (String) function1.invoke(obj);
            default:
                u7n u7n = u7n.f10691a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (CopyOnWriteArraySet) function1.invoke(obj);
        }
    }
}
