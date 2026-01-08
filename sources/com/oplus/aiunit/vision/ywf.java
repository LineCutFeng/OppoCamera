package com.oplus.aiunit.vision;

import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class ywf extends Lambda implements Function0<String> {
    final /* synthetic */ WindowInsetsCompat $windowInsets;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ywf(WindowInsetsCompat windowInsetsCompat) {
        super(0);
        this.$windowInsets = windowInsetsCompat;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSystemBarChanged] windowInsets=" + this.$windowInsets;
    }
}
