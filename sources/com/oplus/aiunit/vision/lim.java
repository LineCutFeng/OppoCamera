package com.oplus.aiunit.vision;

import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class lim implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2 f6790a;

    public /* synthetic */ lim(nim nim) {
        this.f6790a = nim;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Function2 function2 = this.f6790a;
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        function2.invoke(obj, obj2);
    }
}
