package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter\n*L\n1#1,328:1\n457#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class g7k<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareGalleryRecyclerView f4450a;

    public g7k(ShareGalleryRecyclerView shareGalleryRecyclerView) {
        this.f4450a = shareGalleryRecyclerView;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int intValue = ((Number) t).intValue();
        ShareGalleryRecyclerView shareGalleryRecyclerView = this.f4450a;
        return ComparisonsKt.compareValues(Integer.valueOf(shareGalleryRecyclerView.getCenterPosition() - intValue), Integer.valueOf(shareGalleryRecyclerView.getCenterPosition() - ((Number) t2).intValue()));
    }
}
