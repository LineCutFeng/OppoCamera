package com.oplus.aiunit.vision;

import android.os.RemoteException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class y7g extends Lambda implements Function0<String> {
    final /* synthetic */ RemoteException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y7g(RemoteException remoteException) {
        super(0);
        this.$e = remoteException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleHdrImageResult] failed, exception: " + this.$e;
    }
}
