package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CallCameraImpl.kt */
/* loaded from: classes9.dex */
public final class bw2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $args;
    final /* synthetic */ Bundle $extras;
    final /* synthetic */ Throwable $it;
    final /* synthetic */ String $method;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bw2(String str, String str2, Bundle bundle, Throwable th) {
        super(0);
        this.$method = str;
        this.$args = str2;
        this.$extras = bundle;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[callProvider] method=");
        sb.append(this.$method);
        sb.append(", args=");
        sb.append(this.$args);
        sb.append(", extras=");
        sb.append(this.$extras);
        sb.append(", failed=");
        return hb5.b(this.$it, sb);
    }
}
