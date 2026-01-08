package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.taskmanage.p001const.LoadTaskConst;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadTaskMonitor.kt */
/* loaded from: classes9.dex */
public final class atb extends Lambda implements Function0<h0c> {
    final /* synthetic */ String $monitorTitle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public atb(String str) {
        super(0);
        this.$monitorTitle = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final h0c invoke() {
        boolean z = LoadTaskConst.f14258a;
        if (LoadTaskConst.c == LoadTaskConst.MonitorStyle.LOGCAT.ordinal()) {
            return new h0c(this.$monitorTitle);
        }
        return new h0c(this.$monitorTitle);
    }
}
