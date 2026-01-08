package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.scheduler.session.SessionLevel;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeferredSession.kt */
/* loaded from: classes10.dex */
public final class ec5 extends t5o {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ec5(String str, int i, ReentrantReadWriteLock reentrantReadWriteLock, hwh hwh) {
        super(str, i, SessionLevel.NORMAL_LEVEL, reentrantReadWriteLock, hwh);
        Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
        Intrinsics.checkNotNullParameter(hwh, "scheduler");
    }

    @Override // com.oplus.aiunit.vision.t5o, com.oplus.aiunit.vision.nzj
    public final String toString() {
        return "DeferredSession() " + super.toString();
    }
}
