package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.display.DisplayManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DisplayFoldModeManagerImpl.kt */
/* loaded from: classes9.dex */
public final class xl5 extends Lambda implements Function0<DisplayManager> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xl5(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final DisplayManager invoke() {
        return (DisplayManager) this.$context.getSystemService(DisplayManager.class);
    }
}
