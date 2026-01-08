package com.oplus.tblplayer;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes9.dex */
public interface IRemoteLinker extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.tblplayer.IRemoteLinker";

    /* loaded from: classes9.dex */
    public static class Default implements IRemoteLinker {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.tblplayer.IRemoteLinker
        public IBinder create() {
            return null;
        }
    }

    IBinder create();

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements IRemoteLinker {
        static final int TRANSACTION_create = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements IRemoteLinker {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.tblplayer.IRemoteLinker
            public IBinder create() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IRemoteLinker.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IRemoteLinker.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IRemoteLinker.DESCRIPTOR);
        }

        public static IRemoteLinker asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IRemoteLinker.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IRemoteLinker)) {
                return new Proxy(iBinder);
            }
            return (IRemoteLinker) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRemoteLinker.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IRemoteLinker.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                IBinder create = create();
                parcel2.writeNoException();
                parcel2.writeStrongBinder(create);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
