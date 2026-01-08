package com.google.common.collect;

import com.google.common.collect.MoreCollectors;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class r0 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1435a;

    public /* synthetic */ r0(int i) {
        this.f1435a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f1435a) {
            case 0:
                return new MoreCollectors.ToOptionalState();
            default:
                return ImmutableSet.builder();
        }
    }
}
