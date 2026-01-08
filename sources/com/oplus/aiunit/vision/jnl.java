package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncLock.kt */
/* loaded from: classes7.dex */
public final class jnl {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f5968a = false;
    public volatile lnl b = new lnl(false, 1);

    public final void a(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        synchronized (this) {
            this.f5968a = true;
            this.b = lnl;
            notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    @JvmOverloads
    public final lnl b(long j) {
        lnl lnl;
        synchronized (this) {
            try {
                if (j == 0) {
                    while (!this.f5968a) {
                        try {
                            wait();
                        } catch (InterruptedException e) {
                            Log.d("SyncLock", "waitReturn " + e);
                        }
                    }
                    lnl = this.b;
                } else {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j2 = j + elapsedRealtime;
                    while (!this.f5968a && elapsedRealtime < j2) {
                        try {
                            wait(j2 - elapsedRealtime);
                        } catch (InterruptedException e2) {
                            Log.d("SyncLock", "waitReturn " + e2);
                        }
                        elapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    lnl = this.b;
                }
            } catch (Throwable th) {
                throw th;
            }
            throw th;
        }
        return lnl;
    }
}
