package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoGoogleLensSection.kt */
/* loaded from: classes9.dex */
public final class vuf extends Lambda implements Function0<String> {
    final /* synthetic */ rc8 $info;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vuf(rc8 rc8) {
        super(0);
        this.$info = rc8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("onFuncDetectInfoChanged status not changed by info.status = ");
        rc8 rc8 = this.$info;
        sb.append(rc8 != null ? rc8.f9368a : null);
        return sb.toString();
    }
}
