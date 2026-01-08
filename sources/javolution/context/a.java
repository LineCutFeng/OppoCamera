package javolution.context;

import com.oplus.aiunit.vision.awc;
import com.oplus.aiunit.vision.ngi;
import com.oplus.aiunit.vision.wmi;
import javolution.context.ConcurrentContext;

/* compiled from: ConcurrentThread.java */
/* loaded from: classes4.dex */
public final class a extends ngi {
    public static int g;
    public static final wmi.c.d h = wmi.f11764a.h("java.lang.Thread.setName(String)");
    public static final wmi.c.d i = wmi.f11764a.h("java.lang.Thread.setDaemon(boolean)");

    /* renamed from: a  reason: collision with root package name */
    public volatile Runnable f16348a;
    public awc b;
    public int c;
    public ConcurrentContext.d d;
    public final String e;
    public Thread f;

    public a() {
        int i2;
        StringBuilder sb = new StringBuilder("ConcurrentThread-");
        synchronized (this) {
            i2 = g;
            g = i2 + 1;
        }
        sb.append(i2);
        String sb2 = sb.toString();
        this.e = sb2;
        wmi.c.d dVar = h;
        if (dVar != null) {
            dVar.c(this, sb2);
        }
        wmi.c.d dVar2 = i;
        if (dVar2 != null) {
            dVar2.c(this, Boolean.TRUE);
        }
    }

    public final Thread a() {
        Thread thread = this.f;
        if (thread instanceof a) {
            return ((a) thread).a();
        }
        return thread;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [javolution.context.ConcurrentContext$d, java.lang.Thread, java.lang.Runnable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // java.lang.Thread, java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
        L_0x0001:
            java.lang.Runnable r0 = r4.f16348a     // Catch: InterruptedException -> 0x004b, all -> 0x0049
            if (r0 != 0) goto L_0x0009
            r4.wait()     // Catch: InterruptedException -> 0x004b, all -> 0x0049
            goto L_0x0001
        L_0x0009:
            monitor-exit(r4)     // Catch: all -> 0x0049
            r0 = 0
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: all -> 0x002a
            int r2 = r1.getPriority()     // Catch: all -> 0x002a
            int r3 = r4.c     // Catch: all -> 0x002a
            if (r2 == r3) goto L_0x001a
            r1.setPriority(r3)     // Catch: all -> 0x002a
        L_0x001a:
            javolution.context.ConcurrentContext$d r1 = r4.d     // Catch: all -> 0x002a
            r1.started()     // Catch: all -> 0x002a
            com.oplus.aiunit.vision.awc r1 = r4.b     // Catch: all -> 0x002a
            java.lang.Runnable r2 = r4.f16348a     // Catch: all -> 0x002a
            r1.getClass()     // Catch: all -> 0x002a
            r2.run()     // Catch: all -> 0x002a
            goto L_0x0030
        L_0x002a:
            r1 = move-exception
            javolution.context.ConcurrentContext$d r2 = r4.d     // Catch: all -> 0x003c
            r2.error(r1)     // Catch: all -> 0x003c
        L_0x0030:
            javolution.context.ConcurrentContext$d r1 = r4.d
            r1.completed()
            r4.f = r0
            r4.d = r0
            r4.f16348a = r0
            goto L_0x0000
        L_0x003c:
            r1 = move-exception
            javolution.context.ConcurrentContext$d r2 = r4.d
            r2.completed()
            r4.f = r0
            r4.d = r0
            r4.f16348a = r0
            throw r1
        L_0x0049:
            r0 = move-exception
            goto L_0x0052
        L_0x004b:
            r0 = move-exception
            javolution.context.ConcurrentException r1 = new javolution.context.ConcurrentException     // Catch: all -> 0x0049
            r1.<init>(r0)     // Catch: all -> 0x0049
            throw r1     // Catch: all -> 0x0049
        L_0x0052:
            monitor-exit(r4)     // Catch: all -> 0x0049
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: javolution.context.a.run():void");
    }

    @Override // java.lang.Thread, java.lang.Object
    public final String toString() {
        return this.e + " from " + a();
    }
}
