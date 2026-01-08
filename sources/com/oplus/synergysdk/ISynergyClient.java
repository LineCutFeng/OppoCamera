package com.oplus.synergysdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.synergy.bean.ManagerSessionWrapper;

/* loaded from: classes9.dex */
public interface ISynergyClient extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergysdk.ISynergyClient";

    /* loaded from: classes9.dex */
    public static class Default implements ISynergyClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergysdk.ISynergyClient
        public boolean removeIManagerSession(String str) {
            return false;
        }

        @Override // com.oplus.synergysdk.ISynergyClient
        public boolean setIManagerSession(ManagerSessionWrapper managerSessionWrapper) {
            return false;
        }
    }

    boolean removeIManagerSession(String str);

    boolean setIManagerSession(ManagerSessionWrapper managerSessionWrapper);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ISynergyClient {
        static final int TRANSACTION_removeIManagerSession = 2;
        static final int TRANSACTION_setIManagerSession = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements ISynergyClient {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISynergyClient.DESCRIPTOR;
            }

            @Override // com.oplus.synergysdk.ISynergyClient
            public boolean removeIManagerSession(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyClient.DESCRIPTOR);
                    obtain.writeString(str);
                    boolean z = false;
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.synergysdk.ISynergyClient
            public boolean setIManagerSession(ManagerSessionWrapper managerSessionWrapper) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyClient.DESCRIPTOR);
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
            attachInterface(this, ISynergyClient.DESCRIPTOR);
        }

        public static ISynergyClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISynergyClient.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyClient)) {
                return new Proxy(iBinder);
            }
            return (ISynergyClient) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            ManagerSessionWrapper managerSessionWrapper;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISynergyClient.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    Parcelable.Creator<ManagerSessionWrapper> creator = ManagerSessionWrapper.CREATOR;
                    if (parcel.readInt() != 0) {
                        managerSessionWrapper = creator.createFromParcel(parcel);
                    } else {
                        managerSessionWrapper = null;
                    }
                    boolean iManagerSession = setIManagerSession(managerSessionWrapper);
                    parcel2.writeNoException();
                    parcel2.writeInt(iManagerSession ? 1 : 0);
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    boolean removeIManagerSession = removeIManagerSession(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(removeIManagerSession ? 1 : 0);
                }
                return true;
            }
            parcel2.writeString(ISynergyClient.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
