package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BatchProcess.kt */
/* loaded from: classes10.dex */
public final class lz1 extends mz1<Object> {
    public final /* synthetic */ Function1<List<Object>, List<Object>> d;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<java.lang.Object>, ? extends java.util.List<java.lang.Object>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(List<Object> list, int i, Function1<? super List<Object>, ? extends List<Object>> function1) {
        super(list, i);
        this.d = function1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.Object>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<Object> b(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        return this.d.invoke(list);
    }
}
