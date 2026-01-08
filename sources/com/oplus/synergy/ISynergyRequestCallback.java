package com.oplus.synergy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes9.dex */
public interface ISynergyRequestCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergy.ISynergyRequestCallback";

    /* loaded from: classes9.dex */
    public static class Default implements ISynergyRequestCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergy.ISynergyRequestCallback
        public boolean onEngineDied(String str) {
            return false;
        }

        @Override // com.oplus.synergy.ISynergyRequestCallback
        public boolean onEngineStartFailed(String str) {
            return false;
        }

        @Override // com.oplus.synergy.ISynergyRequestCallback
        public boolean onEngineStartSucceed(List<String> list) {
            return false;
        }
    }

    boolean onEngineDied(String str);

    boolean onEngineStartFailed(String str);

    boolean onEngineStartSucceed(List<String> list);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ISynergyRequestCallback {
        static final int TRANSACTION_onEngineDied = 3;
        static final int TRANSACTION_onEngineStartFailed = 2;
        static final int TRANSACTION_onEngineStartSucceed = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements ISynergyRequestCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISynergyRequestCallback.DESCRIPTOR;
            }

            @Override // com.oplus.synergy.ISynergyRequestCallback
            public boolean onEngineDied(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyRequestCallback.DESCRIPTOR);
                    obtain.writeString(str);
                    boolean z = false;
                    this.mRemote.transact(3, obtain, obtain2, 0);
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

            @Override // com.oplus.synergy.ISynergyRequestCallback
            public boolean onEngineStartFailed(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyRequestCallback.DESCRIPTOR);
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

            @Override // com.oplus.synergy.ISynergyRequestCallback
            public boolean onEngineStartSucceed(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyRequestCallback.DESCRIPTOR);
                    obtain.writeStringList(list);
                    boolean z = false;
                    this.mRemote.transact(1, obtain, obtain2, 0);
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
        }

        public Stub() {
            attachInterface(this, ISynergyRequestCallback.DESCRIPTOR);
        }

        public static ISynergyRequestCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISynergyRequestCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyRequestCallback)) {
                return new Proxy(iBinder);
            }
            return (ISynergyRequestCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISynergyRequestCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    boolean onEngineStartSucceed = onEngineStartSucceed(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    parcel2.writeInt(onEngineStartSucceed ? 1 : 0);
                } else if (i == 2) {
                    boolean onEngineStartFailed = onEngineStartFailed(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(onEngineStartFailed ? 1 : 0);
                } else if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    boolean onEngineDied = onEngineDied(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(onEngineDied ? 1 : 0);
                }
                return true;
            }
            parcel2.writeString(ISynergyRequestCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
