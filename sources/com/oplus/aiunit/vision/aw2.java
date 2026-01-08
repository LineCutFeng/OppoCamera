package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CallCameraImpl.kt */
/* loaded from: classes9.dex */
public final class aw2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $args;
    final /* synthetic */ long $callingTime;
    final /* synthetic */ Bundle $extras;
    final /* synthetic */ String $method;
    final /* synthetic */ Ref.ObjectRef<Bundle> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aw2(String str, long j, String str2, Bundle bundle, Ref.ObjectRef<Bundle> objectRef) {
        super(0);
        this.$method = str;
        this.$callingTime = j;
        this.$args = str2;
        this.$extras = bundle;
        this.$result = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[callProvider] method=" + this.$method + ", callingTime=" + this.$callingTime + ", args=" + this.$args + ", extras=" + this.$extras + " result=" + this.$result.element;
    }
}
