package com.oplus.aiunit.vision;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GStartupConfig.kt */
/* loaded from: classes9.dex */
public final class li8 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f6780a;
    public static final Lazy b;
    public static final Lazy c;

    /* compiled from: GStartupConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ThreadPoolExecutor> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ThreadPoolExecutor invoke() {
            int i = li8.f6780a;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            int i2 = li8.f6780a;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 10, timeUnit, linkedBlockingQueue, (ThreadFactory) li8.b.getValue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return threadPoolExecutor;
        }
    }

    /* compiled from: GStartupConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        /* compiled from: GStartupConfig.kt */
        /* loaded from: classes9.dex */
        public static final class a implements ThreadFactory {

            /* renamed from: a  reason: collision with root package name */
            public final AtomicInteger f6781a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "r");
                return new Thread(runnable, "GStartup#" + this.f6781a.getAndIncrement());
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    static {
        int i;
        boolean z = bi8.f2380a;
        if (!z || !z) {
            i = 4;
        } else {
            i = ((Number) ci8.b2.getValue()).intValue();
        }
        f6780a = i;
        b = LazyKt.lazy(b.INSTANCE);
        c = LazyKt.lazy(a.INSTANCE);
    }
}
