package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.scheduler.session.SessionLevel;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrioritySession.kt */
/* loaded from: classes10.dex */
public final class iwh extends t5o {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iwh(String str, int i, ReentrantReadWriteLock reentrantReadWriteLock, hwh hwh) {
        super(str, i, SessionLevel.NORMAL_LEVEL, reentrantReadWriteLock, hwh);
        Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
        Intrinsics.checkNotNullParameter(hwh, "scheduler");
    }

    public final void l() {
        int i;
        qzj qzj;
        hwh hwh = this.e;
        hwh.getClass();
        Intrinsics.checkNotNullParameter(this, "session");
        ReentrantReadWriteLock reentrantReadWriteLock = hwh.c;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (!((u0k) hwh.e.getValue()).c(this) && (qzj = (qzj) hwh.d.getValue()) != null) {
                qzj.e(this);
            }
            Unit unit = Unit.INSTANCE;
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void m() {
        this.e.b(this);
    }

    @Override // com.oplus.aiunit.vision.t5o, com.oplus.aiunit.vision.nzj
    public final String toString() {
        return "PrioritySession() " + super.toString();
    }
}
