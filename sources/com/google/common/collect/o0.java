package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.MoreCollectors;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class o0 implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1431a;

    public /* synthetic */ o0(int i) {
        this.f1431a = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f1431a) {
            case 0:
                ((MoreCollectors.ToOptionalState) obj).add(obj2);
                return;
            default:
                ((ImmutableList.Builder) obj).add((ImmutableList.Builder) obj2);
                return;
        }
    }
}
