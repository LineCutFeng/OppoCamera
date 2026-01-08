package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.ocrservice.PaddleResult;

/* loaded from: classes5.dex */
public interface IPaddleObserver extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IPaddleObserver";

    void onResult(PaddleResult paddleResult);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IPaddleObserver {
        static final int TRANSACTION_onResult = 1;

        /* loaded from: classes5.dex */
        public static class Proxy implements IPaddleObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPaddleObserver.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IPaddleObserver
            public void onResult(PaddleResult paddleResult) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPaddleObserver.DESCRIPTOR);
                    if (paddleResult != null) {
                        obtain.writeInt(1);
                        paddleResult.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPaddleObserver.DESCRIPTOR);
        }

        public static IPaddleObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IPaddleObserver.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IPaddleObserver)) {
                return new Proxy(iBinder);
            }
            return (IPaddleObserver) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            PaddleResult paddleResult;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPaddleObserver.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IPaddleObserver.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Parcelable.Creator<PaddleResult> creator = PaddleResult.CREATOR;
                if (parcel.readInt() != 0) {
                    paddleResult = creator.createFromParcel(parcel);
                } else {
                    paddleResult = null;
                }
                onResult(paddleResult);
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IPaddleObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IPaddleObserver
        public void onResult(PaddleResult paddleResult) {
        }
    }
}
