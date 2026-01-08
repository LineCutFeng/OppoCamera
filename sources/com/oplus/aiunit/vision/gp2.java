package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuActionExportCShotRule.kt */
/* loaded from: classes8.dex */
public final class gp2 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gp2(Throwable th) {
        super(0);
        this.$e = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[scheduleExportSelectionCShotPics] startExportCShot failed, exception: " + this.$e;
    }
}
