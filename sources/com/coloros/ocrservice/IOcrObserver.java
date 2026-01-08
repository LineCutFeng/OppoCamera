package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.ocrservice.OcrResult;

/* loaded from: classes5.dex */
public interface IOcrObserver extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IOcrObserver";

    void onError(int i, String str);

    void onResult(OcrResult ocrResult);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IOcrObserver {
        static final int TRANSACTION_onError = 1;
        static final int TRANSACTION_onResult = 2;

        /* loaded from: classes5.dex */
        public static class Proxy implements IOcrObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOcrObserver.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IOcrObserver
            public void onError(int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrObserver.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrObserver
            public void onResult(OcrResult ocrResult) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrObserver.DESCRIPTOR);
                    if (ocrResult != null) {
                        obtain.writeInt(1);
                        ocrResult.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOcrObserver.DESCRIPTOR);
        }

        public static IOcrObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IOcrObserver.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IOcrObserver)) {
                return new Proxy(iBinder);
            }
            return (IOcrObserver) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            OcrResult ocrResult;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOcrObserver.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    onError(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    Parcelable.Creator<OcrResult> creator = OcrResult.CREATOR;
                    if (parcel.readInt() != 0) {
                        ocrResult = creator.createFromParcel(parcel);
                    } else {
                        ocrResult = null;
                    }
                    onResult(ocrResult);
                    parcel2.writeNoException();
                }
                return true;
            }
            parcel2.writeString(IOcrObserver.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IOcrObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrObserver
        public void onResult(OcrResult ocrResult) {
        }

        @Override // com.coloros.ocrservice.IOcrObserver
        public void onError(int i, String str) {
        }
    }
}
