package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 MapWindowFocusManager.kt\ncom/oplus/gallery/photo_page/ui/section/details/map/MapWindowFocusManager\n*L\n1#1,328:1\n50#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class h9c<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4980a;

    public h9c(int i) {
        this.f4980a = i;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int intValue = ((Number) t).intValue();
        int i = this.f4980a;
        return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - i)), Integer.valueOf(Math.abs(((Number) t2).intValue() - i)));
    }
}
