package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileOperationByMediaStore.kt */
/* loaded from: classes10.dex */
public final class kv7 extends Lambda implements Function0<String> {
    final /* synthetic */ Bundle $bundle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kv7(Bundle bundle) {
        super(0);
        this.$bundle = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getIsTrashedBundleByMediaIdList bundle = " + this.$bundle;
    }
}
