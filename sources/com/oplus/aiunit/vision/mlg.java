package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageThemeManager.kt */
/* loaded from: classes8.dex */
public final class mlg extends Lambda implements Function0<String> {
    final /* synthetic */ klg $actuallyTheme;
    final /* synthetic */ klg $expectTheme;
    final /* synthetic */ llg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mlg(klg klg, klg klg2, llg llg) {
        super(0);
        this.$actuallyTheme = klg;
        this.$expectTheme = klg2;
        this.this$0 = llg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyThemeMayChanged] -- actuallyTheme: " + this.$actuallyTheme + ", expectTheme: " + this.$expectTheme + ", currentTheme = " + this.this$0.b.getValue();
    }
}
