package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AppInitCenter.kt\ncom/oplus/gallery/router_lib/center/AppInitCenter\n*L\n1#1,328:1\n44#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class w21<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((k1b) t).b), Integer.valueOf(((k1b) t2).b));
    }
}
