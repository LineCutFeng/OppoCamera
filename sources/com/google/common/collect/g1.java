package com.google.common.collect;

import com.google.common.collect.TableCollectors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g1 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((TableCollectors.ImmutableTableCollectorState) obj).toTable();
    }
}
