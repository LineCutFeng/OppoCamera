package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* compiled from: BinderCache.java */
/* loaded from: classes5.dex */
public final class y22 {
    public static volatile y22 b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f12367a = new HashMap();

    public static y22 a() {
        if (b == null) {
            synchronized (y22.class) {
                if (b == null) {
                    b = new y22();
                }
            }
        }
        return b;
    }

    public final void b(String str, IBinder iBinder) {
        this.f12367a.put(str, iBinder);
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient(str) { // from class: com.oplus.aiunit.vision.x22
                public final /* synthetic */ String b;

                {
                    this.b = r2;
                }

                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    HashMap hashMap = y22.this.f12367a;
                    String str2 = this.b;
                    hashMap.remove(str2);
                    o0c.b("Epona->BinderCache", "unregister cached binder： " + str2, new Object[0]);
                }
            }, 0);
        } catch (RemoteException e) {
            String obj = e.toString();
            if (o0c.f7858a) {
                if (obj == null) {
                    obj = "";
                }
                Log.w("Epona->BinderCache", obj);
            }
        }
    }
}
