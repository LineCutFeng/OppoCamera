package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RamCacheImpl.kt\ncom/oplus/gallery/framework/editingability/cache/ramcache/RamCacheImpl\n*L\n1#1,328:1\n94#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class pei<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nei f8473a;

    public pei(nei nei) {
        this.f8473a = nei;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        Comparable comparable;
        nei nei = this.f8473a;
        qei qei = (qei) nei.h.get((String) t);
        int i = 0;
        if (qei != null) {
            comparable = Long.valueOf(qei.b);
        } else {
            comparable = 0;
        }
        qei qei2 = (qei) nei.h.get((String) t2);
        if (qei2 != null) {
            i = Long.valueOf(qei2.b);
        }
        return ComparisonsKt.compareValues(comparable, i);
    }
}
