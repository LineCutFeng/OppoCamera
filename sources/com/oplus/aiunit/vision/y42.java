package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.w42;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 BitmapPools.kt\ncom/oplus/gallery/foundation/cache/memorycache/BitmapPools\n*L\n1#1,328:1\n271#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class y42<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Long.valueOf(((w42.b) t).f11549a), Long.valueOf(((w42.b) t2).f11549a));
    }
}
