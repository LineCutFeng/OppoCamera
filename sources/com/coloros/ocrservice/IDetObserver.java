package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.ocrservice.DetResult;

/* loaded from: classes5.dex */
public interface IDetObserver extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IDetObserver";

    void onResult(DetResult detResult);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IDetObserver {
        static final int TRANSACTION_onResult = 1;

        /* loaded from: classes5.dex */
        public static class Proxy implements IDetObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDetObserver.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IDetObserver
            public void onResult(DetResult detResult) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDetObserver.DESCRIPTOR);
                    if (detResult != null) {
                        obtain.writeInt(1);
                        detResult.writeToParcel(obtain, 0);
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
            attachInterface(this, IDetObserver.DESCRIPTOR);
        }

        public static IDetObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IDetObserver.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDetObserver)) {
                return new Proxy(iBinder);
            }
            return (IDetObserver) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            DetResult detResult;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDetObserver.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IDetObserver.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Parcelable.Creator<DetResult> creator = DetResult.CREATOR;
                if (parcel.readInt() != 0) {
                    detResult = creator.createFromParcel(parcel);
                } else {
                    detResult = null;
                }
                onResult(detResult);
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
    public static class Default implements IDetObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IDetObserver
        public void onResult(DetResult detResult) {
        }
    }
}
