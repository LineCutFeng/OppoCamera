package com.heytap.cloud.sdk.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.Map;

/* loaded from: classes6.dex */
public interface ICloudBaseCallBack extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.cloud.sdk.base.ICloudBaseCallBack";

    void cloudServiceCallBack(Map map);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudBaseCallBack {
        static final int TRANSACTION_cloudServiceCallBack = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudBaseCallBack {
            public static ICloudBaseCallBack sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.cloud.sdk.base.ICloudBaseCallBack
            public void cloudServiceCallBack(Map map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICloudBaseCallBack.DESCRIPTOR);
                    obtain.writeMap(map);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cloudServiceCallBack(map);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ICloudBaseCallBack.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ICloudBaseCallBack.DESCRIPTOR);
        }

        public static ICloudBaseCallBack asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ICloudBaseCallBack.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudBaseCallBack)) {
                return new Proxy(iBinder);
            }
            return (ICloudBaseCallBack) queryLocalInterface;
        }

        public static ICloudBaseCallBack getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudBaseCallBack iCloudBaseCallBack) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudBaseCallBack == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudBaseCallBack;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(ICloudBaseCallBack.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel.enforceInterface(ICloudBaseCallBack.DESCRIPTOR);
                cloudServiceCallBack(parcel.readHashMap(getClass().getClassLoader()));
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public static class Default implements ICloudBaseCallBack {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloud.sdk.base.ICloudBaseCallBack
        public void cloudServiceCallBack(Map map) {
        }
    }
}
