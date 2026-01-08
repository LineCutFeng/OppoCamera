package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class s3h implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9750a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ s3h(Function1 function1, int i) {
        this.f9750a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f9750a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (a) function1.invoke(obj);
            case 1:
                hjc hjc = hjc.f5106a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return function1.invoke(obj);
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
        }
    }
}
