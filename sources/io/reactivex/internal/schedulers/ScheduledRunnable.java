package io.reactivex.internal.schedulers;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.nm5;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes4.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, mm5 {
    static final Object DISPOSED = new Object();
    static final Object DONE = new Object();
    static final int FUTURE_INDEX = 1;
    static final int PARENT_INDEX = 0;
    private static final long serialVersionUID = -6120223772001106981L;
    final Runnable actual;

    public ScheduledRunnable(Runnable runnable, nm5 nm5) {
        super(2);
        this.actual = runnable;
        lazySet(0, nm5);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        while (true) {
            Object obj4 = get(1);
            if (obj4 == DONE || obj4 == (obj3 = DISPOSED)) {
                break;
            } else if (compareAndSet(1, obj4, obj3)) {
                if (obj4 != null) {
                    ((Future) obj4).cancel(true);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == DONE || obj == (obj2 = DISPOSED) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((nm5) obj).delete();
    }

    public boolean isDisposed() {
        Object obj = get(1);
        if (obj == DISPOSED || obj == DONE) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0033 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Runnable r2 = r5.actual     // Catch: all -> 0x0008
            r2.run()     // Catch: all -> 0x0008
            goto L_0x000c
        L_0x0008:
            r2 = move-exception
            com.oplus.aiunit.vision.h8j.a(r2)     // Catch: all -> 0x0034
        L_0x000c:
            java.lang.Object r2 = r5.get(r1)
            java.lang.Object r3 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r2 == r3) goto L_0x0023
            if (r2 == 0) goto L_0x0023
            java.lang.Object r3 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r1 = r5.compareAndSet(r1, r2, r3)
            if (r1 == 0) goto L_0x0023
            com.oplus.aiunit.vision.nm5 r2 = (com.oplus.aiunit.vision.nm5) r2
            r2.delete()
        L_0x0023:
            java.lang.Object r1 = r5.get(r0)
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r1 == r2) goto L_0x0033
            java.lang.Object r2 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r1 = r5.compareAndSet(r0, r1, r2)
            if (r1 == 0) goto L_0x0023
        L_0x0033:
            return
        L_0x0034:
            r2 = move-exception
            java.lang.Object r3 = r5.get(r1)
            java.lang.Object r4 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r3 == r4) goto L_0x004c
            if (r3 == 0) goto L_0x004c
            java.lang.Object r4 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r1 = r5.compareAndSet(r1, r3, r4)
            if (r1 == 0) goto L_0x004c
            com.oplus.aiunit.vision.nm5 r3 = (com.oplus.aiunit.vision.nm5) r3
            r3.delete()
        L_0x004c:
            java.lang.Object r1 = r5.get(r0)
            java.lang.Object r3 = io.reactivex.internal.schedulers.ScheduledRunnable.DISPOSED
            if (r1 == r3) goto L_0x005d
            java.lang.Object r3 = io.reactivex.internal.schedulers.ScheduledRunnable.DONE
            boolean r1 = r5.compareAndSet(r0, r1, r3)
            if (r1 != 0) goto L_0x005d
            goto L_0x004c
        L_0x005d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ScheduledRunnable.run():void");
    }

    public void setFuture(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj != DONE) {
                if (obj == DISPOSED) {
                    future.cancel(true);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }
}
