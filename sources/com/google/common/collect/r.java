package com.google.common.collect;

import com.google.common.collect.CollectCollectors;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class r implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((CollectCollectors.EnumSetAccumulator) obj).add((Enum) obj2);
    }
}
