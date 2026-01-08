package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: SlidingWindowManager.kt */
/* loaded from: classes8.dex */
public final class bvk extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ IntRange $range;
    final /* synthetic */ cdm $reloadInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bvk(cdm cdm, IntRange intRange) {
        super(1);
        this.$reloadInfo = cdm;
        this.$range = intRange;
    }

    public final void invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        if (Intrinsics.areEqual(aVar.f, this.$reloadInfo)) {
            aVar.z(this.$range);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }
}
