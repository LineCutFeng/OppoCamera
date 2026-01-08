package com.google.common.collect;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.MoreCollectors;
import java.util.function.BinaryOperator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class t0 implements BinaryOperator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1437a;

    public /* synthetic */ t0(int i) {
        this.f1437a = i;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f1437a) {
            case 0:
                return ((MoreCollectors.ToOptionalState) obj).combine((MoreCollectors.ToOptionalState) obj2);
            default:
                return ((ImmutableSet.Builder) obj).combine((ImmutableSet.Builder) obj2);
        }
    }
}
