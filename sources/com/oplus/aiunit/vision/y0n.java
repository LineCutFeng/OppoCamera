package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TravelScanner.kt\ncom/oplus/gallery/framework/abilities/scan/travel/TravelScanner\n*L\n1#1,328:1\n164#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class y0n<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues((Long) ((Pair) ((Pair) t).getSecond()).getFirst(), (Long) ((Pair) ((Pair) t2).getSecond()).getFirst());
    }
}
