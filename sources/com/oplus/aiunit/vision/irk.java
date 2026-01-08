package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VVMBusExt.kt */
/* loaded from: classes10.dex */
public abstract class irk<T, R> implements kui<R> {
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.irk<T, R> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.kui
    public R a(Object... objArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        if (objArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Object obj = objArr[0];
            if (obj == null) {
                obj = null;
            }
            if (obj != null) {
                return (R) b(obj);
            }
        }
        return null;
    }

    public abstract R b(T t);
}
