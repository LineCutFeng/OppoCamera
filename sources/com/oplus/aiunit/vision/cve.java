package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadPoolExecutor;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PauseableThreadPoolExecutor.kt */
/* loaded from: classes9.dex */
public final class cve extends ThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f3006a = 0;

    public cve() {
        throw null;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public cve(int r10, int r11, java.util.concurrent.TimeUnit r12, java.util.concurrent.PriorityBlockingQueue r13, com.oplus.aiunit.vision.g45 r14) {
        /*
            r9 = this;
            r3 = 30
            java.lang.String r0 = "timeUnit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r1 = "blockingQueue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            java.lang.String r2 = "threadFactory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r2)
            com.oplus.aiunit.vision.bve r8 = new com.oplus.aiunit.vision.bve
            r8.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r2)
            java.lang.String r0 = "rejectedExecutionHandler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r0.<init>(r1, r2, r3, r5, r6, r7, r8)
            java.util.concurrent.locks.ReentrantLock r9 = new java.util.concurrent.locks.ReentrantLock
            r9.<init>()
            java.util.concurrent.locks.Condition r9 = r9.newCondition()
            java.lang.String r10 = "newCondition(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cve.<init>(int, int, java.util.concurrent.TimeUnit, java.util.concurrent.PriorityBlockingQueue, com.oplus.aiunit.vision.g45):void");
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        qi8.g();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        Long l;
        StringBuilder sb = new StringBuilder("PauseableThread.");
        String str = null;
        if (thread != null) {
            l = Long.valueOf(thread.getId());
        } else {
            l = null;
        }
        sb.append(l);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        if (runnable != null) {
            str = runnable.getClass().getSimpleName();
        }
        sb.append(str);
        qi8.d(sb.toString());
    }
}
