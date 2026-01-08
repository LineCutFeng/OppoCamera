package com.google.common.collect;

import com.google.common.collect.CollectCollectors;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class h0 implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollectCollectors.EnumMapAccumulator f1421a;

    public /* synthetic */ h0(CollectCollectors.EnumMapAccumulator enumMapAccumulator) {
        this.f1421a = enumMapAccumulator;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f1421a.put((Enum) obj, obj2);
    }
}
