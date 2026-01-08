package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncHandler.kt */
/* loaded from: classes7.dex */
public abstract class mml extends Handler {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mml(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    public abstract void a(int i);
}
