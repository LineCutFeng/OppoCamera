package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 PrivacyPersonalInfoHelper.kt\ncom/oplus/gallery/framework/abilities/privacy/PrivacyPersonalInfoHelper\n*L\n1#1,328:1\n330#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class hxh<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Long.valueOf(((h3f) t2).f), Long.valueOf(((h3f) t).f));
    }
}
