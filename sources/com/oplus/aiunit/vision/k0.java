package com.oplus.aiunit.vision;

import com.google.android.material.chip.ChipGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class k0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ChipGroup $chipGroup;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ChipGroup chipGroup) {
        super(0);
        this.$chipGroup = chipGroup;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        ChipGroup chipGroup = this.$chipGroup;
        if (chipGroup == null) {
            return null;
        }
        lz0.a(8, chipGroup);
        return Unit.INSTANCE;
    }
}
