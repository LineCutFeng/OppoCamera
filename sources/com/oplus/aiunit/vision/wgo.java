package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.aiunit.vision.rgo;
import s_a.s_a.s_a.s_b;

/* compiled from: StdIDHelper.java */
/* loaded from: classes11.dex */
public final class wgo extends aho {

    /* compiled from: StdIDHelper.java */
    /* loaded from: classes11.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            wgo.this.f1936a = s_b.s_a.s_a(iBinder);
            try {
                iBinder.linkToDeath(wgo.this.j, 0);
            } catch (RemoteException e) {
                d65.d("1076", e);
            } catch (Exception e2) {
                d65.d("1077", e2);
            }
            synchronized (wgo.this.d) {
                wgo.this.d.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            wgo.this.f1936a = null;
        }
    }

    /* compiled from: StdIDHelper.java */
    /* loaded from: classes11.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final wgo f11690a = new wgo();
    }

    public wgo() {
        this.e = new a();
    }

    @Override // com.oplus.aiunit.vision.aho
    public final Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.stdid", "com.oplus.stdid.IdentifyService"));
        intent.setAction("action.com.oplus.stdid.ID_SERVICE");
        return intent;
    }

    @Override // com.oplus.aiunit.vision.aho
    public final void b(Context context, String str, String str2) {
        rgo.a.f9478a.b(context, str, str2);
    }

    @Override // com.oplus.aiunit.vision.aho
    public final boolean d(String str) {
        return rgo.a.f9478a.d(str);
    }

    @Override // com.oplus.aiunit.vision.aho
    public final boolean e(String str) {
        return rgo.a.f9478a.f(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.aho
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String f(java.lang.String r3) {
        /*
            r2 = this;
            android.os.IInterface r0 = r2.f1936a     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            s_a.s_a.s_a.s_b r0 = (s_a.s_a.s_a.s_b) r0     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            java.lang.String r1 = r2.b     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            java.lang.String r2 = r2.c     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            java.lang.String r2 = r0.s_b(r1, r2, r3)     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            return r2
        L_0x000d:
            r2 = move-exception
            java.lang.String r0 = "1081"
            com.oplus.aiunit.vision.d65.d(r0, r2)
            goto L_0x001a
        L_0x0014:
            r2 = move-exception
            java.lang.String r0 = "1080"
            com.oplus.aiunit.vision.d65.d(r0, r2)
        L_0x001a:
            java.lang.String r2 = "OUID_STATUS"
            if (r3 != r2) goto L_0x0021
            java.lang.String r2 = "FALSE"
            goto L_0x0023
        L_0x0021:
            java.lang.String r2 = ""
        L_0x0023:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wgo.f(java.lang.String):java.lang.String");
    }
}
