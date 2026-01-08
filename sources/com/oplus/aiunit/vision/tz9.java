package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.aiunit.vision.y11;

/* compiled from: HoraeProxyUtil.java */
/* loaded from: classes9.dex */
public final class tz9 {
    public static final String c = (String) y11.d.e.getValue();
    public static final String d = (String) l21.f6589a.getValue();
    public static final int e = fo7.j("persist.sys.horae.enable", 1);
    public static tz9 f = new tz9();

    /* renamed from: a  reason: collision with root package name */
    public IBinder f10590a;
    public final a b = new a();

    /* compiled from: HoraeProxyUtil.java */
    /* loaded from: classes9.dex */
    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            kg8.d("HoraeProxyUtil", "HoraeProxyUtils binderDied");
            tz9.this.f10590a = null;
        }
    }

    public tz9() {
        a();
    }

    public final synchronized IBinder a() {
        try {
            this.f10590a = fzj.a(d);
            kg8.e("HoraeProxyUtil", "connectHoraeService: mRemote=" + this.f10590a, null);
        } catch (Exception e2) {
            kg8.o("HoraeProxyUtil", "connectHoraeService: ", e2);
        }
        IBinder iBinder = this.f10590a;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.b, 0);
            } catch (RemoteException unused) {
                this.f10590a = null;
            }
        }
        return this.f10590a;
    }
}
