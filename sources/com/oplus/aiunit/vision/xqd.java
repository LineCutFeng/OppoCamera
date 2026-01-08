package com.oplus.aiunit.vision;

import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OLiveTrimView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveTrimView\n*L\n1#1,328:1\n1420#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class xqd<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues((Integer) ((Map.Entry) t).getValue(), (Integer) ((Map.Entry) t2).getValue());
    }
}
