package com.oplus.aiunit.vision;

import android.view.Display;
import androidx.core.hardware.display.DisplayManagerCompat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareDisplayImpl.kt */
/* loaded from: classes9.dex */
public final class yn9 extends Lambda implements Function0<Display> {
    final /* synthetic */ xn9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yn9(xn9 xn9) {
        super(0);
        this.this$0 = xn9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Display invoke() {
        return DisplayManagerCompat.getInstance(this.this$0.f12198a).getDisplay(0);
    }
}
