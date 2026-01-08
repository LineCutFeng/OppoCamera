package com.oplus.aiunit.vision;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BindSmallCoreThreadFactory.kt */
/* loaded from: classes9.dex */
public class v22 implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final String f11071a;
    public final int b;
    public final AtomicInteger c = new AtomicInteger();

    /* compiled from: BindSmallCoreThreadFactory.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v22 f11072a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Runnable runnable, v22 v22, String str) {
            super(runnable, str);
            this.f11072a = v22;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ovd.d().a();
            Process.setThreadPriority(this.f11072a.b);
            super.run();
        }
    }

    public v22(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "mName");
        this.f11071a = str;
        this.b = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "r");
        return new a(runnable, this, this.f11071a + " - BindSmallCore-" + this.c.getAndIncrement());
    }
}
