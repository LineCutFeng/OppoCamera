package com.google.common.collect;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.MoreCollectors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class u0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1439a;

    public /* synthetic */ u0(int i) {
        this.f1439a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1439a) {
            case 0:
                return MoreCollectors.b((MoreCollectors.ToOptionalState) obj);
            default:
                return ((ImmutableSet.Builder) obj).build();
        }
    }
}
