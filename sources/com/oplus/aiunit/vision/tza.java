package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableSortedMultiset;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Comparator;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tza implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10592a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tza(Object obj, int i) {
        this.f10592a = i;
        this.b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.f10592a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ImmutableSortedMultiset.c((Comparator) obj);
            default:
                return GalleryOpenProvider.t((zn5) obj);
        }
    }
}
