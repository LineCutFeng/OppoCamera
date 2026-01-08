package com.google.common.collect;

import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class k0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1424a;

    public /* synthetic */ k0(int i) {
        this.f1424a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1424a) {
            case 0:
                return ((TopKSelector) obj).topK();
            default:
                return ImmutableListMultimap.copyOf((Multimap) ((ListMultimap) obj));
        }
    }
}
