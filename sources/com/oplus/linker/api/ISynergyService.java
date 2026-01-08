package com.oplus.linker.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.linker.api.ISynergyResponseCallback;

/* loaded from: classes11.dex */
public interface ISynergyService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.linker.api.ISynergyService";

    int getDisplayState();

    String getSdkVersion();

    boolean isCastingPC();

    boolean isConnected();

    boolean isPCConnectSupport();

    void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback);

    boolean setCommand(String str, String str2);

    boolean setCommandWithCategory(String str, String str2, String str3);

    void startMirrorCast();

    void stopMirrorCast();

    void unregisterTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback);

    /* loaded from: classes11.dex */
    public static class Default implements ISynergyService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public int getDisplayState() {
            return 0;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public String getSdkVersion() {
            return null;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public boolean isCastingPC() {
            return false;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public boolean isConnected() {
            return false;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public boolean isPCConnectSupport() {
            return false;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public boolean setCommand(String str, String str2) {
            return false;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public boolean setCommandWithCategory(String str, String str2, String str3) {
            return false;
        }

        @Override // com.oplus.linker.api.ISynergyService
        public void startMirrorCast() {
        }

        @Override // com.oplus.linker.api.ISynergyService
        public void stopMirrorCast() {
        }

        @Override // com.oplus.linker.api.ISynergyService
        public void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
        }

        @Override // com.oplus.linker.api.ISynergyService
        public void unregisterTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
        }
    }

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements ISynergyService {
        static final int TRANSACTION_getDisplayState = 3;
        static final int TRANSACTION_getSdkVersion = 1;
        static final int TRANSACTION_isCastingPC = 10;
        static final int TRANSACTION_isConnected = 9;
        static final int TRANSACTION_isPCConnectSupport = 11;
        static final int TRANSACTION_registerTVStreamCallback = 5;
        static final int TRANSACTION_setCommand = 2;
        static final int TRANSACTION_setCommandWithCategory = 4;
        static final int TRANSACTION_startMirrorCast = 7;
        static final int TRANSACTION_stopMirrorCast = 8;
        static final int TRANSACTION_unregisterTVStreamCallback = 6;

        /* loaded from: classes11.dex */
        public static class Proxy implements ISynergyService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.linker.api.ISynergyService
            public int getDisplayState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISynergyService.DESCRIPTOR;
            }

            @Override // com.oplus.linker.api.ISynergyService
            public String getSdkVersion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public boolean isCastingPC() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public boolean isConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public boolean isPCConnectSupport() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeStrongInterface(iSynergyResponseCallback);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public boolean setCommand(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    boolean z = false;
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public boolean setCommandWithCategory(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    boolean z = false;
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public void startMirrorCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public void stopMirrorCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ISynergyService
            public void unregisterTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeStrongInterface(iSynergyResponseCallback);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISynergyService.DESCRIPTOR);
        }

        public static ISynergyService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISynergyService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyService)) {
                return new Proxy(iBinder);
            }
            return (ISynergyService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISynergyService.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        String sdkVersion = getSdkVersion();
                        parcel2.writeNoException();
                        parcel2.writeString(sdkVersion);
                        break;
                    case 2:
                        z = setCommand(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 3:
                        z = getDisplayState();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 4:
                        z = setCommandWithCategory(parcel.readString(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 5:
                        registerTVStreamCallback(ISynergyResponseCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 6:
                        unregisterTVStreamCallback(ISynergyResponseCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 7:
                        startMirrorCast();
                        parcel2.writeNoException();
                        break;
                    case 8:
                        stopMirrorCast();
                        parcel2.writeNoException();
                        break;
                    case 9:
                        z = isConnected();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 10:
                        z = isCastingPC();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 11:
                        z = isPCConnectSupport();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(ISynergyService.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
