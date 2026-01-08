package com.google.common.collect;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.MoreCollectors;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class s0 implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1436a;

    public /* synthetic */ s0(int i) {
        this.f1436a = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f1436a) {
            case 0:
                MoreCollectors.a((MoreCollectors.ToOptionalState) obj, obj2);
                return;
            default:
                ((ImmutableSet.Builder) obj).add((ImmutableSet.Builder) obj2);
                return;
        }
    }
}
