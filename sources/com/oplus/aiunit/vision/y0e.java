package com.oplus.aiunit.vision;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OlivePhotoEditChecker.kt */
/* loaded from: classes8.dex */
public final class y0e extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $it;
    final /* synthetic */ long $videoTypeTimeStart;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y0e(Boolean bool, long j) {
        super(0);
        this.$it = bool;
        this.$videoTypeTimeStart = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isDolbyVideoOlive] isDolbyVideo: ");
        sb.append(this.$it);
        sb.append(", time used: ");
        return gg8.a(SystemClock.elapsedRealtime(), this.$videoTypeTimeStart, sb);
    }
}
