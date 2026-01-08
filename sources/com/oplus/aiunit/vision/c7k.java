package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter\n*L\n1#1,328:1\n467#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class c7k<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2674a;

    public c7k(int i) {
        this.f2674a = i;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int i = ((ShareGalleryAdapter.a) t).f15467a;
        int i2 = this.f2674a;
        return ComparisonsKt.compareValues(Integer.valueOf(i2 - i), Integer.valueOf(i2 - ((ShareGalleryAdapter.a) t2).f15467a));
    }
}
