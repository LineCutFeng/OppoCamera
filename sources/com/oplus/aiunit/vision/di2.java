package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 BytesBufferPool.kt\ncom/oplus/gallery/foundation/cache/memorycache/BytesBufferPool\n*L\n1#1,328:1\n223#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class di2<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Long.valueOf(((a5a) t).f1793a), Long.valueOf(((a5a) t2).f1793a));
    }
}
