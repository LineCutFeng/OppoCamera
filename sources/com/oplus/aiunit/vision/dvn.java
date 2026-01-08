package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM\n*L\n1#1,328:1\n2276#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class dvn<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(((pzn) t2).f, ((pzn) t).f);
    }
}
