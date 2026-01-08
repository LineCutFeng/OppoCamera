package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.aiunit.vision.ygo;
import s_a.s_a.s_a.s_a;

/* compiled from: IDHelper.java */
/* loaded from: classes3.dex */
public final class zgo extends aho {

    /* compiled from: IDHelper.java */
    /* loaded from: classes3.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            zgo.this.f1936a = s_a.AbstractBinderC1078s_a.s_a(iBinder);
            try {
                iBinder.linkToDeath(zgo.this.j, 0);
            } catch (RemoteException e) {
                d65.d("1028", e);
            } catch (Exception e2) {
                d65.d("1067", e2);
            }
            synchronized (zgo.this.d) {
                zgo.this.d.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            zgo.this.f1936a = null;
        }
    }

    /* compiled from: IDHelper.java */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final zgo f12994a = new zgo();
    }

    public zgo() {
        this.e = new a();
    }

    @Override // com.oplus.aiunit.vision.aho
    public final Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(ugo.b("Y29tLmhleXRhcC5vcGVuaWQ="), ugo.b("Y29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl")));
        intent.setAction(ugo.b("YWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ=="));
        return intent;
    }

    @Override // com.oplus.aiunit.vision.aho
    public final void b(Context context, String str, String str2) {
        ygo.a.f12553a.b(context, str, str2);
    }

    @Override // com.oplus.aiunit.vision.aho
    public final boolean d(String str) {
        return ygo.a.f12553a.d(str);
    }

    @Override // com.oplus.aiunit.vision.aho
    public final boolean e(String str) {
        return ygo.a.f12553a.f(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.aho
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String f(java.lang.String r3) {
        /*
            r2 = this;
            android.os.IInterface r0 = r2.f1936a     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            s_a.s_a.s_a.s_a r0 = (s_a.s_a.s_a.s_a) r0     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            java.lang.String r1 = r2.b     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            java.lang.String r2 = r2.c     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            java.lang.String r2 = r0.s_a(r1, r2, r3)     // Catch: NullPointerException -> 0x0014, Exception -> 0x000d
            return r2
        L_0x000d:
            r2 = move-exception
            java.lang.String r0 = "1070"
            com.oplus.aiunit.vision.d65.d(r0, r2)
            goto L_0x001a
        L_0x0014:
            r2 = move-exception
            java.lang.String r0 = "1027"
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zgo.f(java.lang.String):java.lang.String");
    }
}
