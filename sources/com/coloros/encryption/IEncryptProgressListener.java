package com.coloros.encryption;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes5.dex */
public interface IEncryptProgressListener extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.encryption.IEncryptProgressListener";

    void onFinished(int i, int i2);

    void onProgress(int i);

    void onStarted();

    /* loaded from: classes5.dex */
    public static class Default implements IEncryptProgressListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.encryption.IEncryptProgressListener
        public void onStarted() {
        }

        @Override // com.coloros.encryption.IEncryptProgressListener
        public void onProgress(int i) {
        }

        @Override // com.coloros.encryption.IEncryptProgressListener
        public void onFinished(int i, int i2) {
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IEncryptProgressListener {
        static final int TRANSACTION_onFinished = 3;
        static final int TRANSACTION_onProgress = 2;
        static final int TRANSACTION_onStarted = 1;

        /* loaded from: classes5.dex */
        public static class Proxy implements IEncryptProgressListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IEncryptProgressListener.DESCRIPTOR;
            }

            @Override // com.coloros.encryption.IEncryptProgressListener
            public void onFinished(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEncryptProgressListener.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.encryption.IEncryptProgressListener
            public void onProgress(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEncryptProgressListener.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.encryption.IEncryptProgressListener
            public void onStarted() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEncryptProgressListener.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IEncryptProgressListener.DESCRIPTOR);
        }

        public static IEncryptProgressListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IEncryptProgressListener.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IEncryptProgressListener)) {
                return new Proxy(iBinder);
            }
            return (IEncryptProgressListener) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IEncryptProgressListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IEncryptProgressListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onStarted();
                parcel2.writeNoException();
            } else if (i == 2) {
                onProgress(parcel.readInt());
                parcel2.writeNoException();
            } else if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                onFinished(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
