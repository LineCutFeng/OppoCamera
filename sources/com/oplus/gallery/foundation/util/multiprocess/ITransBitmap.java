package com.oplus.gallery.foundation.util.multiprocess;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public interface ITransBitmap extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.gallery.foundation.util.multiprocess.ITransBitmap";

    /* loaded from: classes9.dex */
    public static class Default implements ITransBitmap {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.gallery.foundation.util.multiprocess.ITransBitmap
        public Bitmap getBitmap() {
            return null;
        }
    }

    Bitmap getBitmap();

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ITransBitmap {
        static final int TRANSACTION_getBitmap = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements ITransBitmap {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.gallery.foundation.util.multiprocess.ITransBitmap
            public Bitmap getBitmap() {
                Object obj;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITransBitmap.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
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
                return ITransBitmap.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ITransBitmap.DESCRIPTOR);
        }

        public static ITransBitmap asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ITransBitmap.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ITransBitmap)) {
                return new Proxy(iBinder);
            }
            return (ITransBitmap) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ITransBitmap.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ITransBitmap.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Bitmap bitmap = getBitmap();
                parcel2.writeNoException();
                if (bitmap != null) {
                    parcel2.writeInt(1);
                    bitmap.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
