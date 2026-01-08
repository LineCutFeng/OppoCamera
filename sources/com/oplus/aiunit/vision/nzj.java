package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.scheduler.session.SessionLevel;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Session.kt */
/* loaded from: classes10.dex */
public abstract class nzj<T> {

    /* renamed from: a  reason: collision with root package name */
    public volatile String f7848a;
    public volatile int b;
    public final SessionLevel c;
    public final ReentrantReadWriteLock d;
    public final hwh e;
    public final String f;
    public Function1<? super nzj<?>, Unit> g;
    public volatile int h;

    public nzj(String str, int i, SessionLevel sessionLevel, ReentrantReadWriteLock reentrantReadWriteLock, hwh hwh) {
        Intrinsics.checkNotNullParameter(sessionLevel, "level");
        Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
        Intrinsics.checkNotNullParameter(hwh, "scheduler");
        this.f7848a = str;
        this.b = i;
        this.c = sessionLevel;
        this.d = reentrantReadWriteLock;
        this.e = hwh;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.f = uuid;
    }

    public final boolean b() {
        boolean z;
        ReentrantReadWriteLock.ReadLock readLock = this.d.readLock();
        readLock.lock();
        try {
            if (this.h < this.b) {
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            readLock.unlock();
        }
    }

    public abstract o5o<?> c();

    public abstract int d();

    public String toString() {
        StringBuilder sb = new StringBuilder("Session(name=");
        sb.append(this.f7848a);
        sb.append(", tag='");
        return vdo.a(sb, this.f, "')");
    }
}
