package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VVMBusExt.kt */
/* loaded from: classes10.dex */
public abstract class n67<R> implements kui<R> {
    @Override // com.oplus.aiunit.vision.kui
    public final R a(Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        return b();
    }

    public abstract R b();
}
