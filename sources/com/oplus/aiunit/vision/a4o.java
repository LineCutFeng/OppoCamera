package com.oplus.aiunit.vision;

import android.view.Window;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowInsetsUtils.kt */
/* loaded from: classes9.dex */
public final class a4o extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $statusBarBgColor;
    final /* synthetic */ Window $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a4o(Window window, int i) {
        super(0);
        this.$this_apply = window;
        this.$statusBarBgColor = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$this_apply.setStatusBarColor(this.$statusBarBgColor);
    }
}
