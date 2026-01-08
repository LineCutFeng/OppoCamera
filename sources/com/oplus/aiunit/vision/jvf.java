package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class jvf extends Lambda implements Function0<String> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ Intent $intent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jvf(Intent intent, Bundle bundle) {
        super(0);
        this.$intent = intent;
        this.$bundle = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collect] intent=" + this.$intent + ", bundle=" + this.$bundle;
    }
}
