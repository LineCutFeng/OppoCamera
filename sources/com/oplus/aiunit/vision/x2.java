package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 AIBestTakeProcessor.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeProcessor\n*L\n1#1,328:1\n858#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class x2<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((w15) t2).w), Integer.valueOf(((w15) t).w));
    }
}
