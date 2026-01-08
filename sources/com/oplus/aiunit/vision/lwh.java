package com.oplus.aiunit.vision;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: PriorityThreadFactory.kt */
/* loaded from: classes9.dex */
public final class lwh implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final String f6947a;
    public final int b;
    public final AtomicInteger c = new AtomicInteger();

    /* compiled from: PriorityThreadFactory.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ lwh f6948a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Runnable runnable, lwh lwh, String str) {
            super(runnable, str);
            this.f6948a = lwh;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(this.f6948a.b);
            super.run();
        }
    }

    public lwh(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f6947a = str;
        this.b = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "r");
        return new a(runnable, this, this.f6947a + Soundex.SILENT_MARKER + this.c.getAndIncrement());
    }
}
