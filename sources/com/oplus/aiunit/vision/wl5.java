package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.Display;
import androidx.core.hardware.display.DisplayManagerCompat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DisplayFoldModeManagerImpl.kt */
/* loaded from: classes9.dex */
public final class wl5 extends Lambda implements Function0<Display> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wl5(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Display invoke() {
        return DisplayManagerCompat.getInstance(this.$context).getDisplay(0);
    }
}
