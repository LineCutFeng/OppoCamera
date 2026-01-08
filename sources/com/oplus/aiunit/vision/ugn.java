package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoParser.kt */
/* loaded from: classes11.dex */
public final class ugn extends Lambda implements Function0<String> {
    final /* synthetic */ egn $info;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ugn(egn egn) {
        super(0);
        this.$info = egn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("hasNonCommonAspectRatio, width: ");
        sb.append(this.$info.e);
        sb.append(", height: ");
        sb.append(this.$info.f);
        sb.append(", ratio: ");
        egn egn = this.$info;
        sb.append(((float) egn.e) / ((float) egn.f));
        return sb.toString();
    }
}
