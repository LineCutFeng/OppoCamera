package com.oplus.aiunit.vision;

import android.view.Display;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrSdrManager.kt */
/* loaded from: classes6.dex */
public final class ws9 extends Lambda implements Function0<uba> {
    final /* synthetic */ Display $display;
    final /* synthetic */ boolean $useOs14;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ws9(boolean z, Display display) {
        super(0);
        this.$useOs14 = z;
        this.$display = display;
    }

    @Override // kotlin.jvm.functions.Function0
    public final uba invoke() {
        if (!this.$useOs14) {
            return new ys9();
        }
        return new at9(this.$display);
    }
}
