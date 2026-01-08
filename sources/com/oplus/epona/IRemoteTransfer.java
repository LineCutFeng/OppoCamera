package com.oplus.epona;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.epona.ITransferCallback;

/* loaded from: classes5.dex */
public interface IRemoteTransfer extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.epona.IRemoteTransfer";

    void asyncCall(Request request, ITransferCallback iTransferCallback);

    Response call(Request request);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IRemoteTransfer {
        static final int TRANSACTION_asyncCall = 2;
        static final int TRANSACTION_call = 1;

        /* loaded from: classes5.dex */
        public static class Proxy implements IRemoteTransfer {
            public static IRemoteTransfer sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.epona.IRemoteTransfer
            public void asyncCall(Request request, ITransferCallback iTransferCallback) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IRemoteTransfer.DESCRIPTOR);
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (iTransferCallback != null) {
                        iBinder = iTransferCallback.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().asyncCall(request, iTransferCallback);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.epona.IRemoteTransfer
            public Response call(Request request) {
                Response response;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IRemoteTransfer.DESCRIPTOR);
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().call(request);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        response = Response.CREATOR.createFromParcel(obtain2);
                    } else {
                        response = null;
                    }
                    return response;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IRemoteTransfer.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IRemoteTransfer.DESCRIPTOR);
        }

        public static IRemoteTransfer asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IRemoteTransfer.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IRemoteTransfer)) {
                return new Proxy(iBinder);
            }
            return (IRemoteTransfer) queryLocalInterface;
        }

        public static IRemoteTransfer getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IRemoteTransfer iRemoteTransfer) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iRemoteTransfer == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iRemoteTransfer;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                Request request = null;
                if (i == 1) {
                    parcel.enforceInterface(IRemoteTransfer.DESCRIPTOR);
                    if (parcel.readInt() != 0) {
                        request = Request.CREATOR.createFromParcel(parcel);
                    }
                    Response call = call(request);
                    parcel2.writeNoException();
                    if (call != null) {
                        parcel2.writeInt(1);
                        call.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(IRemoteTransfer.DESCRIPTOR);
                    if (parcel.readInt() != 0) {
                        request = Request.CREATOR.createFromParcel(parcel);
                    }
                    asyncCall(request, ITransferCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                }
            } else {
                parcel2.writeString(IRemoteTransfer.DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IRemoteTransfer {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.epona.IRemoteTransfer
        public Response call(Request request) {
            return null;
        }

        @Override // com.oplus.epona.IRemoteTransfer
        public void asyncCall(Request request, ITransferCallback iTransferCallback) {
        }
    }
}
