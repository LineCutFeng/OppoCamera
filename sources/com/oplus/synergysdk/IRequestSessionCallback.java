package com.oplus.synergysdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.synergy.bean.ManagerSessionWrapper;

/* loaded from: classes9.dex */
public interface IRequestSessionCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergysdk.IRequestSessionCallback";

    /* loaded from: classes9.dex */
    public static class Default implements IRequestSessionCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergysdk.IRequestSessionCallback
        public boolean onSessionCreated(int i, ManagerSessionWrapper managerSessionWrapper) {
            return false;
        }
    }

    boolean onSessionCreated(int i, ManagerSessionWrapper managerSessionWrapper);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements IRequestSessionCallback {
        static final int TRANSACTION_onSessionCreated = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements IRequestSessionCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IRequestSessionCallback.DESCRIPTOR;
            }

            @Override // com.oplus.synergysdk.IRequestSessionCallback
            public boolean onSessionCreated(int i, ManagerSessionWrapper managerSessionWrapper) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IRequestSessionCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    boolean z = true;
                    if (managerSessionWrapper != null) {
                        obtain.writeInt(1);
                        managerSessionWrapper.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IRequestSessionCallback.DESCRIPTOR);
        }

        public static IRequestSessionCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IRequestSessionCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IRequestSessionCallback)) {
                return new Proxy(iBinder);
            }
            return (IRequestSessionCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            ManagerSessionWrapper managerSessionWrapper;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRequestSessionCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IRequestSessionCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                int readInt = parcel.readInt();
                Parcelable.Creator<ManagerSessionWrapper> creator = ManagerSessionWrapper.CREATOR;
                if (parcel.readInt() != 0) {
                    managerSessionWrapper = creator.createFromParcel(parcel);
                } else {
                    managerSessionWrapper = null;
                }
                boolean onSessionCreated = onSessionCreated(readInt, managerSessionWrapper);
                parcel2.writeNoException();
                parcel2.writeInt(onSessionCreated ? 1 : 0);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
