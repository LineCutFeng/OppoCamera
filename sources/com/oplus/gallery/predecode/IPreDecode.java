package com.oplus.gallery.predecode;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public interface IPreDecode extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.gallery.predecode.IPreDecode";

    /* loaded from: classes10.dex */
    public static class a {
        public static void a(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }

        public static Object b(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    Bundle call(String str, String str2, Bundle bundle);

    Bitmap getBitmap(String str, String str2, long j, int i);

    void onewayCall(String str, String str2, Bundle bundle);

    void setImageInfo(String str, String str2, long j, boolean z);

    /* loaded from: classes10.dex */
    public static abstract class Stub extends Binder implements IPreDecode {
        static final int TRANSACTION_call = 3;
        static final int TRANSACTION_getBitmap = 2;
        static final int TRANSACTION_onewayCall = 4;
        static final int TRANSACTION_setImageInfo = 1;

        /* loaded from: classes10.dex */
        public static class Proxy implements IPreDecode {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.gallery.predecode.IPreDecode
            public Bundle call(String str, String str2, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPreDecode.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    a.a(obtain, bundle, 0);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) a.b(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.gallery.predecode.IPreDecode
            public Bitmap getBitmap(String str, String str2, long j, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPreDecode.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeLong(j);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bitmap) a.b(obtain2, Bitmap.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IPreDecode.DESCRIPTOR;
            }

            @Override // com.oplus.gallery.predecode.IPreDecode
            public void onewayCall(String str, String str2, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPreDecode.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    a.a(obtain, bundle, 0);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.gallery.predecode.IPreDecode
            public void setImageInfo(String str, String str2, long j, boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPreDecode.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeLong(j);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPreDecode.DESCRIPTOR);
        }

        public static IPreDecode asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IPreDecode.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IPreDecode)) {
                return new Proxy(iBinder);
            }
            return (IPreDecode) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPreDecode.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IPreDecode.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                long readLong = parcel.readLong();
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                setImageInfo(readString, readString2, readLong, z);
            } else if (i == 2) {
                Bitmap bitmap = getBitmap(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                parcel2.writeNoException();
                a.a(parcel2, bitmap, 1);
            } else if (i == 3) {
                Bundle call = call(parcel.readString(), parcel.readString(), (Bundle) a.b(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                a.a(parcel2, call, 1);
            } else if (i != 4) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                onewayCall(parcel.readString(), parcel.readString(), (Bundle) a.b(parcel, Bundle.CREATOR));
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes10.dex */
    public static class Default implements IPreDecode {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        public Bundle call(String str, String str2, Bundle bundle) {
            return null;
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        public Bitmap getBitmap(String str, String str2, long j, int i) {
            return null;
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        public void onewayCall(String str, String str2, Bundle bundle) {
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        public void setImageInfo(String str, String str2, long j, boolean z) {
        }
    }
}
