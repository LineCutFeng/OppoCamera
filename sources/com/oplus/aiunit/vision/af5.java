package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DetailOverlayManger.kt\ncom/oplus/gallery/photo_page/ui/section/details/overlay/DetailOverlayManger\n*L\n1#1,328:1\n285#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class af5<T> implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ re5 f1907a;

    public af5(re5 re5) {
        this.f1907a = re5;
    }

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int intValue = ((Number) t).intValue();
        re5 re5 = this.f1907a;
        return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - re5.b())), Integer.valueOf(Math.abs(((Number) t2).intValue() - re5.b())));
    }
}
