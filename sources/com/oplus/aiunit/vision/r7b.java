package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 InteractionManager.kt\ncom/oplus/gallery/videoeditorpage/widget/ruleview/InteractionManager\n*L\n1#1,328:1\n499#2:329\n*E\n"})
/* loaded from: classes11.dex */
public final class r7b<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((p89) t).b), Integer.valueOf(((p89) t2).b));
    }
}
