package com.baidu.mshield.x0.k;

import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.x0.d.b;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x0.j.a;

/* compiled from: ReceiverProcessCenter.java */
/* loaded from: classes.dex */
public class a {

    /* compiled from: ReceiverProcessCenter.java */
    /* renamed from: com.baidu.mshield.x0.k.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0044a implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f1010a;

        public C0044a(Context context) {
            this.f1010a = context;
        }

        @Override // com.baidu.mshield.x0.j.a.b
        public void a(int i) {
            b.a(this.f1010a, (com.baidu.mshield.x0.l.a) null);
            com.baidu.mshield.x0.c.a.a(this.f1010a);
        }
    }

    public static void a(Context context, Intent intent) {
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003e A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x0006, B:10:0x001d, B:13:0x0027, B:20:0x0037, B:21:0x003e), top: B:25:0x0006 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "secac="
            if (r4 != 0) goto L_0x0006
            return
        L_0x0006:
            java.lang.String r0 = r0.concat(r4)     // Catch: all -> 0x0042
            com.baidu.mshield.b.c.a.b(r0)     // Catch: all -> 0x0042
            int r0 = r4.hashCode()     // Catch: all -> 0x0042
            r1 = 1083937949(0x409b949d, float:4.8618913)
            r2 = 1
            if (r0 == r1) goto L_0x0027
            r1 = 1278732294(0x4c37e806, float:4.8209944E7)
            if (r0 == r1) goto L_0x001d
            goto L_0x0031
        L_0x001d:
            java.lang.String r0 = "com.baidu.mshield.x0.detect.app.fr"
            boolean r4 = r4.equals(r0)     // Catch: all -> 0x0042
            if (r4 == 0) goto L_0x0031
            r4 = r2
            goto L_0x0032
        L_0x0027:
            java.lang.String r0 = "com.baidu.mshield.x0.timer.pp.action"
            boolean r4 = r4.equals(r0)     // Catch: all -> 0x0042
            if (r4 == 0) goto L_0x0031
            r4 = 0
            goto L_0x0032
        L_0x0031:
            r4 = -1
        L_0x0032:
            if (r4 == 0) goto L_0x003e
            if (r4 == r2) goto L_0x0037
            goto L_0x0046
        L_0x0037:
            com.baidu.mshield.x0.c.c.a(r3)     // Catch: all -> 0x0042
            com.baidu.mshield.x0.d.b.c(r3)     // Catch: all -> 0x0042
            goto L_0x0046
        L_0x003e:
            a(r3)     // Catch: all -> 0x0042
            goto L_0x0046
        L_0x0042:
            r3 = move-exception
            com.baidu.mshield.x0.d.d.a(r3)
        L_0x0046:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.k.a.a(android.content.Context, java.lang.String):void");
    }

    public static void a(Context context) {
        try {
            com.baidu.mshield.x0.j.a.a(context).a((a.b) new C0044a(context), true);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
