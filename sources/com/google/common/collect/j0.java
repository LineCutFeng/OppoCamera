package com.google.common.collect;

import java.util.function.BinaryOperator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class j0 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return ((TopKSelector) obj).combine((TopKSelector) obj2);
    }
}
