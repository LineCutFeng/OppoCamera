package com.oplus.travelengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes4.dex */
public interface IBinderPool extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.IBinderPool";

    /* loaded from: classes4.dex */
    public static class Default implements IBinderPool {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.IBinderPool
        public IBinder queryBinder(String str, int i) {
            return null;
        }
    }

    IBinder queryBinder(String str, int i);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IBinderPool {
        static final int TRANSACTION_queryBinder = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IBinderPool {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBinderPool.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.IBinderPool
            public IBinder queryBinder(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBinderPool.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBinderPool.DESCRIPTOR);
        }

        public static IBinderPool asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IBinderPool.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IBinderPool)) {
                return new Proxy(iBinder);
            }
            return (IBinderPool) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBinderPool.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBinderPool.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                IBinder queryBinder = queryBinder(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(queryBinder);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
