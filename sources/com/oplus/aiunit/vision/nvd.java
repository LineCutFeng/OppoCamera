package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;

/* compiled from: OifaceBindUtils.java */
/* loaded from: classes6.dex */
public final class nvd {
    public static nvd c;

    /* renamed from: a  reason: collision with root package name */
    public IBinder f7791a = null;
    public final a b = new a();

    /* compiled from: OifaceBindUtils.java */
    /* loaded from: classes6.dex */
    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            nvd.this.f7791a = null;
        }
    }

    public nvd() {
        a();
    }

    public static synchronized nvd b() {
        nvd nvd;
        synchronized (nvd.class) {
            if (c == null) {
                synchronized (nvd.class) {
                    if (c == null) {
                        c = new nvd();
                    }
                }
            }
            nvd = c;
        }
        return nvd;
    }

    public final IBinder a() {
        IBinder iBinder = (IBinder) tr4.g("android.os.ServiceManager", "checkService", new Class[]{String.class}, new Object[]{"oplusoiface"});
        this.f7791a = iBinder;
        if (iBinder == null) {
            this.f7791a = (IBinder) tr4.g("android.os.ServiceManager", "checkService", new Class[]{String.class}, new Object[]{"oiface"});
        }
        IBinder iBinder2 = this.f7791a;
        if (iBinder2 != null) {
            try {
                iBinder2.linkToDeath(this.b, 0);
            } catch (RemoteException unused) {
                this.f7791a = null;
            }
        }
        return this.f7791a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x000e */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: android.os.Parcel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(boolean z) {
        Parcel obtain;
        String str;
        int i;
        IBinder iBinder = this.f7791a;
        Parcel parcel = iBinder;
        if (iBinder == null) {
            IBinder a2 = a();
            parcel = a2;
            if (a2 == null) {
                this.f7791a = null;
                return;
            }
        }
        try {
            parcel = Parcel.obtain();
            obtain = Parcel.obtain();
            int myTid = Process.myTid();
            try {
                if (b7d.b()) {
                    str = "com.oplus.oiface.IOIfaceService";
                } else {
                    str = b7d.a("com.%s.oiface.IOIfaceService");
                }
                parcel.writeInterfaceToken(str);
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                parcel.writeInt(i);
                parcel.writeInt(myTid);
                this.f7791a.transact(7, parcel, obtain, 1);
            } catch (Exception e) {
                this.f7791a = null;
                e.printStackTrace();
            }
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
