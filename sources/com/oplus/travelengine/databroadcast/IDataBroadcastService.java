package com.oplus.travelengine.databroadcast;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public interface IDataBroadcastService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.databroadcast.IDataBroadcastService";

    void sendBroadcast(Bundle bundle);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IDataBroadcastService {
        static final int TRANSACTION_sendBroadcast = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IDataBroadcastService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDataBroadcastService.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.databroadcast.IDataBroadcastService
            public void sendBroadcast(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDataBroadcastService.DESCRIPTOR);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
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
            attachInterface(this, IDataBroadcastService.DESCRIPTOR);
        }

        public static IDataBroadcastService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IDataBroadcastService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDataBroadcastService)) {
                return new Proxy(iBinder);
            }
            return (IDataBroadcastService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Object obj;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDataBroadcastService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IDataBroadcastService.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Parcelable.Creator creator = Bundle.CREATOR;
                if (parcel.readInt() != 0) {
                    obj = creator.createFromParcel(parcel);
                } else {
                    obj = null;
                }
                sendBroadcast((Bundle) obj);
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Default implements IDataBroadcastService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.databroadcast.IDataBroadcastService
        public void sendBroadcast(Bundle bundle) {
        }
    }
}
