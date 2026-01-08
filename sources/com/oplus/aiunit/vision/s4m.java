package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ThumbLineWindowLoadingStrategy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineWindowLoadingStrategy\n*L\n1#1,328:1\n591#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class s4m<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j0 f9761a;

    public s4m(j0 j0Var) {
        this.f9761a = j0Var;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int intValue = ((Number) t).intValue();
        j0 j0Var = this.f9761a;
        return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - j0Var.d.b)), Integer.valueOf(Math.abs(((Number) t2).intValue() - j0Var.d.b)));
    }
}
