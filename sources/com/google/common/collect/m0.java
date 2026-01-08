package com.google.common.collect;

import com.google.common.collect.Iterators;
import java.util.Comparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class m0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Comparator f1428a;

    public /* synthetic */ m0(Comparator comparator) {
        this.f1428a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Iterators.MergingIterator.lambda$new$0(this.f1428a, (PeekingIterator) obj, (PeekingIterator) obj2);
    }
}
