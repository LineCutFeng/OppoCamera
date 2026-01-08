package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/ResizableSlidingWindow\n*L\n1#1,328:1\n425#2:329\n*E\n"})
/* loaded from: classes10.dex */
public final class zvi<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ yvi f13157a;

    public zvi(yvi yvi) {
        this.f13157a = yvi;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int intValue = ((Number) t).intValue();
        yvi yvi = this.f13157a;
        return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - yvi.b)), Integer.valueOf(Math.abs(((Number) t2).intValue() - yvi.b)));
    }
}
