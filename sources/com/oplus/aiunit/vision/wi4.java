package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableRangeSet;
import java.util.function.BinaryOperator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class wi4 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return ((ImmutableRangeSet.Builder) obj).combine((ImmutableRangeSet.Builder) obj2);
    }
}
