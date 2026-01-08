package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SuperTextModel.kt\ncom/oplus/supertext/core/view/supertext/SuperTextModel\n*L\n1#1,328:1\n485#2:329\n*E\n"})
/* loaded from: classes5.dex */
public final class wil<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((lud) t).b), Integer.valueOf(((lud) t2).b));
    }
}
