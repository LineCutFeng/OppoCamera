package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.MoreCollectors;
import java.util.function.BinaryOperator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class p0 implements BinaryOperator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1433a;

    public /* synthetic */ p0(int i) {
        this.f1433a = i;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f1433a) {
            case 0:
                return ((MoreCollectors.ToOptionalState) obj).combine((MoreCollectors.ToOptionalState) obj2);
            default:
                return ((ImmutableList.Builder) obj).combine((ImmutableList.Builder) obj2);
        }
    }
}
