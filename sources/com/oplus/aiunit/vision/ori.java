package com.oplus.aiunit.vision;

import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ori implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2 f8185a;

    public /* synthetic */ ori(rri rri) {
        this.f8185a = rri;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Function2 function2 = this.f8185a;
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        function2.invoke(obj, obj2);
    }
}
