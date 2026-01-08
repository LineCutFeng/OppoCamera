package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ComponentCenter.kt */
/* loaded from: classes10.dex */
public final class tn4 {

    /* renamed from: a */
    public final ReentrantReadWriteLock f10427a = new ReentrantReadWriteLock();
    public final HashMap<String, xn4> b = new HashMap<>();

    /* compiled from: ComponentCenter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Class<T> $clazz;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<T> cls) {
            super(0);
            this.$clazz = cls;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getComponent: router name <" + this.$clazz.getName() + "> does not exist";
        }
    }

    public final void a(xn4 xn4) {
        int i;
        Intrinsics.checkNotNullParameter(xn4, "componentMeta");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10427a;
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
            this.b.put(xn4.f12195a, xn4);
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> T b(java.lang.Class<T> r6, com.oplus.aiunit.vision.gaa r7) {
        /*
            r5 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.isInterface()
            if (r0 == 0) goto L_0x0094
            java.lang.String r0 = r6.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r5.f10427a
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()
            r1.lock()
            java.util.HashMap<java.lang.String, com.oplus.aiunit.vision.xn4> r5 = r5.b     // Catch: all -> 0x008f
            java.lang.Object r5 = r5.get(r0)     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.xn4 r5 = (com.oplus.aiunit.vision.xn4) r5     // Catch: all -> 0x008f
            r0 = 0
            if (r5 == 0) goto L_0x0066
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x003e
            java.lang.String r5 = r5.b     // Catch: all -> 0x008f
            if (r5 == 0) goto L_0x0038
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: all -> 0x003e
            goto L_0x0039
        L_0x0038:
            r5 = r0
        L_0x0039:
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x003e
            goto L_0x0049
        L_0x003e:
            r5 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x008f
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)     // Catch: all -> 0x008f
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x008f
        L_0x0049:
            java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r5)     // Catch: all -> 0x008f
            if (r2 == 0) goto L_0x0056
            java.lang.String r3 = "ComponentMeta"
            java.lang.String r4 = "getClass: "
            com.oplus.aiunit.vision.kg8.o(r3, r4, r2)     // Catch: all -> 0x008f
        L_0x0056:
            boolean r2 = kotlin.Result.m105isFailureimpl(r5)     // Catch: all -> 0x008f
            if (r2 == 0) goto L_0x005d
            r5 = r0
        L_0x005d:
            java.lang.Class r5 = (java.lang.Class) r5     // Catch: all -> 0x008f
            if (r5 == 0) goto L_0x0066
            java.lang.Object r5 = com.oplus.aiunit.vision.v7i.a(r5, r7)     // Catch: all -> 0x008f
            goto L_0x0067
        L_0x0066:
            r5 = r0
        L_0x0067:
            if (r5 != 0) goto L_0x006a
            r5 = r0
        L_0x006a:
            r1.unlock()
            if (r5 != 0) goto L_0x008e
            com.oplus.aiunit.vision.tn4$a r5 = new com.oplus.aiunit.vision.tn4$a
            r5.<init>(r6)
            r7 = 4
            java.lang.String r1 = "Component"
            r2 = 3
            com.oplus.aiunit.vision.kg8.s(r1, r2, r0, r5, r7)
            java.lang.ClassLoader r5 = r6.getClassLoader()
            r7 = 1
            java.lang.Class[] r7 = new java.lang.Class[r7]
            r0 = 0
            r7[r0] = r6
            com.oplus.aiunit.vision.ja5 r6 = new com.oplus.aiunit.vision.ja5
            r6.<init>()
            java.lang.Object r5 = java.lang.reflect.Proxy.newProxyInstance(r5, r7, r6)
        L_0x008e:
            return r5
        L_0x008f:
            r5 = move-exception
            r1.unlock()
            throw r5
        L_0x0094:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "param class <"
            r7.<init>(r0)
            r7.append(r6)
            java.lang.String r6 = "> must be a interface"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tn4.b(java.lang.Class, com.oplus.aiunit.vision.gaa):java.lang.Object");
    }
}
