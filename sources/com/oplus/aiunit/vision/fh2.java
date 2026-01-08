package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Bus.kt */
/* loaded from: classes8.dex */
public final class fh2 {
    public static final fh2 b = new fh2();

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rfi f4132a = new rfi();

    public final void a(Object obj) {
        Intrinsics.checkNotNullParameter(obj, NotificationCompat.CATEGORY_EVENT);
        rfi rfi = this.f4132a;
        rfi.getClass();
        Intrinsics.checkNotNullParameter(obj, NotificationCompat.CATEGORY_EVENT);
        ReentrantReadWriteLock.ReadLock readLock = rfi.f9452a.readLock();
        readLock.lock();
        try {
            rfi.b(obj);
            Unit unit = Unit.INSTANCE;
        } finally {
            readLock.unlock();
        }
    }

    public final void b(int i, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "subscriber");
        this.f4132a.c(i, obj);
    }

    public final void c(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "subscriber");
        this.f4132a.d(obj);
    }
}
