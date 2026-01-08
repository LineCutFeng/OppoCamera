package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DiskCacheImpl.kt\ncom/oplus/gallery/framework/editingability/cache/diskcache/DiskCacheImpl\n*L\n1#1,328:1\n131#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class al5<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xk5 f1973a;

    public al5(xk5 xk5) {
        this.f1973a = xk5;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int i;
        int i2;
        xk5 xk5 = this.f1973a;
        kl5 kl5 = xk5.j().get((String) t);
        if (kl5 != null) {
            i = Long.valueOf(kl5.b);
        } else {
            i = 0;
        }
        kl5 kl52 = xk5.j().get((String) t2);
        if (kl52 != null) {
            i2 = Long.valueOf(kl52.b);
        } else {
            i2 = 0;
        }
        return ComparisonsKt.compareValues(i, i2);
    }
}
