package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v8i;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PushAwayDraggingStrategy.kt\ncom/oplus/gallery/cobox/systems/transform/PushAwayDraggingStrategy\n*L\n1#1,328:1\n235#2:329\n*E\n"})
/* loaded from: classes8.dex */
public final class w8i<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Float.valueOf(((v8i.a) t).b.a1()), Float.valueOf(((v8i.a) t2).b.a1()));
    }
}
