package com.baidu.mapframework.open.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: IMapOpenService.java */
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* compiled from: IMapOpenService.java */
    /* renamed from: com.baidu.mapframework.open.aidl.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0022a extends Binder implements a {

        /* compiled from: IMapOpenService.java */
        /* renamed from: com.baidu.mapframework.open.aidl.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0023a implements a {

            /* renamed from: a  reason: collision with root package name */
            public static a f868a;
            private IBinder b;

            public C0023a(IBinder iBinder) {
                this.b = iBinder;
            }

            @Override // com.baidu.mapframework.open.aidl.a
            public void a(b bVar) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IMapOpenService");
                    if (bVar != null) {
                        iBinder = bVar.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.b.transact(1, obtain, obtain2, 0) || AbstractBinderC0022a.a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC0022a.a().a(bVar);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.b;
            }
        }

        public static a a() {
            return C0023a.f868a;
        }

        public static a b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.baidu.mapframework.open.aidl.IMapOpenService");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof a)) {
                return new C0023a(iBinder);
            }
            return (a) queryLocalInterface;
        }
    }

    void a(b bVar);
}
