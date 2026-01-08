package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import com.oplus.aiunit.vision.y11;

/* compiled from: OifaceBindUtils.java */
/* loaded from: classes9.dex */
public final class ovd {
    public static final String c = (String) y11.d.d.getValue();
    public static volatile ovd d;

    /* renamed from: a  reason: collision with root package name */
    public volatile IBinder f8242a;
    public final a b = new a();

    /* compiled from: OifaceBindUtils.java */
    /* loaded from: classes9.dex */
    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            kg8.d("OifaceBindUtils", "OifaceProxyUtils binderDied");
            ovd.this.f8242a = null;
        }
    }

    public ovd() {
        c();
    }

    public static synchronized ovd d() {
        ovd ovd;
        synchronized (ovd.class) {
            if (d == null) {
                d = new ovd();
            }
            ovd = d;
        }
        return ovd;
    }

    public final void a() {
        try {
            kg8.K("OifaceBindUtils", "bindTask, " + Thread.currentThread(), null);
            b(2);
        } catch (Throwable th) {
            kg8.K("OifaceBindUtils", "bindTask, t=", th);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0016 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: android.os.Parcel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        Parcel obtain;
        int myTid = Process.myTid();
        IBinder iBinder = this.f8242a;
        Parcel parcel = iBinder;
        if (iBinder == null) {
            IBinder c2 = c();
            parcel = c2;
            if (c2 == null) {
                this.f8242a = null;
                return;
            }
        }
        try {
            parcel = Parcel.obtain();
            obtain = Parcel.obtain();
            try {
                parcel.writeInterfaceToken(c);
                parcel.writeInt(i);
                parcel.writeInt(myTid);
                boolean transact = this.f8242a.transact(7, parcel, obtain, 1);
                kg8.d("OifaceBindUtils", "bindTaskWithOiface: result=" + transact);
            } catch (Exception e) {
                kg8.o("OifaceBindUtils", "bindTaskWithOiface", e);
            }
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public final synchronized IBinder c() {
        try {
            this.f8242a = fzj.a((String) y11.j.f12356a.getValue());
        } catch (Exception e) {
            kg8.o("OifaceBindUtils", "connectOifaceService", e);
        }
        if (this.f8242a != null) {
            try {
                this.f8242a.linkToDeath(this.b, 0);
            } catch (RemoteException unused) {
                this.f8242a = null;
            }
        }
        return this.f8242a;
    }
}
