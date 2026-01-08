package com.oplus.linker.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes11.dex */
public interface IQueryDeviceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.linker.api.IQueryDeviceCallback";

    void onQueriedResult(List<DisplayDevice> list);

    void onQueryFail(int i);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IQueryDeviceCallback {
        static final int TRANSACTION_onQueriedResult = 1;
        static final int TRANSACTION_onQueryFail = 2;

        /* loaded from: classes11.dex */
        public static class Proxy implements IQueryDeviceCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IQueryDeviceCallback.DESCRIPTOR;
            }

            @Override // com.oplus.linker.api.IQueryDeviceCallback
            public void onQueriedResult(List<DisplayDevice> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IQueryDeviceCallback.DESCRIPTOR);
                    if (list == null) {
                        obtain.writeInt(-1);
                    } else {
                        int size = list.size();
                        obtain.writeInt(size);
                        for (int i = 0; i < size; i++) {
                            obtain.writeTypedObject(list.get(i), 0);
                        }
                    }
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.IQueryDeviceCallback
            public void onQueryFail(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IQueryDeviceCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IQueryDeviceCallback.DESCRIPTOR);
        }

        public static IQueryDeviceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IQueryDeviceCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IQueryDeviceCallback)) {
                return new Proxy(iBinder);
            }
            return (IQueryDeviceCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IQueryDeviceCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    onQueriedResult(parcel.createTypedArrayList(DisplayDevice.CREATOR));
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    onQueryFail(parcel.readInt());
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(IQueryDeviceCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes11.dex */
    public static class Default implements IQueryDeviceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.linker.api.IQueryDeviceCallback
        public void onQueriedResult(List<DisplayDevice> list) {
        }

        @Override // com.oplus.linker.api.IQueryDeviceCallback
        public void onQueryFail(int i) {
        }
    }
}
