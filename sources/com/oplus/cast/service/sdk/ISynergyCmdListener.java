package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface ISynergyCmdListener extends IInterface {
    void sendSynergyCmd(String str, String str2);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements ISynergyCmdListener {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.ISynergyCmdListener";
        static final int TRANSACTION_sendSynergyCmd = 1;

        /* loaded from: classes7.dex */
        public static class Proxy implements ISynergyCmdListener {
            public static ISynergyCmdListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.cast.service.sdk.ISynergyCmdListener
            public void sendSynergyCmd(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendSynergyCmd(str, str2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISynergyCmdListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyCmdListener)) {
                return new Proxy(iBinder);
            }
            return (ISynergyCmdListener) queryLocalInterface;
        }

        public static ISynergyCmdListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ISynergyCmdListener iSynergyCmdListener) {
            if (Proxy.sDefaultImpl != null || iSynergyCmdListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSynergyCmdListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                sendSynergyCmd(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes7.dex */
    public static class Default implements ISynergyCmdListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.ISynergyCmdListener
        public void sendSynergyCmd(String str, String str2) {
        }
    }
}
