package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.f;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: DaySlidingWindow.kt */
/* loaded from: classes10.dex */
public final class v65 extends f {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v65(x8j x8j, Function0<? extends a<qlc>> function0, boolean z) {
        super(x8j, function0, z);
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        Intrinsics.checkNotNullParameter(function0, "onModelGetter");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void D() {
        super.D();
        P(CollectionsKt.listOf((Object[]) new String[]{"DAY_MORE_COL", "DAY", "DAY_LESS_COL", "MONTH"}), false);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void L(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
        super.L(intRange, intRange2, intRange3);
        if (this.q) {
            P(CollectionsKt.listOf((Object[]) new String[]{"DAY_MORE_COL", "DAY", "DAY_LESS_COL", "MONTH"}), false);
        }
    }
}
