package com.oplus.synergy.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public interface ISynergyResponseCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergy.api.ISynergyResponseCallback";

    void onCallback(Response response);

    void onWebSocketConnected();

    void onWebSocketDisConnected();

    /* loaded from: classes9.dex */
    public static class Default implements ISynergyResponseCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergy.api.ISynergyResponseCallback
        public void onWebSocketConnected() {
        }

        @Override // com.oplus.synergy.api.ISynergyResponseCallback
        public void onWebSocketDisConnected() {
        }

        @Override // com.oplus.synergy.api.ISynergyResponseCallback
        public void onCallback(Response response) {
        }
    }

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ISynergyResponseCallback {
        static final int TRANSACTION_onCallback = 3;
        static final int TRANSACTION_onWebSocketConnected = 1;
        static final int TRANSACTION_onWebSocketDisConnected = 2;

        /* loaded from: classes9.dex */
        public static class Proxy implements ISynergyResponseCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISynergyResponseCallback.DESCRIPTOR;
            }

            @Override // com.oplus.synergy.api.ISynergyResponseCallback
            public void onCallback(Response response) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyResponseCallback.DESCRIPTOR);
                    if (response != null) {
                        obtain.writeInt(1);
                        response.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.synergy.api.ISynergyResponseCallback
            public void onWebSocketConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyResponseCallback.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.synergy.api.ISynergyResponseCallback
            public void onWebSocketDisConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyResponseCallback.DESCRIPTOR);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISynergyResponseCallback.DESCRIPTOR);
        }

        public static ISynergyResponseCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISynergyResponseCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyResponseCallback)) {
                return new Proxy(iBinder);
            }
            return (ISynergyResponseCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Response response;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISynergyResponseCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    onWebSocketConnected();
                } else if (i == 2) {
                    onWebSocketDisConnected();
                } else if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    Parcelable.Creator<Response> creator = Response.CREATOR;
                    if (parcel.readInt() != 0) {
                        response = creator.createFromParcel(parcel);
                    } else {
                        response = null;
                    }
                    onCallback(response);
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(ISynergyResponseCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
