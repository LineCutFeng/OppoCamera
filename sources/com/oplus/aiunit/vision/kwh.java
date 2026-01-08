package com.oplus.aiunit.vision;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PriorityThreadFactory.java */
/* loaded from: classes12.dex */
public final class kwh implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final String f6498a;
    public final AtomicInteger c = new AtomicInteger();
    public final int b = 10;

    /* compiled from: PriorityThreadFactory.java */
    /* loaded from: classes12.dex */
    public class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(kwh.this.b);
            super.run();
        }
    }

    public kwh(String str) {
        this.f6498a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable, this.f6498a + "-" + this.c.getAndIncrement());
    }
}
