package com.google.common.collect;

import com.google.common.collect.ImmutableBiMap;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class j implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1422a;
    public final /* synthetic */ Function b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Function function, Object obj, int i) {
        this.f1422a = i;
        this.b = function;
        this.c = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.f1422a;
        Function function = this.b;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                CollectCollectors.lambda$toImmutableBiMap$11(function, (Function) obj3, (ImmutableBiMap.Builder) obj, obj2);
                return;
            default:
                ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$2(function, (ToIntFunction) obj3, (Multiset) obj, obj2);
                return;
        }
    }
}
