package com.coloros.ocs.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.ocs.base.common.CapabilityInfo;

/* loaded from: classes5.dex */
public interface IAuthenticationListener extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocs.base.IAuthenticationListener";

    void onFail(int i);

    void onSuccess(CapabilityInfo capabilityInfo);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IAuthenticationListener {
        public static final int TRANSACTION_onFail = 2;
        public static final int TRANSACTION_onSuccess = 1;

        /* loaded from: classes5.dex */
        public static class Proxy implements IAuthenticationListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAuthenticationListener.DESCRIPTOR;
            }

            @Override // com.coloros.ocs.base.IAuthenticationListener
            public void onFail(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAuthenticationListener.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocs.base.IAuthenticationListener
            public void onSuccess(CapabilityInfo capabilityInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAuthenticationListener.DESCRIPTOR);
                    if (capabilityInfo != null) {
                        obtain.writeInt(1);
                        capabilityInfo.writeToParcel(obtain, 0);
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
            attachInterface(this, IAuthenticationListener.DESCRIPTOR);
        }

        public static IAuthenticationListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAuthenticationListener.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAuthenticationListener)) {
                return new Proxy(iBinder);
            }
            return (IAuthenticationListener) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            CapabilityInfo capabilityInfo;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAuthenticationListener.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    Parcelable.Creator<CapabilityInfo> creator = CapabilityInfo.CREATOR;
                    if (parcel.readInt() != 0) {
                        capabilityInfo = creator.createFromParcel(parcel);
                    } else {
                        capabilityInfo = null;
                    }
                    onSuccess(capabilityInfo);
                    parcel2.writeNoException();
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    onFail(parcel.readInt());
                    parcel2.writeNoException();
                }
                return true;
            }
            parcel2.writeString(IAuthenticationListener.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IAuthenticationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public void onFail(int i) {
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public void onSuccess(CapabilityInfo capabilityInfo) {
        }
    }
}
