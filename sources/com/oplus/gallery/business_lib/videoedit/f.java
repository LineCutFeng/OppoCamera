package com.oplus.gallery.business_lib.videoedit;

import android.os.SystemClock;
import com.oplus.aiunit.vision.gg8;
import com.oplus.gallery.business_lib.videoedit.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoEditSpecEngine.kt */
/* loaded from: classes8.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ b.a $nvsFileInfo;
    final /* synthetic */ long $timeStart;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(b.a aVar, long j) {
        super(0);
        this.$nvsFileInfo = aVar;
        this.$timeStart = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getNvsFileInfo] get nvsFileInfo: ");
        sb.append(this.$nvsFileInfo);
        sb.append(", time used: ");
        return gg8.a(SystemClock.elapsedRealtime(), this.$timeStart, sb);
    }
}
