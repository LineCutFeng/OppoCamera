package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface IHeySinkListener extends IInterface {
    void onDisplayChanged(int i, int i2, int i3, float f);

    void onErrorNotify(int i, int i2, String str);

    void onInfo(int i, Bundle bundle);

    void onPlayerVideoSizeChanged(int i, int i2, int i3);

    void onRotationChanged(int i, int i2);

    void onStateChanged(int i, int i2);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IHeySinkListener {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IHeySinkListener";
        static final int TRANSACTION_onDisplayChanged = 1;
        static final int TRANSACTION_onErrorNotify = 3;
        static final int TRANSACTION_onInfo = 6;
        static final int TRANSACTION_onPlayerVideoSizeChanged = 5;
        static final int TRANSACTION_onRotationChanged = 2;
        static final int TRANSACTION_onStateChanged = 4;

        /* loaded from: classes7.dex */
        public static class Proxy implements IHeySinkListener {
            public static IHeySinkListener sDefaultImpl;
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

            @Override // com.oplus.cast.service.sdk.IHeySinkListener
            public void onDisplayChanged(int i, int i2, int i3, float f) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeFloat(f);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDisplayChanged(i, i2, i3, f);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySinkListener
            public void onErrorNotify(int i, int i2, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onErrorNotify(i, i2, str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySinkListener
            public void onInfo(int i, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() != 0) {
                            bundle.readFromParcel(obtain2);
                        }
                        return;
                    }
                    Stub.getDefaultImpl().onInfo(i, bundle);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySinkListener
            public void onPlayerVideoSizeChanged(int i, int i2, int i3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPlayerVideoSizeChanged(i, i2, i3);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySinkListener
            public void onRotationChanged(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRotationChanged(i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySinkListener
            public void onStateChanged(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onStateChanged(i, i2);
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

        public static IHeySinkListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IHeySinkListener)) {
                return new Proxy(iBinder);
            }
            return (IHeySinkListener) queryLocalInterface;
        }

        public static IHeySinkListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IHeySinkListener iHeySinkListener) {
            if (Proxy.sDefaultImpl != null || iHeySinkListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iHeySinkListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        onDisplayChanged(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readFloat());
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRotationChanged(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        onErrorNotify(parcel.readInt(), parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        onStateChanged(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPlayerVideoSizeChanged(parcel.readInt(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt = parcel.readInt();
                        Bundle bundle = new Bundle();
                        onInfo(readInt, bundle);
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        bundle.writeToParcel(parcel2, 1);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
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
    public static class Default implements IHeySinkListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeySinkListener
        public void onInfo(int i, Bundle bundle) {
        }

        @Override // com.oplus.cast.service.sdk.IHeySinkListener
        public void onRotationChanged(int i, int i2) {
        }

        @Override // com.oplus.cast.service.sdk.IHeySinkListener
        public void onStateChanged(int i, int i2) {
        }

        @Override // com.oplus.cast.service.sdk.IHeySinkListener
        public void onErrorNotify(int i, int i2, String str) {
        }

        @Override // com.oplus.cast.service.sdk.IHeySinkListener
        public void onPlayerVideoSizeChanged(int i, int i2, int i3) {
        }

        @Override // com.oplus.cast.service.sdk.IHeySinkListener
        public void onDisplayChanged(int i, int i2, int i3, float f) {
        }
    }
}
