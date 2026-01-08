package com.oplus.aiunit.core.data;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public interface IBitmap extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiunit.core.data.IBitmap";

    /* loaded from: classes6.dex */
    public static class Default implements IBitmap {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiunit.core.data.IBitmap
        public Bitmap getBitmap() {
            return null;
        }
    }

    /* loaded from: classes6.dex */
    public static class _Parcel {
        /* access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }
    }

    Bitmap getBitmap();

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IBitmap {
        static final int TRANSACTION_getBitmap = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements IBitmap {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.aiunit.core.data.IBitmap
            public Bitmap getBitmap() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBitmap.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bitmap) _Parcel.readTypedObject(obtain2, Bitmap.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBitmap.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IBitmap.DESCRIPTOR);
        }

        public static IBitmap asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IBitmap.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IBitmap)) {
                return new Proxy(iBinder);
            }
            return (IBitmap) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBitmap.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBitmap.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Bitmap bitmap = getBitmap();
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, bitmap, 1);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
