package com.oplus.aiunit.vision;

import android.util.Range;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 MaskEliminateRequester.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/MaskEliminateRequester\n*L\n1#1,328:1\n373#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class gac<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues((Integer) ((Range) t).getLower(), (Integer) ((Range) t2).getLower());
    }
}
