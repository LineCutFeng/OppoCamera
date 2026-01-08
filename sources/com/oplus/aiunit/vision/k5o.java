package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WorkSession.kt */
@SourceDebugExtension({"SMAP\nWorkSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkSession.kt\ncom/oplus/support/dmp/aiask/work/WorkSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,287:1\n1855#2,2:288\n1855#2,2:290\n1855#2,2:292\n*S KotlinDebug\n*F\n+ 1 WorkSession.kt\ncom/oplus/support/dmp/aiask/work/WorkSession\n*L\n62#1:288,2\n73#1:290,2\n100#1:292,2\n*E\n"})
/* loaded from: classes8.dex */
public final class k5o {

    /* renamed from: a  reason: collision with root package name */
    public final String f6163a;
    public final int b;
    public final int c;
    public final ReentrantReadWriteLock d;
    public final b e;
    public final LinkedList f;
    public final AtomicInteger g;

    /* compiled from: WorkSession.kt */
    /* loaded from: classes8.dex */
    public static final class a extends b {

        /* renamed from: a  reason: collision with root package name */
        public final ThreadPoolExecutor f6164a;

        /* compiled from: WorkSession.kt */
        /* renamed from: com.oplus.aiunit.vision.k5o$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class ThreadFactoryC0284a implements ThreadFactory {

            /* renamed from: a  reason: collision with root package name */
            public final String f6165a = IMediaFormat.KEY_PRIORITY;
            public final int b = 10;
            public final AtomicInteger c = new AtomicInteger();

            /* compiled from: WorkSession.kt */
            /* renamed from: com.oplus.aiunit.vision.k5o$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0285a extends Thread {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ThreadFactoryC0284a f6166a;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0285a(Runnable runnable, ThreadFactoryC0284a aVar, String str) {
                    super(runnable, str);
                    this.f6166a = aVar;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    Process.setThreadPriority(this.f6166a.b);
                    super.run();
                }
            }

            public ThreadFactoryC0284a() {
                Intrinsics.checkNotNullParameter(IMediaFormat.KEY_PRIORITY, "name");
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "r");
                int andIncrement = this.c.getAndIncrement();
                return new C0285a(runnable, this, this.f6165a + "-" + andIncrement);
            }
        }

        public a(int i) {
            this.f6164a = new ThreadPoolExecutor(i, i, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0284a());
        }

        @Override // com.oplus.aiunit.vision.k5o.b
        public final void a(s5o s5o) {
            Intrinsics.checkNotNullParameter(s5o, "runnable");
            this.f6164a.submit(s5o);
        }
    }

    /* compiled from: WorkSession.kt */
    /* loaded from: classes8.dex */
    public static abstract class b {
        public abstract void a(s5o s5o);
    }

    /* compiled from: WorkSession.kt */
    /* loaded from: classes8.dex */
    public static final class c extends b {

        /* renamed from: a  reason: collision with root package name */
        public final Handler f6167a = new Handler(Looper.getMainLooper());

        public c(int i) {
        }

        @Override // com.oplus.aiunit.vision.k5o.b
        public final void a(s5o s5o) {
            Intrinsics.checkNotNullParameter(s5o, "runnable");
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                s5o.run();
            } else {
                this.f6167a.post(s5o);
            }
        }
    }

    /* compiled from: WorkSession.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ s5o<R> $worker;
        final /* synthetic */ k5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(k5o k5o, s5o<R> s5o) {
            super(0);
            this.this$0 = k5o;
            this.$worker = s5o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            int size = this.this$0.f.size();
            k5o k5o = this.this$0;
            AtomicInteger atomicInteger = k5o.g;
            Object obj = this.$worker;
            return "submit:remaining size=" + size + ",runningSize=" + atomicInteger + ",limitSize=" + k5o.b + ", offerWork=" + obj;
        }
    }

    /* compiled from: WorkSession.kt */
    /* loaded from: classes8.dex */
    public static final class e implements m5o<R> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k5o f6168a;

        public e(k5o k5o) {
            this.f6168a = k5o;
        }

        @Override // com.oplus.aiunit.vision.m5o
        public final void a(s5o<R> s5o) {
            Intrinsics.checkNotNullParameter(s5o, "worker");
            k5o k5o = this.f6168a;
            k5o.g.decrementAndGet();
            k5o.c();
        }
    }

    /* compiled from: WorkSession.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ k5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(k5o k5o) {
            super(0);
            this.this$0 = k5o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cfi.a("tryPollWork:runningSize = ", this.this$0.g.get(), ",limitSize=", this.this$0.b);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0058, code lost:
        if (kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(r4), 8) > 0) goto L_0x005a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k5o(java.lang.String r4, int r5, int r6, int r7, int r8) {
        /*
            r3 = this;
            r0 = r8 & 2
            r1 = -1
            if (r0 == 0) goto L_0x0006
            r5 = r1
        L_0x0006:
            r0 = r8 & 4
            r2 = 0
            if (r0 == 0) goto L_0x000c
            r6 = r2
        L_0x000c:
            r0 = 8
            r8 = r8 & r0
            if (r8 == 0) goto L_0x0012
            r7 = r2
        L_0x0012:
            java.lang.String r8 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r8)
            r3.<init>()
            r3.f6163a = r4
            r3.b = r5
            r3.c = r7
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = new java.util.concurrent.locks.ReentrantReadWriteLock
            r4.<init>()
            r3.d = r4
            java.util.LinkedList r4 = new java.util.LinkedList
            r4.<init>()
            r3.f = r4
            if (r5 != r1) goto L_0x005d
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            int r4 = r4.availableProcessors()
            int r4 = r4 + -2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r7 = 5
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            int r5 = kotlin.comparisons.ComparisonsKt.compareValues(r5, r8)
            if (r5 >= 0) goto L_0x004c
            r0 = r7
            goto L_0x005a
        L_0x004c:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            int r5 = kotlin.comparisons.ComparisonsKt.compareValues(r5, r7)
            if (r5 <= 0) goto L_0x005b
        L_0x005a:
            r4 = r0
        L_0x005b:
            r3.b = r4
        L_0x005d:
            int r4 = r3.b
            if (r6 == 0) goto L_0x0070
            r5 = 1
            if (r6 == r5) goto L_0x006a
            com.oplus.aiunit.vision.k5o$a r5 = new com.oplus.aiunit.vision.k5o$a
            r5.<init>(r4)
            goto L_0x0075
        L_0x006a:
            com.oplus.aiunit.vision.k5o$c r5 = new com.oplus.aiunit.vision.k5o$c
            r5.<init>(r4)
            goto L_0x0075
        L_0x0070:
            com.oplus.aiunit.vision.k5o$a r5 = new com.oplus.aiunit.vision.k5o$a
            r5.<init>(r4)
        L_0x0075:
            r3.e = r5
            java.util.concurrent.atomic.AtomicInteger r4 = new java.util.concurrent.atomic.AtomicInteger
            r4.<init>(r2)
            r3.g = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k5o.<init>(java.lang.String, int, int, int, int):void");
    }

    public final void a() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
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
        LinkedList<s5o> linkedList = this.f;
        try {
            for (s5o s5o : linkedList) {
                s5o.a();
            }
            linkedList.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final <R> void b(String str, dcb<R> dcb, icb<R> icb) {
        int i;
        Intrinsics.checkNotNullParameter(str, "workName");
        Intrinsics.checkNotNullParameter(dcb, "job");
        Intrinsics.checkNotNullParameter(icb, "jobFinishListener");
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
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
            s5o s5o = new s5o(str, dcb, icb, new e(this));
            this.f.offer(s5o);
            Logger.d("WorkSession", new d(this, s5o), new Object[0]);
            Unit unit = Unit.INSTANCE;
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            c();
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void c() {
        int i;
        s5o s5o;
        Logger.d("WorkSession", new f(this), new Object[0]);
        for (int i2 = 0; i2 < 2; i2++) {
            AtomicInteger atomicInteger = this.g;
            int i3 = atomicInteger.get();
            int i4 = this.b;
            if (i3 < i4) {
                s5o s5o2 = null;
                if (atomicInteger.get() < i4) {
                    ReentrantReadWriteLock reentrantReadWriteLock = this.d;
                    ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                        i = reentrantReadWriteLock.getReadHoldCount();
                    } else {
                        i = 0;
                    }
                    for (int i5 = 0; i5 < i; i5++) {
                        readLock.unlock();
                    }
                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                    writeLock.lock();
                    try {
                        if (atomicInteger.get() < i4) {
                            LinkedList linkedList = this.f;
                            int i6 = this.c;
                            if (i6 == 0) {
                                s5o = (s5o) linkedList.poll();
                            } else if (i6 == 1) {
                                s5o = (s5o) linkedList.pollLast();
                            } else {
                                s5o = (s5o) linkedList.poll();
                            }
                            if (s5o != null) {
                                Logger.d("WorkSession", new l5o(this, s5o), new Object[0]);
                                s5o2 = s5o;
                            }
                        }
                        int i7 = 0;
                    } finally {
                        for (int i8 = 0; i8 < i; i8++) {
                            readLock.lock();
                        }
                        writeLock.unlock();
                    }
                }
                if (s5o2 != null) {
                    atomicInteger.incrementAndGet();
                    this.e.a(s5o2);
                }
            }
        }
    }

    public final String toString() {
        StringBuilder a2 = be8.a("size", this.f.size(), ",name=");
        a2.append(this.f6163a);
        return a2.toString();
    }
}
