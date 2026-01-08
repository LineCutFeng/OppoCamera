package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewModel.kt */
/* loaded from: classes8.dex */
public final class ja4 extends Lambda implements Function0<String> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ fue $path;
    final /* synthetic */ Integer $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ja4(Bundle bundle, fue fue, Integer num) {
        super(0);
        this.$bundle = bundle;
        this.$path = fue;
        this.$slot = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[replaceAsset] bundle=" + this.$bundle + ", path=" + this.$path + ", slot=" + this.$slot;
    }
}
