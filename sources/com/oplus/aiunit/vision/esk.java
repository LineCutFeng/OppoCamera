package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VVMBusExt.kt */
/* loaded from: classes10.dex */
public abstract class esk<T, R> extends irk<T, R> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // com.oplus.aiunit.vision.irk, com.oplus.aiunit.vision.kui
    public final R a(Object... objArr) {
        boolean z;
        T t;
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        if (objArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        T t2 = null;
        if (z) {
            t = null;
        } else {
            t = objArr[0];
        }
        if (t != null) {
            t2 = t;
        }
        return b(t2);
    }
}
