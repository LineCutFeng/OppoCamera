package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.SetMultimap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bj4 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ImmutableSetMultimap.copyOf((Multimap) ((SetMultimap) obj));
    }
}
