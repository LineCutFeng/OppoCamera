package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DisplayFoldModeManagerImpl.kt */
/* loaded from: classes9.dex */
public final class yl5 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ h7a $configAbility;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yl5(h7a h7a) {
        super(0);
        this.$configAbility = h7a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Boolean l6;
        h7a h7a = this.$configAbility;
        boolean z = false;
        if (!(h7a == null || (l6 = h7a.l6("is_multi_display", false)) == null)) {
            z = l6.booleanValue();
        }
        return Boolean.valueOf(z);
    }
}
