package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EntityCombiner.kt\ncom/oplus/andes/photos/kit/search/entity/EntityCombiner\n*L\n1#1,328:1\n130#2:329\n*E\n"})
/* loaded from: classes7.dex */
public final class ta7<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((ua7) t).b), Integer.valueOf(((ua7) t2).b));
    }
}
