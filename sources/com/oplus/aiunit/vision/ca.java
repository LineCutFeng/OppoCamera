package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.z9;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 AIEliminateDebug.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateDebug\n*L\n1#1,328:1\n172#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class ca<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((z9.a) t2).b), Integer.valueOf(((z9.a) t).b));
    }
}
