package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PluginDialogContentUtils.kt */
/* loaded from: classes8.dex */
public final class wdh extends Lambda implements Function0<String> {
    final /* synthetic */ int $downloadSpeed;
    final /* synthetic */ long $downloadTotalTime;
    final /* synthetic */ long $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wdh(long j, int i, long j2) {
        super(0);
        this.$size = j;
        this.$downloadSpeed = i;
        this.$downloadTotalTime = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getDownloadTime  size=" + this.$size + " , downloadSpeed=" + this.$downloadSpeed + " , downloadTotalTime=" + this.$downloadTotalTime;
    }
}
