package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class xe0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12071a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ xe0(Function1 function1, int i) {
        this.f12071a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f12071a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
            case 1:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (String) function1.invoke(obj);
            default:
                ArrayList<b2a> arrayList = bki.f2410a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
        }
    }
}
