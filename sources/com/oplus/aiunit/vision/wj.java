package com.oplus.aiunit.vision;

import androidx.media3.session.SessionToken;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayerLoader.kt */
/* loaded from: classes8.dex */
public final class wj extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ long $time;
    final /* synthetic */ SessionToken $token;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wj(SessionToken sessionToken, qlc qlc, long j) {
        super(0);
        this.$token = sessionToken;
        this.$mediaItem = qlc;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[loadOnlinePlayerConfigIfNeed] finish token=");
        sb.append(this.$token);
        sb.append(" id=");
        sb.append(this.$mediaItem.G);
        sb.append(" cost=");
        return gg8.a(System.currentTimeMillis(), this.$time, sb);
    }
}
