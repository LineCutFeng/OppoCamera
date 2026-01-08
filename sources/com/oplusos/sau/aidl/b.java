package com.oplusos.sau.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* loaded from: classes4.dex */
public interface b extends IInterface {

    /* loaded from: classes4.dex */
    public static abstract class a extends Binder implements b {

        /* renamed from: a  reason: collision with root package name */
        private static String f16241a = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1LmFpZGwuSVVwZGF0ZUFwcE9ic2VydmVy".getBytes(StandardCharsets.UTF_8), 2), StandardCharsets.UTF_8);
        static final int b = 1;
        static final int c = 2;
        static final int d = 3;
        static final int e = 4;
        static final int f = 5;
        static final int g = 6;
        static final int h = 7;
        static final int i = 8;
        static final int j = 9;

        /* renamed from: com.oplusos.sau.aidl.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C1068a implements b {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f16242a;

            public C1068a(IBinder iBinder) {
                this.f16242a = iBinder;
            }

            public String a() {
                return a.f16241a;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16242a;
            }

            @Override // com.oplusos.sau.aidl.b
            public void b(String str, long j, long j2, long j3, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    obtain.writeInt(i);
                    this.f16242a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void c(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.f16242a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void d(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.f16242a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void a(String str, int i, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    this.f16242a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void a(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.f16242a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void b(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.f16242a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void a(String str, AppUpdateInfo appUpdateInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    if (appUpdateInfo != null) {
                        obtain.writeInt(1);
                        appUpdateInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f16242a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void a(String str, DataresUpdateInfo dataresUpdateInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    if (dataresUpdateInfo != null) {
                        obtain.writeInt(1);
                        dataresUpdateInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f16242a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplusos.sau.aidl.b
            public void a(String str, long j, long j2, long j3, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f16241a);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    obtain.writeInt(i);
                    this.f16242a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, f16241a);
        }

        public static void b() {
            f16241a = "com.oplusos.sau.aidl.IUpdateAppObserver";
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            String str = f16241a;
            if (i2 != 1598968902) {
                AppUpdateInfo appUpdateInfo = null;
                DataresUpdateInfo dataresUpdateInfo = null;
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(str);
                        a(parcel.readString(), parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(str);
                        a(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(str);
                        String readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            appUpdateInfo = (AppUpdateInfo) AppUpdateInfo.CREATOR.createFromParcel(parcel);
                        }
                        a(readString, appUpdateInfo);
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(str);
                        d(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(str);
                        b(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(str);
                        c(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(str);
                        String readString2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            dataresUpdateInfo = (DataresUpdateInfo) DataresUpdateInfo.CREATOR.createFromParcel(parcel);
                        }
                        a(readString2, dataresUpdateInfo);
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(str);
                        a(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(str);
                        b(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
            } else {
                parcel2.writeString(str);
                return true;
            }
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f16241a);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof b)) {
                return new C1068a(iBinder);
            }
            return (b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void a(String str, int i);

    void a(String str, int i, String str2);

    void a(String str, long j, long j2, long j3, int i);

    void a(String str, AppUpdateInfo appUpdateInfo);

    void a(String str, DataresUpdateInfo dataresUpdateInfo);

    void b(String str, int i);

    void b(String str, long j, long j2, long j3, int i);

    void c(String str, int i);

    void d(String str, int i);
}
