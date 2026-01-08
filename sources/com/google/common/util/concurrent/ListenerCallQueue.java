package com.google.common.util.concurrent;

import androidx.core.app.NotificationCompat;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.Queues;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* access modifiers changed from: package-private */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@J2ktIncompatible
/* loaded from: classes5.dex */
public final class ListenerCallQueue<L> {
    private static final LazyLogger logger = new LazyLogger(ListenerCallQueue.class);
    private final List<PerListenerQueue<L>> listeners = Collections.synchronizedList(new ArrayList());

    /* loaded from: classes5.dex */
    public interface Event<L> {
        void call(L l);
    }

    /* loaded from: classes5.dex */
    public static final class PerListenerQueue<L> implements Runnable {
        final Executor executor;
        @GuardedBy("this")
        boolean isThreadScheduled;
        final L listener;
        @GuardedBy("this")
        final Queue<Event<L>> waitQueue = Queues.newArrayDeque();
        @GuardedBy("this")
        final Queue<Object> labelQueue = Queues.newArrayDeque();

        public PerListenerQueue(L l, Executor executor) {
            this.listener = (L) Preconditions.checkNotNull(l);
            this.executor = (Executor) Preconditions.checkNotNull(executor);
        }

        public synchronized void add(Event<L> event, Object obj) {
            this.waitQueue.add(event);
            this.labelQueue.add(obj);
        }

        public void dispatch() {
            boolean z;
            synchronized (this) {
                if (!this.isThreadScheduled) {
                    z = true;
                    this.isThreadScheduled = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                try {
                    this.executor.execute(this);
                } catch (Exception e) {
                    synchronized (this) {
                        this.isThreadScheduled = false;
                        ListenerCallQueue.logger.get().log(Level.SEVERE, "Exception while running callbacks for " + this.listener + " on " + this.executor, (Throwable) e);
                        throw e;
                    }
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
            r2.call(r9.listener);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0026, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
            com.google.common.util.concurrent.ListenerCallQueue.logger.get().log(java.util.logging.Level.SEVERE, "Exception while executing callback: " + r9.listener + com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + r3, (java.lang.Throwable) r2);
         */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0060  */
        @Override // java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r9 = this;
            L_0x0000:
                r0 = 0
                r1 = 1
                monitor-enter(r9)     // Catch: all -> 0x005d
                boolean r2 = r9.isThreadScheduled     // Catch: all -> 0x0050
                com.google.common.base.Preconditions.checkState(r2)     // Catch: all -> 0x0050
                java.util.Queue<com.google.common.util.concurrent.ListenerCallQueue$Event<L>> r2 = r9.waitQueue     // Catch: all -> 0x0050
                java.lang.Object r2 = r2.poll()     // Catch: all -> 0x0050
                com.google.common.util.concurrent.ListenerCallQueue$Event r2 = (com.google.common.util.concurrent.ListenerCallQueue.Event) r2     // Catch: all -> 0x0050
                java.util.Queue<java.lang.Object> r3 = r9.labelQueue     // Catch: all -> 0x0050
                java.lang.Object r3 = r3.poll()     // Catch: all -> 0x0050
                if (r2 != 0) goto L_0x001f
                r9.isThreadScheduled = r0     // Catch: all -> 0x0050
                monitor-exit(r9)     // Catch: all -> 0x001c
                return
            L_0x001c:
                r1 = move-exception
                r2 = r0
                goto L_0x0054
            L_0x001f:
                monitor-exit(r9)     // Catch: all -> 0x0050
                L r4 = r9.listener     // Catch: Exception -> 0x0026, all -> 0x005d
                r2.call(r4)     // Catch: Exception -> 0x0026, all -> 0x005d
                goto L_0x0000
            L_0x0026:
                r2 = move-exception
                com.google.common.util.concurrent.LazyLogger r4 = com.google.common.util.concurrent.ListenerCallQueue.access$000()     // Catch: all -> 0x005d
                java.util.logging.Logger r4 = r4.get()     // Catch: all -> 0x005d
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: all -> 0x005d
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x005d
                r6.<init>()     // Catch: all -> 0x005d
                java.lang.String r7 = "Exception while executing callback: "
                r6.append(r7)     // Catch: all -> 0x005d
                L r7 = r9.listener     // Catch: all -> 0x005d
                r6.append(r7)     // Catch: all -> 0x005d
                java.lang.String r7 = " "
                r6.append(r7)     // Catch: all -> 0x005d
                r6.append(r3)     // Catch: all -> 0x005d
                java.lang.String r3 = r6.toString()     // Catch: all -> 0x005d
                r4.log(r5, r3, r2)     // Catch: all -> 0x005d
                goto L_0x0000
            L_0x0050:
                r2 = move-exception
                r8 = r2
                r2 = r1
                r1 = r8
            L_0x0054:
                monitor-exit(r9)     // Catch: all -> 0x005b
                throw r1     // Catch: all -> 0x0056
            L_0x0056:
                r1 = move-exception
                r8 = r2
                r2 = r1
                r1 = r8
                goto L_0x005e
            L_0x005b:
                r1 = move-exception
                goto L_0x0054
            L_0x005d:
                r2 = move-exception
            L_0x005e:
                if (r1 == 0) goto L_0x0068
                monitor-enter(r9)
                r9.isThreadScheduled = r0     // Catch: all -> 0x0065
                monitor-exit(r9)     // Catch: all -> 0x0065
                goto L_0x0068
            L_0x0065:
                r0 = move-exception
                monitor-exit(r9)     // Catch: all -> 0x0065
                throw r0
            L_0x0068:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue.run():void");
        }
    }

    private void enqueueHelper(Event<L> event, Object obj) {
        Preconditions.checkNotNull(event, NotificationCompat.CATEGORY_EVENT);
        Preconditions.checkNotNull(obj, "label");
        synchronized (this.listeners) {
            for (PerListenerQueue<L> perListenerQueue : this.listeners) {
                perListenerQueue.add(event, obj);
            }
        }
    }

    public void addListener(L l, Executor executor) {
        Preconditions.checkNotNull(l, "listener");
        Preconditions.checkNotNull(executor, "executor");
        this.listeners.add(new PerListenerQueue<>(l, executor));
    }

    public void dispatch() {
        for (int i = 0; i < this.listeners.size(); i++) {
            this.listeners.get(i).dispatch();
        }
    }

    public void enqueue(Event<L> event) {
        enqueueHelper(event, event);
    }

    public void enqueue(Event<L> event, String str) {
        enqueueHelper(event, str);
    }
}
