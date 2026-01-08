package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.ocrservice.ClassifyLabel;

/* loaded from: classes5.dex */
public interface IClassifyObserver extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IClassifyObserver";

    void onError(int i, String str);

    void onResult(ClassifyLabel[] classifyLabelArr);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IClassifyObserver {
        static final int TRANSACTION_onError = 1;
        static final int TRANSACTION_onResult = 2;

        /* loaded from: classes5.dex */
        public static class Proxy implements IClassifyObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IClassifyObserver.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IClassifyObserver
            public void onError(int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IClassifyObserver.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IClassifyObserver
            public void onResult(ClassifyLabel[] classifyLabelArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IClassifyObserver.DESCRIPTOR);
                    obtain.writeTypedArray(classifyLabelArr, 0);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IClassifyObserver.DESCRIPTOR);
        }

        public static IClassifyObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IClassifyObserver.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IClassifyObserver)) {
                return new Proxy(iBinder);
            }
            return (IClassifyObserver) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IClassifyObserver.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    onError(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    onResult((ClassifyLabel[]) parcel.createTypedArray(ClassifyLabel.CREATOR));
                    parcel2.writeNoException();
                }
                return true;
            }
            parcel2.writeString(IClassifyObserver.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IClassifyObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyObserver
        public void onResult(ClassifyLabel[] classifyLabelArr) {
        }

        @Override // com.coloros.ocrservice.IClassifyObserver
        public void onError(int i, String str) {
        }
    }
}
