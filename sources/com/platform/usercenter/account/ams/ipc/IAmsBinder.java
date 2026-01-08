package com.platform.usercenter.account.ams.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;

/* loaded from: classes4.dex */
public interface IAmsBinder extends IInterface {
    void execute(IpcRequest ipcRequest, ResultReceiver resultReceiver);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IAmsBinder {
        private static final String DESCRIPTOR = "com.platform.usercenter.account.ams.ipc.IAmsBinder";
        static final int TRANSACTION_execute = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IAmsBinder {
            public static IAmsBinder sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.platform.usercenter.account.ams.ipc.IAmsBinder
            public void execute(IpcRequest ipcRequest, ResultReceiver resultReceiver) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (ipcRequest != null) {
                        obtain.writeInt(1);
                        ipcRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (resultReceiver != null) {
                        obtain.writeInt(1);
                        resultReceiver.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().execute(ipcRequest, resultReceiver);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IAmsBinder asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAmsBinder)) {
                return new Proxy(iBinder);
            }
            return (IAmsBinder) queryLocalInterface;
        }

        public static IAmsBinder getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAmsBinder iAmsBinder) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iAmsBinder == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iAmsBinder;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IpcRequest ipcRequest;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                ResultReceiver resultReceiver = null;
                if (parcel.readInt() != 0) {
                    ipcRequest = IpcRequest.CREATOR.createFromParcel(parcel);
                } else {
                    ipcRequest = null;
                }
                if (parcel.readInt() != 0) {
                    resultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                }
                execute(ipcRequest, resultReceiver);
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

    /* loaded from: classes4.dex */
    public static class Default implements IAmsBinder {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.platform.usercenter.account.ams.ipc.IAmsBinder
        public void execute(IpcRequest ipcRequest, ResultReceiver resultReceiver) {
        }
    }
}
