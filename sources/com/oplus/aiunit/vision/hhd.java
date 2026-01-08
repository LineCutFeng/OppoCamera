package com.oplus.aiunit.vision;

import java.util.concurrent.FutureTask;

/* compiled from: NetTask.java */
/* loaded from: classes9.dex */
public abstract class hhd<T> extends uw1<T> {
    public a b;
    public FutureTask<T> c;

    /* compiled from: NetTask.java */
    /* loaded from: classes9.dex */
    public interface a {
    }

    public void a(boolean z) {
        FutureTask<T> futureTask = this.c;
        if (futureTask != null && !futureTask.isDone()) {
            this.c.cancel(z);
        }
    }

    public abstract pyi b();

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x0000 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.oplus.aiunit.vision.uw1, com.oplus.aiunit.vision.hhd<T>, com.oplus.aiunit.vision.hhd] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.aiunit.vision.hhd] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.oplus.aiunit.vision.ihd] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // java.util.concurrent.Callable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final T call() {
        /*
            r4 = this;
            java.lang.String r0 = r4.f11000a
            com.oplus.aiunit.vision.pyi r1 = r4.b()     // Catch: Exception -> 0x0012, all -> 0x0010
            com.oplus.aiunit.vision.hhd$a r4 = r4.b
            if (r4 == 0) goto L_0x0026
            com.oplus.aiunit.vision.ihd r4 = (com.oplus.aiunit.vision.ihd) r4
            r4.d(r0)
            goto L_0x0026
        L_0x0010:
            r1 = move-exception
            goto L_0x0027
        L_0x0012:
            r1 = move-exception
            java.lang.String r2 = "NetTask"
            java.lang.String r3 = "call"
            com.oplus.aiunit.vision.kg8.o(r2, r3, r1)     // Catch: all -> 0x0010
            com.oplus.aiunit.vision.hhd$a r1 = r4.b
            if (r1 == 0) goto L_0x0025
            com.oplus.aiunit.vision.hhd$a r4 = r4.b
            com.oplus.aiunit.vision.ihd r4 = (com.oplus.aiunit.vision.ihd) r4
            r4.d(r0)
        L_0x0025:
            r1 = 0
        L_0x0026:
            return r1
        L_0x0027:
            com.oplus.aiunit.vision.hhd$a r4 = r4.b
            if (r4 == 0) goto L_0x0030
            com.oplus.aiunit.vision.ihd r4 = (com.oplus.aiunit.vision.ihd) r4
            r4.d(r0)
        L_0x0030:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hhd.call():java.lang.Object");
    }
}
