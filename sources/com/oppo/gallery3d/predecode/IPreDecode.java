package com.oppo.gallery3d.predecode;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public interface IPreDecode extends IInterface {
    public static final String DESCRIPTOR = "com.oppo.gallery3d.predecode.IPreDecode";

    Bitmap getBitmap(String str, String str2, long j, int i);

    void setImageInfo(String str, String str2, long j, boolean z);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IPreDecode {
        static final int TRANSACTION_getBitmap = 2;
        static final int TRANSACTION_setImageInfo = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IPreDecode {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oppo.gallery3d.predecode.IPreDecode
            public Bitmap getBitmap(String str, String str2, long j, int i) {
                Object obj;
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
                    Parcelable.Creator creator = Bitmap.CREATOR;
                    if (obtain2.readInt() != 0) {
                        obj = creator.createFromParcel(obtain2);
                    } else {
                        obj = null;
                    }
                    return (Bitmap) obj;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IPreDecode.DESCRIPTOR;
            }

            @Override // com.oppo.gallery3d.predecode.IPreDecode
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
            } else if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Bitmap bitmap = getBitmap(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                parcel2.writeNoException();
                if (bitmap != null) {
                    parcel2.writeInt(1);
                    bitmap.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Default implements IPreDecode {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oppo.gallery3d.predecode.IPreDecode
        public Bitmap getBitmap(String str, String str2, long j, int i) {
            return null;
        }

        @Override // com.oppo.gallery3d.predecode.IPreDecode
        public void setImageInfo(String str, String str2, long j, boolean z) {
        }
    }
}
