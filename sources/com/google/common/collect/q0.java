package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.MoreCollectors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class q0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1434a;

    public /* synthetic */ q0(int i) {
        this.f1434a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1434a) {
            case 0:
                return ((MoreCollectors.ToOptionalState) obj).getOptional();
            default:
                return ((ImmutableList.Builder) obj).build();
        }
    }
}
