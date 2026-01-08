package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class t3h implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10202a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ t3h(Function1 function1, int i) {
        this.f10202a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f10202a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (Drawable) function1.invoke(obj);
            default:
                String str = z9.f12892a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
        }
    }
}
